/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class CompletedAdvancementProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onAdvancement(AdvancementEvent event) {
/* 30 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 34 */     execute(null, world, x, y, z, entity);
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
/*    */     //   18: aconst_null
/*    */     //   19: astore #17
/*    */     //   21: aload #8
/*    */     //   23: instanceof net/minecraft/world/entity/player/Player
/*    */     //   26: ifeq -> 47
/*    */     //   29: aload #8
/*    */     //   31: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   34: aconst_null
/*    */     //   35: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   38: aconst_null
/*    */     //   39: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   42: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   45: astore #17
/*    */     //   47: aload #17
/*    */     //   49: getfield PlayerLevel : D
/*    */     //   52: dstore #11
/*    */     //   54: aload #8
/*    */     //   56: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   59: ifeq -> 367
/*    */     //   62: aload #8
/*    */     //   64: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   67: astore #18
/*    */     //   69: aload #18
/*    */     //   71: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   74: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   77: ifeq -> 367
/*    */     //   80: aload #18
/*    */     //   82: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   85: aload #18
/*    */     //   87: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   90: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   93: new net/minecraft/resources/ResourceLocation
/*    */     //   96: dup
/*    */     //   97: ldc 'jujutsucraft:sorcerer_grade_special'
/*    */     //   99: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   102: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   105: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   108: invokevirtual m_8193_ : ()Z
/*    */     //   111: ifeq -> 367
/*    */     //   114: aload #17
/*    */     //   116: ldc2_w 20.0
/*    */     //   119: putfield PlayerLevel : D
/*    */     //   122: aload #8
/*    */     //   124: astore #25
/*    */     //   126: aload #25
/*    */     //   128: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   131: invokevirtual m_5776_ : ()Z
/*    */     //   134: ifne -> 228
/*    */     //   137: aload #25
/*    */     //   139: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   142: ifnull -> 228
/*    */     //   145: aload #25
/*    */     //   147: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   150: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   153: new net/minecraft/commands/CommandSourceStack
/*    */     //   156: dup
/*    */     //   157: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   160: aload #25
/*    */     //   162: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   165: aload #25
/*    */     //   167: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   170: aload #25
/*    */     //   172: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   175: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   178: ifeq -> 192
/*    */     //   181: aload #25
/*    */     //   183: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   186: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   189: goto -> 193
/*    */     //   192: aconst_null
/*    */     //   193: iconst_4
/*    */     //   194: aload #25
/*    */     //   196: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   199: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   204: aload #25
/*    */     //   206: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   209: aload #25
/*    */     //   211: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   214: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   217: aload #25
/*    */     //   219: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   222: ldc 'advancement grant @s until jujutsucraft:sorcerer_grade_1'
/*    */     //   224: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   227: pop
/*    */     //   228: aload #8
/*    */     //   230: instanceof net/minecraft/world/entity/player/Player
/*    */     //   233: ifeq -> 273
/*    */     //   236: aload #8
/*    */     //   238: checkcast net/minecraft/world/entity/player/Player
/*    */     //   241: astore #25
/*    */     //   243: aload #25
/*    */     //   245: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   248: new net/minecraft/world/item/ItemStack
/*    */     //   251: dup
/*    */     //   252: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_PHYSICAL_GIFTED : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   255: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   258: checkcast net/minecraft/world/level/ItemLike
/*    */     //   261: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   264: invokevirtual m_36063_ : (Lnet/minecraft/world/item/ItemStack;)Z
/*    */     //   267: ifeq -> 273
/*    */     //   270: goto -> 1339
/*    */     //   273: aload #17
/*    */     //   275: getfield PlayerCurseTechnique : D
/*    */     //   278: dstore #13
/*    */     //   280: aload #17
/*    */     //   282: getfield PlayerCurseTechnique2 : D
/*    */     //   285: dstore #15
/*    */     //   287: dload #13
/*    */     //   289: ldc2_w -1.0
/*    */     //   292: dcmpl
/*    */     //   293: ifeq -> 305
/*    */     //   296: dload #15
/*    */     //   298: ldc2_w -1.0
/*    */     //   301: dcmpl
/*    */     //   302: ifne -> 1339
/*    */     //   305: aload #17
/*    */     //   307: getfield PlayerCursePower : D
/*    */     //   310: dconst_0
/*    */     //   311: dcmpl
/*    */     //   312: ifle -> 1339
/*    */     //   315: aload #8
/*    */     //   317: instanceof net/minecraft/world/entity/player/Player
/*    */     //   320: ifeq -> 364
/*    */     //   323: aload #8
/*    */     //   325: checkcast net/minecraft/world/entity/player/Player
/*    */     //   328: astore #26
/*    */     //   330: new net/minecraft/world/item/ItemStack
/*    */     //   333: dup
/*    */     //   334: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_MASTER_PHYSICAL_GIFTED : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   337: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   340: checkcast net/minecraft/world/level/ItemLike
/*    */     //   343: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   346: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   349: astore #27
/*    */     //   351: aload #27
/*    */     //   353: iconst_1
/*    */     //   354: invokevirtual m_41764_ : (I)V
/*    */     //   357: aload #26
/*    */     //   359: aload #27
/*    */     //   361: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   364: goto -> 1339
/*    */     //   367: aload #8
/*    */     //   369: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   372: ifeq -> 545
/*    */     //   375: aload #8
/*    */     //   377: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   380: astore #19
/*    */     //   382: aload #19
/*    */     //   384: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   387: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   390: ifeq -> 545
/*    */     //   393: aload #19
/*    */     //   395: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   398: aload #19
/*    */     //   400: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   403: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   406: new net/minecraft/resources/ResourceLocation
/*    */     //   409: dup
/*    */     //   410: ldc 'jujutsucraft:sorcerer_grade_1'
/*    */     //   412: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   415: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   418: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   421: invokevirtual m_8193_ : ()Z
/*    */     //   424: ifeq -> 545
/*    */     //   427: aload #17
/*    */     //   429: ldc2_w 13.0
/*    */     //   432: putfield PlayerLevel : D
/*    */     //   435: aload #8
/*    */     //   437: astore #25
/*    */     //   439: aload #25
/*    */     //   441: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   444: invokevirtual m_5776_ : ()Z
/*    */     //   447: ifne -> 542
/*    */     //   450: aload #25
/*    */     //   452: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   455: ifnull -> 542
/*    */     //   458: aload #25
/*    */     //   460: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   463: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   466: new net/minecraft/commands/CommandSourceStack
/*    */     //   469: dup
/*    */     //   470: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   473: aload #25
/*    */     //   475: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   478: aload #25
/*    */     //   480: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   483: aload #25
/*    */     //   485: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   488: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   491: ifeq -> 505
/*    */     //   494: aload #25
/*    */     //   496: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   499: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   502: goto -> 506
/*    */     //   505: aconst_null
/*    */     //   506: iconst_4
/*    */     //   507: aload #25
/*    */     //   509: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   512: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   517: aload #25
/*    */     //   519: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   522: aload #25
/*    */     //   524: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   527: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   530: aload #25
/*    */     //   532: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   535: ldc_w 'advancement grant @s until jujutsucraft:sorcerer_grade_1_semi'
/*    */     //   538: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   541: pop
/*    */     //   542: goto -> 1339
/*    */     //   545: aload #8
/*    */     //   547: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   550: ifeq -> 724
/*    */     //   553: aload #8
/*    */     //   555: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   558: astore #20
/*    */     //   560: aload #20
/*    */     //   562: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   565: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   568: ifeq -> 724
/*    */     //   571: aload #20
/*    */     //   573: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   576: aload #20
/*    */     //   578: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   581: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   584: new net/minecraft/resources/ResourceLocation
/*    */     //   587: dup
/*    */     //   588: ldc_w 'jujutsucraft:sorcerer_grade_1_semi'
/*    */     //   591: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   594: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   597: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   600: invokevirtual m_8193_ : ()Z
/*    */     //   603: ifeq -> 724
/*    */     //   606: aload #17
/*    */     //   608: ldc2_w 11.0
/*    */     //   611: putfield PlayerLevel : D
/*    */     //   614: aload #8
/*    */     //   616: astore #25
/*    */     //   618: aload #25
/*    */     //   620: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   623: invokevirtual m_5776_ : ()Z
/*    */     //   626: ifne -> 721
/*    */     //   629: aload #25
/*    */     //   631: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   634: ifnull -> 721
/*    */     //   637: aload #25
/*    */     //   639: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   642: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   645: new net/minecraft/commands/CommandSourceStack
/*    */     //   648: dup
/*    */     //   649: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   652: aload #25
/*    */     //   654: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   657: aload #25
/*    */     //   659: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   662: aload #25
/*    */     //   664: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   667: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   670: ifeq -> 684
/*    */     //   673: aload #25
/*    */     //   675: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   678: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   681: goto -> 685
/*    */     //   684: aconst_null
/*    */     //   685: iconst_4
/*    */     //   686: aload #25
/*    */     //   688: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   691: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   696: aload #25
/*    */     //   698: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   701: aload #25
/*    */     //   703: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   706: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   709: aload #25
/*    */     //   711: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   714: ldc_w 'advancement grant @s until jujutsucraft:sorcerer_grade_2'
/*    */     //   717: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   720: pop
/*    */     //   721: goto -> 1339
/*    */     //   724: aload #8
/*    */     //   726: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   729: ifeq -> 903
/*    */     //   732: aload #8
/*    */     //   734: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   737: astore #21
/*    */     //   739: aload #21
/*    */     //   741: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   744: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   747: ifeq -> 903
/*    */     //   750: aload #21
/*    */     //   752: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   755: aload #21
/*    */     //   757: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   760: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   763: new net/minecraft/resources/ResourceLocation
/*    */     //   766: dup
/*    */     //   767: ldc_w 'jujutsucraft:sorcerer_grade_2'
/*    */     //   770: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   773: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   776: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   779: invokevirtual m_8193_ : ()Z
/*    */     //   782: ifeq -> 903
/*    */     //   785: aload #17
/*    */     //   787: ldc2_w 9.0
/*    */     //   790: putfield PlayerLevel : D
/*    */     //   793: aload #8
/*    */     //   795: astore #25
/*    */     //   797: aload #25
/*    */     //   799: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   802: invokevirtual m_5776_ : ()Z
/*    */     //   805: ifne -> 900
/*    */     //   808: aload #25
/*    */     //   810: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   813: ifnull -> 900
/*    */     //   816: aload #25
/*    */     //   818: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   821: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   824: new net/minecraft/commands/CommandSourceStack
/*    */     //   827: dup
/*    */     //   828: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   831: aload #25
/*    */     //   833: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   836: aload #25
/*    */     //   838: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   841: aload #25
/*    */     //   843: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   846: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   849: ifeq -> 863
/*    */     //   852: aload #25
/*    */     //   854: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   857: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   860: goto -> 864
/*    */     //   863: aconst_null
/*    */     //   864: iconst_4
/*    */     //   865: aload #25
/*    */     //   867: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   870: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   875: aload #25
/*    */     //   877: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   880: aload #25
/*    */     //   882: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   885: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   888: aload #25
/*    */     //   890: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   893: ldc_w 'advancement grant @s until jujutsucraft:sorcerer_grade_2_semi'
/*    */     //   896: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   899: pop
/*    */     //   900: goto -> 1339
/*    */     //   903: aload #8
/*    */     //   905: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   908: ifeq -> 1082
/*    */     //   911: aload #8
/*    */     //   913: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   916: astore #22
/*    */     //   918: aload #22
/*    */     //   920: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   923: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   926: ifeq -> 1082
/*    */     //   929: aload #22
/*    */     //   931: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   934: aload #22
/*    */     //   936: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   939: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   942: new net/minecraft/resources/ResourceLocation
/*    */     //   945: dup
/*    */     //   946: ldc_w 'jujutsucraft:sorcerer_grade_2_semi'
/*    */     //   949: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   952: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   955: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   958: invokevirtual m_8193_ : ()Z
/*    */     //   961: ifeq -> 1082
/*    */     //   964: aload #17
/*    */     //   966: ldc2_w 7.0
/*    */     //   969: putfield PlayerLevel : D
/*    */     //   972: aload #8
/*    */     //   974: astore #25
/*    */     //   976: aload #25
/*    */     //   978: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   981: invokevirtual m_5776_ : ()Z
/*    */     //   984: ifne -> 1079
/*    */     //   987: aload #25
/*    */     //   989: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   992: ifnull -> 1079
/*    */     //   995: aload #25
/*    */     //   997: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1000: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1003: new net/minecraft/commands/CommandSourceStack
/*    */     //   1006: dup
/*    */     //   1007: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1010: aload #25
/*    */     //   1012: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1015: aload #25
/*    */     //   1017: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1020: aload #25
/*    */     //   1022: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1025: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1028: ifeq -> 1042
/*    */     //   1031: aload #25
/*    */     //   1033: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1036: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1039: goto -> 1043
/*    */     //   1042: aconst_null
/*    */     //   1043: iconst_4
/*    */     //   1044: aload #25
/*    */     //   1046: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1049: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1054: aload #25
/*    */     //   1056: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1059: aload #25
/*    */     //   1061: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1064: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1067: aload #25
/*    */     //   1069: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1072: ldc_w 'advancement grant @s until jujutsucraft:sorcerer_grade_3'
/*    */     //   1075: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1078: pop
/*    */     //   1079: goto -> 1339
/*    */     //   1082: aload #8
/*    */     //   1084: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1087: ifeq -> 1261
/*    */     //   1090: aload #8
/*    */     //   1092: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1095: astore #23
/*    */     //   1097: aload #23
/*    */     //   1099: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1102: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1105: ifeq -> 1261
/*    */     //   1108: aload #23
/*    */     //   1110: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1113: aload #23
/*    */     //   1115: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1118: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1121: new net/minecraft/resources/ResourceLocation
/*    */     //   1124: dup
/*    */     //   1125: ldc_w 'jujutsucraft:sorcerer_grade_3'
/*    */     //   1128: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1131: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1134: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1137: invokevirtual m_8193_ : ()Z
/*    */     //   1140: ifeq -> 1261
/*    */     //   1143: aload #17
/*    */     //   1145: ldc2_w 4.0
/*    */     //   1148: putfield PlayerLevel : D
/*    */     //   1151: aload #8
/*    */     //   1153: astore #25
/*    */     //   1155: aload #25
/*    */     //   1157: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1160: invokevirtual m_5776_ : ()Z
/*    */     //   1163: ifne -> 1258
/*    */     //   1166: aload #25
/*    */     //   1168: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1171: ifnull -> 1258
/*    */     //   1174: aload #25
/*    */     //   1176: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1179: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1182: new net/minecraft/commands/CommandSourceStack
/*    */     //   1185: dup
/*    */     //   1186: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1189: aload #25
/*    */     //   1191: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1194: aload #25
/*    */     //   1196: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1199: aload #25
/*    */     //   1201: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1204: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1207: ifeq -> 1221
/*    */     //   1210: aload #25
/*    */     //   1212: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1215: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1218: goto -> 1222
/*    */     //   1221: aconst_null
/*    */     //   1222: iconst_4
/*    */     //   1223: aload #25
/*    */     //   1225: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1228: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1233: aload #25
/*    */     //   1235: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1238: aload #25
/*    */     //   1240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1243: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1246: aload #25
/*    */     //   1248: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1251: ldc_w 'advancement grant @s until jujutsucraft:sorcerer_grade_4'
/*    */     //   1254: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1257: pop
/*    */     //   1258: goto -> 1339
/*    */     //   1261: aload #8
/*    */     //   1263: instanceof net/minecraft/server/level/ServerPlayer
/*    */     //   1266: ifeq -> 1333
/*    */     //   1269: aload #8
/*    */     //   1271: checkcast net/minecraft/server/level/ServerPlayer
/*    */     //   1274: astore #24
/*    */     //   1276: aload #24
/*    */     //   1278: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1281: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1284: ifeq -> 1333
/*    */     //   1287: aload #24
/*    */     //   1289: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*    */     //   1292: aload #24
/*    */     //   1294: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*    */     //   1297: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*    */     //   1300: new net/minecraft/resources/ResourceLocation
/*    */     //   1303: dup
/*    */     //   1304: ldc_w 'jujutsucraft:sorcerer_grade_4'
/*    */     //   1307: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1310: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*    */     //   1313: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*    */     //   1316: invokevirtual m_8193_ : ()Z
/*    */     //   1319: ifeq -> 1333
/*    */     //   1322: aload #17
/*    */     //   1324: ldc2_w 2.0
/*    */     //   1327: putfield PlayerLevel : D
/*    */     //   1330: goto -> 1339
/*    */     //   1333: aload #17
/*    */     //   1335: dconst_1
/*    */     //   1336: putfield PlayerLevel : D
/*    */     //   1339: aload #8
/*    */     //   1341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1344: ldc_w 'CursedSpirit'
/*    */     //   1347: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1350: ifeq -> 1397
/*    */     //   1353: aload #8
/*    */     //   1355: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*    */     //   1358: dstore #9
/*    */     //   1360: dload #9
/*    */     //   1362: dconst_0
/*    */     //   1363: dcmpl
/*    */     //   1364: ifle -> 1397
/*    */     //   1367: aload #17
/*    */     //   1369: aload #17
/*    */     //   1371: getfield PlayerLevel : D
/*    */     //   1374: ldc2_w 10.0
/*    */     //   1377: invokestatic max : (DD)D
/*    */     //   1380: dload #9
/*    */     //   1382: ldc2_w 0.5
/*    */     //   1385: dmul
/*    */     //   1386: dadd
/*    */     //   1387: invokestatic floor : (D)D
/*    */     //   1390: invokestatic round : (D)J
/*    */     //   1393: l2d
/*    */     //   1394: putfield PlayerLevel : D
/*    */     //   1397: aload_1
/*    */     //   1398: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   1401: dconst_0
/*    */     //   1402: putfield STRONGEST_PLAYER : D
/*    */     //   1405: aload_1
/*    */     //   1406: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   1409: aload_1
/*    */     //   1410: invokevirtual syncData : (Lnet/minecraft/world/level/LevelAccessor;)V
/*    */     //   1413: new java/util/ArrayList
/*    */     //   1416: dup
/*    */     //   1417: aload_1
/*    */     //   1418: invokeinterface m_6907_ : ()Ljava/util/List;
/*    */     //   1423: invokespecial <init> : (Ljava/util/Collection;)V
/*    */     //   1426: invokevirtual iterator : ()Ljava/util/Iterator;
/*    */     //   1429: astore #18
/*    */     //   1431: aload #18
/*    */     //   1433: invokeinterface hasNext : ()Z
/*    */     //   1438: ifeq -> 1486
/*    */     //   1441: aload #18
/*    */     //   1443: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1448: checkcast net/minecraft/world/entity/Entity
/*    */     //   1451: astore #19
/*    */     //   1453: aload_1
/*    */     //   1454: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   1457: aload_1
/*    */     //   1458: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   1461: getfield STRONGEST_PLAYER : D
/*    */     //   1464: aload #17
/*    */     //   1466: getfield PlayerLevel : D
/*    */     //   1469: invokestatic max : (DD)D
/*    */     //   1472: putfield STRONGEST_PLAYER : D
/*    */     //   1475: aload_1
/*    */     //   1476: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*    */     //   1479: aload_1
/*    */     //   1480: invokevirtual syncData : (Lnet/minecraft/world/level/LevelAccessor;)V
/*    */     //   1483: goto -> 1431
/*    */     //   1486: dload #11
/*    */     //   1488: aload #17
/*    */     //   1490: getfield PlayerLevel : D
/*    */     //   1493: dcmpl
/*    */     //   1494: ifeq -> 1508
/*    */     //   1497: aload_1
/*    */     //   1498: dload_2
/*    */     //   1499: dload #4
/*    */     //   1501: dload #6
/*    */     //   1503: aload #8
/*    */     //   1505: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1508: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #38	-> 0
/*    */     //   #39	-> 5
/*    */     //   #40	-> 6
/*    */     //   #41	-> 9
/*    */     //   #42	-> 12
/*    */     //   #43	-> 15
/*    */     //   #44	-> 18
/*    */     //   #45	-> 21
/*    */     //   #46	-> 29
/*    */     //   #48	-> 47
/*    */     //   #49	-> 54
/*    */     //   #50	-> 82
/*    */     //   #51	-> 114
/*    */     //   #53	-> 122
/*    */     //   #54	-> 126
/*    */     //   #55	-> 145
/*    */     //   #56	-> 196
/*    */     //   #55	-> 224
/*    */     //   #59	-> 228
/*    */     //   #60	-> 273
/*    */     //   #61	-> 280
/*    */     //   #62	-> 287
/*    */     //   #63	-> 315
/*    */     //   #64	-> 330
/*    */     //   #65	-> 351
/*    */     //   #66	-> 357
/*    */     //   #67	-> 364
/*    */     //   #70	-> 367
/*    */     //   #71	-> 395
/*    */     //   #72	-> 427
/*    */     //   #74	-> 435
/*    */     //   #75	-> 439
/*    */     //   #76	-> 458
/*    */     //   #77	-> 509
/*    */     //   #76	-> 538
/*    */     //   #79	-> 542
/*    */     //   #80	-> 545
/*    */     //   #81	-> 573
/*    */     //   #82	-> 606
/*    */     //   #84	-> 614
/*    */     //   #85	-> 618
/*    */     //   #86	-> 637
/*    */     //   #87	-> 688
/*    */     //   #86	-> 717
/*    */     //   #89	-> 721
/*    */     //   #90	-> 724
/*    */     //   #91	-> 752
/*    */     //   #92	-> 785
/*    */     //   #94	-> 793
/*    */     //   #95	-> 797
/*    */     //   #96	-> 816
/*    */     //   #97	-> 867
/*    */     //   #96	-> 896
/*    */     //   #99	-> 900
/*    */     //   #100	-> 903
/*    */     //   #101	-> 931
/*    */     //   #102	-> 964
/*    */     //   #104	-> 972
/*    */     //   #105	-> 976
/*    */     //   #106	-> 995
/*    */     //   #107	-> 1046
/*    */     //   #106	-> 1075
/*    */     //   #109	-> 1079
/*    */     //   #110	-> 1082
/*    */     //   #111	-> 1110
/*    */     //   #112	-> 1143
/*    */     //   #114	-> 1151
/*    */     //   #115	-> 1155
/*    */     //   #116	-> 1174
/*    */     //   #117	-> 1225
/*    */     //   #116	-> 1254
/*    */     //   #119	-> 1258
/*    */     //   #120	-> 1261
/*    */     //   #121	-> 1289
/*    */     //   #122	-> 1322
/*    */     //   #124	-> 1333
/*    */     //   #126	-> 1339
/*    */     //   #127	-> 1353
/*    */     //   #128	-> 1360
/*    */     //   #129	-> 1367
/*    */     //   #132	-> 1397
/*    */     //   #133	-> 1405
/*    */     //   #134	-> 1413
/*    */     //   #135	-> 1453
/*    */     //   #136	-> 1475
/*    */     //   #137	-> 1483
/*    */     //   #138	-> 1486
/*    */     //   #139	-> 1497
/*    */     //   #141	-> 1508
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   126	102	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   243	30	25	_playerHasItem	Lnet/minecraft/world/entity/player/Player;
/*    */     //   351	13	27	_setstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   330	34	26	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   69	298	18	_plr0	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   439	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   382	163	19	_plr4	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   618	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   560	164	20	_plr6	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   797	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   739	164	21	_plr8	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   976	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   918	164	22	_plr10	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1155	103	25	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1097	164	23	_plr12	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1276	57	24	_plr14	Lnet/minecraft/server/level/ServerPlayer;
/*    */     //   1453	30	19	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	1509	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	1509	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	1509	2	x	D
/*    */     //   0	1509	4	y	D
/*    */     //   0	1509	6	z	D
/*    */     //   0	1509	8	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	1500	9	sukunaLevel	D
/*    */     //   12	1497	11	pLevel	D
/*    */     //   15	1494	13	T1	D
/*    */     //   18	1491	15	T2	D
/*    */     //   21	1488	17	pVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CompletedAdvancementProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */