/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.player.PlayerInteractEvent;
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
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class Test1Procedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
/* 44 */     if (event.getHand() != event.getEntity().m_7655_())
/*    */       return; 
/* 46 */     execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().m_123341_(), event.getPos().m_123342_(), event.getPos().m_123343_(), event.getTarget(), (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
/* 50 */     execute(null, world, x, y, z, entity, sourceentity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
/*    */     // Byte code:
/*    */     //   0: aload #8
/*    */     //   2: ifnull -> 10
/*    */     //   5: aload #9
/*    */     //   7: ifnonnull -> 11
/*    */     //   10: return
/*    */     //   11: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   14: astore #10
/*    */     //   16: iconst_0
/*    */     //   17: istore #11
/*    */     //   19: iconst_0
/*    */     //   20: istore #12
/*    */     //   22: iconst_0
/*    */     //   23: istore #13
/*    */     //   25: ldc ''
/*    */     //   27: astore #14
/*    */     //   29: ldc ''
/*    */     //   31: astore #15
/*    */     //   33: dconst_0
/*    */     //   34: dstore #16
/*    */     //   36: dconst_0
/*    */     //   37: dstore #18
/*    */     //   39: dconst_0
/*    */     //   40: dstore #20
/*    */     //   42: dconst_0
/*    */     //   43: dstore #22
/*    */     //   45: dconst_0
/*    */     //   46: dstore #24
/*    */     //   48: dconst_0
/*    */     //   49: dstore #26
/*    */     //   51: aload #9
/*    */     //   53: instanceof net/minecraft/world/entity/player/Player
/*    */     //   56: ifeq -> 2089
/*    */     //   59: aload #8
/*    */     //   61: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   64: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
/*    */     //   67: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   70: new net/minecraft/resources/ResourceLocation
/*    */     //   73: dup
/*    */     //   74: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   76: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   79: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   82: if_acmpeq -> 2089
/*    */     //   85: aload #9
/*    */     //   87: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   90: aconst_null
/*    */     //   91: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   94: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   97: dup
/*    */     //   98: invokespecial <init> : ()V
/*    */     //   101: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   104: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   107: getfield PlayerCurseTechnique : D
/*    */     //   110: ldc2_w 18.0
/*    */     //   113: dcmpl
/*    */     //   114: ifeq -> 149
/*    */     //   117: aload #9
/*    */     //   119: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   122: aconst_null
/*    */     //   123: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   126: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   129: dup
/*    */     //   130: invokespecial <init> : ()V
/*    */     //   133: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   136: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*    */     //   139: getfield PlayerCurseTechnique2 : D
/*    */     //   142: ldc2_w 18.0
/*    */     //   145: dcmpl
/*    */     //   146: ifne -> 2068
/*    */     //   149: aload #9
/*    */     //   151: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   154: ifeq -> 181
/*    */     //   157: aload #9
/*    */     //   159: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   162: astore #28
/*    */     //   164: aload #28
/*    */     //   166: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   169: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   172: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   175: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   178: ifne -> 2068
/*    */     //   181: aload #8
/*    */     //   183: instanceof net/minecraft/world/entity/player/Player
/*    */     //   186: ifne -> 2068
/*    */     //   189: aload #8
/*    */     //   191: invokevirtual m_6084_ : ()Z
/*    */     //   194: ifeq -> 2068
/*    */     //   197: aload #8
/*    */     //   199: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   202: ldc 'CursedSpirit'
/*    */     //   204: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   207: ifeq -> 2068
/*    */     //   210: aload #8
/*    */     //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   215: ldc 'select'
/*    */     //   217: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   220: dconst_0
/*    */     //   221: dcmpl
/*    */     //   222: ifne -> 2068
/*    */     //   225: aload #9
/*    */     //   227: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   230: ifeq -> 249
/*    */     //   233: aload #9
/*    */     //   235: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   238: astore #29
/*    */     //   240: aload #29
/*    */     //   242: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*    */     //   245: iconst_1
/*    */     //   246: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*    */     //   249: aload #8
/*    */     //   251: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   254: ifeq -> 279
/*    */     //   257: aload #8
/*    */     //   259: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   262: astore #29
/*    */     //   264: aload #29
/*    */     //   266: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   269: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   272: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   275: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   278: pop
/*    */     //   279: aload #9
/*    */     //   281: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   284: aload #8
/*    */     //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   289: ldc 'OWNER_UUID'
/*    */     //   291: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   294: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   297: ifeq -> 343
/*    */     //   300: aload #9
/*    */     //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   305: ldc 'friend_num'
/*    */     //   307: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   310: dconst_0
/*    */     //   311: dcmpl
/*    */     //   312: ifeq -> 343
/*    */     //   315: aload #9
/*    */     //   317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   320: ldc 'friend_num'
/*    */     //   322: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   325: aload #8
/*    */     //   327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   330: ldc 'friend_num_worker'
/*    */     //   332: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   335: dcmpl
/*    */     //   336: ifne -> 343
/*    */     //   339: iconst_1
/*    */     //   340: goto -> 344
/*    */     //   343: iconst_0
/*    */     //   344: istore #12
/*    */     //   346: iconst_0
/*    */     //   347: istore #13
/*    */     //   349: aload #9
/*    */     //   351: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   354: ifeq -> 389
/*    */     //   357: aload #9
/*    */     //   359: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   362: astore #29
/*    */     //   364: aload #29
/*    */     //   366: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   369: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   372: ifeq -> 389
/*    */     //   375: aload #29
/*    */     //   377: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   380: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   383: invokevirtual m_19564_ : ()I
/*    */     //   386: goto -> 390
/*    */     //   389: iconst_0
/*    */     //   390: iconst_1
/*    */     //   391: iadd
/*    */     //   392: i2d
/*    */     //   393: dstore #22
/*    */     //   395: aload #8
/*    */     //   397: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   400: ifeq -> 436
/*    */     //   403: aload #8
/*    */     //   405: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   408: astore #29
/*    */     //   410: aload #29
/*    */     //   412: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   415: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   418: ifeq -> 436
/*    */     //   421: aload #29
/*    */     //   423: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   426: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   429: invokevirtual m_19564_ : ()I
/*    */     //   432: i2d
/*    */     //   433: goto -> 437
/*    */     //   436: dconst_0
/*    */     //   437: dstore #24
/*    */     //   439: dload #22
/*    */     //   441: ldc2_w 13.0
/*    */     //   444: dcmpl
/*    */     //   445: iflt -> 464
/*    */     //   448: ldc2_w 13.0
/*    */     //   451: dload #22
/*    */     //   453: ldc2_w 13.0
/*    */     //   456: dsub
/*    */     //   457: ldc2_w 0.3
/*    */     //   460: dmul
/*    */     //   461: dadd
/*    */     //   462: dstore #22
/*    */     //   464: dload #22
/*    */     //   466: ldc2_w 8.0
/*    */     //   469: dsub
/*    */     //   470: dload #24
/*    */     //   472: dcmpl
/*    */     //   473: iflt -> 482
/*    */     //   476: iconst_1
/*    */     //   477: istore #13
/*    */     //   479: goto -> 573
/*    */     //   482: dload #24
/*    */     //   484: ldc2_w 4.0
/*    */     //   487: dadd
/*    */     //   488: aload #8
/*    */     //   490: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   493: ifeq -> 512
/*    */     //   496: aload #8
/*    */     //   498: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   501: astore #30
/*    */     //   503: aload #30
/*    */     //   505: invokevirtual m_21223_ : ()F
/*    */     //   508: f2d
/*    */     //   509: goto -> 515
/*    */     //   512: ldc2_w -1.0
/*    */     //   515: ldc2_w 0.01
/*    */     //   518: invokestatic max : (DD)D
/*    */     //   521: aload #8
/*    */     //   523: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   526: ifeq -> 545
/*    */     //   529: aload #8
/*    */     //   531: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   534: astore #29
/*    */     //   536: aload #29
/*    */     //   538: invokevirtual m_21233_ : ()F
/*    */     //   541: f2d
/*    */     //   542: goto -> 548
/*    */     //   545: ldc2_w -1.0
/*    */     //   548: ldc2_w 0.01
/*    */     //   551: invokestatic max : (DD)D
/*    */     //   554: ddiv
/*    */     //   555: dmul
/*    */     //   556: dstore #26
/*    */     //   558: dload #22
/*    */     //   560: ldc2_w 0.5
/*    */     //   563: dmul
/*    */     //   564: dload #26
/*    */     //   566: dcmpl
/*    */     //   567: iflt -> 573
/*    */     //   570: iconst_1
/*    */     //   571: istore #13
/*    */     //   573: aload #8
/*    */     //   575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   578: ldc 'friend_num_worker'
/*    */     //   580: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   583: dconst_0
/*    */     //   584: dcmpl
/*    */     //   585: ifeq -> 591
/*    */     //   588: iconst_0
/*    */     //   589: istore #13
/*    */     //   591: iload #12
/*    */     //   593: ifeq -> 642
/*    */     //   596: aload #9
/*    */     //   598: invokevirtual m_6144_ : ()Z
/*    */     //   601: ifne -> 642
/*    */     //   604: aload #8
/*    */     //   606: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   609: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   612: new net/minecraft/resources/ResourceLocation
/*    */     //   615: dup
/*    */     //   616: ldc_w 'forge:rideable_entity'
/*    */     //   619: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   622: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   625: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   628: ifeq -> 642
/*    */     //   631: aload #9
/*    */     //   633: aload #8
/*    */     //   635: invokevirtual m_20329_ : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   638: pop
/*    */     //   639: goto -> 2068
/*    */     //   642: iload #13
/*    */     //   644: ifne -> 681
/*    */     //   647: aload #9
/*    */     //   649: instanceof net/minecraft/world/entity/player/Player
/*    */     //   652: ifeq -> 676
/*    */     //   655: aload #9
/*    */     //   657: checkcast net/minecraft/world/entity/player/Player
/*    */     //   660: astore #29
/*    */     //   662: aload #29
/*    */     //   664: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*    */     //   667: getfield f_35937_ : Z
/*    */     //   670: ifeq -> 676
/*    */     //   673: goto -> 681
/*    */     //   676: iload #12
/*    */     //   678: ifeq -> 2068
/*    */     //   681: aload #9
/*    */     //   683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   686: ldc 'friend_num'
/*    */     //   688: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   691: aload #8
/*    */     //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   696: ldc 'friend_num_worker'
/*    */     //   698: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   701: dcmpl
/*    */     //   702: ifne -> 729
/*    */     //   705: aload #9
/*    */     //   707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   710: ldc 'friend_num'
/*    */     //   712: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   715: aload #8
/*    */     //   717: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   720: ldc 'friend_num'
/*    */     //   722: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   725: dcmpl
/*    */     //   726: ifeq -> 751
/*    */     //   729: aload #8
/*    */     //   731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   734: ldc 'friend_num'
/*    */     //   736: dconst_0
/*    */     //   737: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   740: aload #8
/*    */     //   742: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   745: ldc 'friend_num_worker'
/*    */     //   747: dconst_0
/*    */     //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   751: dconst_0
/*    */     //   752: dstore #16
/*    */     //   754: dconst_0
/*    */     //   755: dstore #20
/*    */     //   757: aload #9
/*    */     //   759: astore #30
/*    */     //   761: aload #30
/*    */     //   763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   766: invokevirtual m_5776_ : ()Z
/*    */     //   769: ifne -> 886
/*    */     //   772: aload #30
/*    */     //   774: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   777: ifnull -> 886
/*    */     //   780: aload #30
/*    */     //   782: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   785: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   788: new net/minecraft/commands/CommandSourceStack
/*    */     //   791: dup
/*    */     //   792: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   795: aload #30
/*    */     //   797: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   800: aload #30
/*    */     //   802: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   805: aload #30
/*    */     //   807: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   810: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   813: ifeq -> 827
/*    */     //   816: aload #30
/*    */     //   818: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   821: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   824: goto -> 828
/*    */     //   827: aconst_null
/*    */     //   828: iconst_4
/*    */     //   829: aload #30
/*    */     //   831: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   834: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   839: aload #30
/*    */     //   841: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   844: aload #30
/*    */     //   846: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   849: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   852: aload #30
/*    */     //   854: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   857: dload #16
/*    */     //   859: invokestatic round : (D)J
/*    */     //   862: dload #20
/*    */     //   864: invokestatic round : (D)J
/*    */     //   867: dload #16
/*    */     //   869: invokestatic round : (D)J
/*    */     //   872: dload #20
/*    */     //   874: invokestatic round : (D)J
/*    */     //   877: <illegal opcode> makeConcatWithConstants : (JJJJ)Ljava/lang/String;
/*    */     //   882: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   885: pop
/*    */     //   886: aload #8
/*    */     //   888: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   891: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   896: ldc ''
/*    */     //   898: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   901: ifeq -> 910
/*    */     //   904: ldc_w 'No Name'
/*    */     //   907: goto -> 920
/*    */     //   910: aload #8
/*    */     //   912: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   915: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   920: astore #15
/*    */     //   922: ldc2_w 64.0
/*    */     //   925: invokestatic random : ()D
/*    */     //   928: ldc2_w 64.0
/*    */     //   931: dmul
/*    */     //   932: dadd
/*    */     //   933: dstore #18
/*    */     //   935: dconst_0
/*    */     //   936: dstore #22
/*    */     //   938: iconst_0
/*    */     //   939: istore #30
/*    */     //   941: iload #30
/*    */     //   943: sipush #10000
/*    */     //   946: if_icmpge -> 1029
/*    */     //   949: dload #22
/*    */     //   951: dconst_1
/*    */     //   952: dadd
/*    */     //   953: dstore #22
/*    */     //   955: dload #22
/*    */     //   957: invokestatic round : (D)J
/*    */     //   960: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   965: astore #14
/*    */     //   967: aload #9
/*    */     //   969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   972: aload #14
/*    */     //   974: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   977: dconst_0
/*    */     //   978: dcmpl
/*    */     //   979: ifne -> 985
/*    */     //   982: goto -> 1029
/*    */     //   985: aload #9
/*    */     //   987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   990: aload #14
/*    */     //   992: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   997: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1000: aload #15
/*    */     //   1002: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1005: ifeq -> 1023
/*    */     //   1008: aload #9
/*    */     //   1010: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1013: aload #14
/*    */     //   1015: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1018: dstore #18
/*    */     //   1020: goto -> 1029
/*    */     //   1023: iinc #30, 1
/*    */     //   1026: goto -> 941
/*    */     //   1029: iload #12
/*    */     //   1031: ifne -> 1389
/*    */     //   1034: new net/minecraft/world/item/ItemStack
/*    */     //   1037: dup
/*    */     //   1038: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CURSED_SPIRIT_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1041: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1044: checkcast net/minecraft/world/level/ItemLike
/*    */     //   1047: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   1050: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1053: astore #10
/*    */     //   1055: aload #10
/*    */     //   1057: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1060: ldc_w 'name_data'
/*    */     //   1063: aload #15
/*    */     //   1065: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   1068: aload #10
/*    */     //   1070: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1073: ldc_w 'owner_name_data'
/*    */     //   1076: aload #9
/*    */     //   1078: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1081: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1086: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   1089: aload #10
/*    */     //   1091: aload #10
/*    */     //   1093: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1096: ldc_w 'name_data'
/*    */     //   1099: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1102: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*    */     //   1105: invokevirtual m_41714_ : (Lnet/minecraft/network/chat/Component;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   1108: pop
/*    */     //   1109: new java/util/concurrent/atomic/AtomicReference
/*    */     //   1112: dup
/*    */     //   1113: invokespecial <init> : ()V
/*    */     //   1116: astore #30
/*    */     //   1118: aload #9
/*    */     //   1120: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
/*    */     //   1123: aconst_null
/*    */     //   1124: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*    */     //   1127: aload #30
/*    */     //   1129: dup
/*    */     //   1130: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   1133: pop
/*    */     //   1134: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*    */     //   1139: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*    */     //   1142: aload #30
/*    */     //   1144: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1147: ifnull -> 1295
/*    */     //   1150: iconst_0
/*    */     //   1151: istore #31
/*    */     //   1153: iload #31
/*    */     //   1155: aload #30
/*    */     //   1157: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1160: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   1163: invokeinterface getSlots : ()I
/*    */     //   1168: if_icmpge -> 1295
/*    */     //   1171: aload #30
/*    */     //   1173: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1176: checkcast net/minecraftforge/items/IItemHandler
/*    */     //   1179: iload #31
/*    */     //   1181: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
/*    */     //   1186: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1189: astore #32
/*    */     //   1191: aload #10
/*    */     //   1193: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1196: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1201: aload #32
/*    */     //   1203: invokevirtual m_41611_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1206: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1211: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1214: ifeq -> 1289
/*    */     //   1217: aload #10
/*    */     //   1219: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1222: ldc_w 'name_data'
/*    */     //   1225: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1228: aload #32
/*    */     //   1230: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1233: ldc_w 'name_data'
/*    */     //   1236: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1239: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1242: ifeq -> 1289
/*    */     //   1245: aload #10
/*    */     //   1247: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1250: ldc_w 'owner_name_data'
/*    */     //   1253: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1256: aload #32
/*    */     //   1258: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1261: ldc_w 'owner_name_data'
/*    */     //   1264: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1267: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1270: ifeq -> 1289
/*    */     //   1273: aload #32
/*    */     //   1275: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1278: ldc_w 'y_data'
/*    */     //   1281: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1284: dstore #18
/*    */     //   1286: goto -> 1295
/*    */     //   1289: iinc #31, 1
/*    */     //   1292: goto -> 1153
/*    */     //   1295: aload #10
/*    */     //   1297: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1300: ldc_w 'y_data'
/*    */     //   1303: dload #18
/*    */     //   1305: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1308: aload #9
/*    */     //   1310: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1313: ifeq -> 1343
/*    */     //   1316: aload #9
/*    */     //   1318: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1321: astore #30
/*    */     //   1323: aload #10
/*    */     //   1325: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1328: astore #31
/*    */     //   1330: aload #31
/*    */     //   1332: iconst_1
/*    */     //   1333: invokevirtual m_41764_ : (I)V
/*    */     //   1336: aload #30
/*    */     //   1338: aload #31
/*    */     //   1340: invokestatic giveItemToPlayer : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   1343: aload #8
/*    */     //   1345: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1348: ifeq -> 1389
/*    */     //   1351: aload #8
/*    */     //   1353: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1356: astore #30
/*    */     //   1358: aload #30
/*    */     //   1360: aload #8
/*    */     //   1362: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1365: ifeq -> 1383
/*    */     //   1368: aload #8
/*    */     //   1370: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1373: astore #31
/*    */     //   1375: aload #31
/*    */     //   1377: invokevirtual m_21233_ : ()F
/*    */     //   1380: goto -> 1386
/*    */     //   1383: ldc_w -1.0
/*    */     //   1386: invokevirtual m_21153_ : (F)V
/*    */     //   1389: aload #8
/*    */     //   1391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1394: ldc_w 'owner_name_data'
/*    */     //   1397: aload #9
/*    */     //   1399: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1402: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1407: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   1410: aload #8
/*    */     //   1412: astore #30
/*    */     //   1414: aload #30
/*    */     //   1416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1419: invokevirtual m_5776_ : ()Z
/*    */     //   1422: ifne -> 1517
/*    */     //   1425: aload #30
/*    */     //   1427: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1430: ifnull -> 1517
/*    */     //   1433: aload #30
/*    */     //   1435: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1438: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1441: new net/minecraft/commands/CommandSourceStack
/*    */     //   1444: dup
/*    */     //   1445: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1448: aload #30
/*    */     //   1450: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1453: aload #30
/*    */     //   1455: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1458: aload #30
/*    */     //   1460: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1463: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1466: ifeq -> 1480
/*    */     //   1469: aload #30
/*    */     //   1471: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1474: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1477: goto -> 1481
/*    */     //   1480: aconst_null
/*    */     //   1481: iconst_4
/*    */     //   1482: aload #30
/*    */     //   1484: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1487: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1492: aload #30
/*    */     //   1494: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1497: aload #30
/*    */     //   1499: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1502: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1505: aload #30
/*    */     //   1507: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1510: ldc_w 'data merge entity @s {Invulnerable:1b,PersistenceRequired:1b,NoAI:1b}'
/*    */     //   1513: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1516: pop
/*    */     //   1517: aload #8
/*    */     //   1519: astore #30
/*    */     //   1521: aload #30
/*    */     //   1523: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1526: invokevirtual m_5776_ : ()Z
/*    */     //   1529: ifne -> 1632
/*    */     //   1532: aload #30
/*    */     //   1534: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1537: ifnull -> 1632
/*    */     //   1540: aload #30
/*    */     //   1542: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1545: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1548: new net/minecraft/commands/CommandSourceStack
/*    */     //   1551: dup
/*    */     //   1552: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1555: aload #30
/*    */     //   1557: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1560: aload #30
/*    */     //   1562: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1565: aload #30
/*    */     //   1567: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1570: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1573: ifeq -> 1587
/*    */     //   1576: aload #30
/*    */     //   1578: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1581: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1584: goto -> 1588
/*    */     //   1587: aconst_null
/*    */     //   1588: iconst_4
/*    */     //   1589: aload #30
/*    */     //   1591: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1594: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1599: aload #30
/*    */     //   1601: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1604: aload #30
/*    */     //   1606: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1609: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1612: aload #30
/*    */     //   1614: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1617: dload #16
/*    */     //   1619: dload #18
/*    */     //   1621: dload #20
/*    */     //   1623: <illegal opcode> makeConcatWithConstants : (DDD)Ljava/lang/String;
/*    */     //   1628: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1631: pop
/*    */     //   1632: iload #12
/*    */     //   1634: ifeq -> 2028
/*    */     //   1637: iconst_0
/*    */     //   1638: istore #13
/*    */     //   1640: aload_1
/*    */     //   1641: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1644: ifeq -> 2013
/*    */     //   1647: aload_1
/*    */     //   1648: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1651: astore #30
/*    */     //   1653: aload_1
/*    */     //   1654: astore #31
/*    */     //   1656: aload #30
/*    */     //   1658: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1661: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   1664: new net/minecraft/resources/ResourceLocation
/*    */     //   1667: dup
/*    */     //   1668: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*    */     //   1670: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   1673: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   1676: invokevirtual m_129880_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/server/level/ServerLevel;
/*    */     //   1679: astore_1
/*    */     //   1680: aload_1
/*    */     //   1681: ifnull -> 2010
/*    */     //   1684: new net/minecraft/world/phys/Vec3
/*    */     //   1687: dup
/*    */     //   1688: dload #16
/*    */     //   1690: dload #18
/*    */     //   1692: dload #20
/*    */     //   1694: invokespecial <init> : (DDD)V
/*    */     //   1697: astore #32
/*    */     //   1699: aload_1
/*    */     //   1700: ldc net/minecraft/world/entity/Entity
/*    */     //   1702: new net/minecraft/world/phys/AABB
/*    */     //   1705: dup
/*    */     //   1706: aload #32
/*    */     //   1708: aload #32
/*    */     //   1710: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   1713: ldc2_w 0.5
/*    */     //   1716: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   1719: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   1724: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   1729: astore #33
/*    */     //   1731: aload #33
/*    */     //   1733: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   1738: astore #34
/*    */     //   1740: aload #34
/*    */     //   1742: invokeinterface hasNext : ()Z
/*    */     //   1747: ifeq -> 2010
/*    */     //   1750: aload #34
/*    */     //   1752: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   1757: checkcast net/minecraft/world/entity/Entity
/*    */     //   1760: astore #35
/*    */     //   1762: aload #9
/*    */     //   1764: aload #35
/*    */     //   1766: if_acmpeq -> 2007
/*    */     //   1769: aload #8
/*    */     //   1771: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1774: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1779: aload #35
/*    */     //   1781: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1784: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1789: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1792: ifeq -> 2007
/*    */     //   1795: aload #35
/*    */     //   1797: invokevirtual m_6084_ : ()Z
/*    */     //   1800: ifeq -> 2007
/*    */     //   1803: aload #9
/*    */     //   1805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1808: ldc 'friend_num'
/*    */     //   1810: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1813: aload #35
/*    */     //   1815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1818: ldc 'friend_num_worker'
/*    */     //   1820: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1823: dcmpl
/*    */     //   1824: ifne -> 2007
/*    */     //   1827: iload #13
/*    */     //   1829: ifne -> 1975
/*    */     //   1832: iconst_1
/*    */     //   1833: istore #13
/*    */     //   1835: dconst_0
/*    */     //   1836: dstore #22
/*    */     //   1838: iconst_0
/*    */     //   1839: istore #36
/*    */     //   1841: iload #36
/*    */     //   1843: sipush #10000
/*    */     //   1846: if_icmpge -> 1959
/*    */     //   1849: dload #22
/*    */     //   1851: dconst_1
/*    */     //   1852: dadd
/*    */     //   1853: dstore #22
/*    */     //   1855: dload #22
/*    */     //   1857: invokestatic round : (D)J
/*    */     //   1860: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*    */     //   1865: astore #14
/*    */     //   1867: aload #9
/*    */     //   1869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1872: aload #14
/*    */     //   1874: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1877: dconst_0
/*    */     //   1878: dcmpl
/*    */     //   1879: ifeq -> 1913
/*    */     //   1882: aload #9
/*    */     //   1884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1887: aload #14
/*    */     //   1889: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1894: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1897: aload #35
/*    */     //   1899: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1902: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1907: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   1910: ifeq -> 1953
/*    */     //   1913: aload #9
/*    */     //   1915: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1918: aload #14
/*    */     //   1920: dload #18
/*    */     //   1922: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1925: aload #9
/*    */     //   1927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1930: aload #14
/*    */     //   1932: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1937: aload #35
/*    */     //   1939: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1942: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1947: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   1950: goto -> 1959
/*    */     //   1953: iinc #36, 1
/*    */     //   1956: goto -> 1841
/*    */     //   1959: aload #9
/*    */     //   1961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1964: aload #14
/*    */     //   1966: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1971: dconst_0
/*    */     //   1972: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1975: aload #9
/*    */     //   1977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1980: aload #14
/*    */     //   1982: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1987: aload #9
/*    */     //   1989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1992: aload #14
/*    */     //   1994: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1999: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2002: dconst_1
/*    */     //   2003: dadd
/*    */     //   2004: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2007: goto -> 1740
/*    */     //   2010: aload #31
/*    */     //   2012: astore_1
/*    */     //   2013: aload #9
/*    */     //   2015: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2018: ldc_w 'UpdateSkills'
/*    */     //   2021: iconst_1
/*    */     //   2022: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   2025: goto -> 2068
/*    */     //   2028: aload_1
/*    */     //   2029: dload_2
/*    */     //   2030: dload #4
/*    */     //   2032: dload #6
/*    */     //   2034: new net/minecraft/world/damagesource/DamageSource
/*    */     //   2037: dup
/*    */     //   2038: aload_1
/*    */     //   2039: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   2044: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2047: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   2052: getstatic net/minecraft/world/damagesource/DamageTypes.f_286979_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2055: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   2060: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
/*    */     //   2063: aload #8
/*    */     //   2065: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2068: iload #11
/*    */     //   2070: ifeq -> 2089
/*    */     //   2073: aload_0
/*    */     //   2074: ifnull -> 2089
/*    */     //   2077: aload_0
/*    */     //   2078: invokevirtual isCancelable : ()Z
/*    */     //   2081: ifeq -> 2089
/*    */     //   2084: aload_0
/*    */     //   2085: iconst_1
/*    */     //   2086: invokevirtual setCanceled : (Z)V
/*    */     //   2089: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #54	-> 0
/*    */     //   #55	-> 10
/*    */     //   #56	-> 11
/*    */     //   #57	-> 16
/*    */     //   #58	-> 19
/*    */     //   #59	-> 22
/*    */     //   #60	-> 25
/*    */     //   #61	-> 29
/*    */     //   #62	-> 33
/*    */     //   #63	-> 36
/*    */     //   #64	-> 39
/*    */     //   #65	-> 42
/*    */     //   #66	-> 45
/*    */     //   #67	-> 48
/*    */     //   #68	-> 51
/*    */     //   #69	-> 85
/*    */     //   #70	-> 123
/*    */     //   #71	-> 157
/*    */     //   #72	-> 181
/*    */     //   #73	-> 225
/*    */     //   #74	-> 240
/*    */     //   #75	-> 249
/*    */     //   #76	-> 264
/*    */     //   #77	-> 279
/*    */     //   #78	-> 317
/*    */     //   #79	-> 346
/*    */     //   #80	-> 349
/*    */     //   #81	-> 395
/*    */     //   #82	-> 439
/*    */     //   #83	-> 448
/*    */     //   #85	-> 464
/*    */     //   #86	-> 476
/*    */     //   #88	-> 482
/*    */     //   #89	-> 558
/*    */     //   #90	-> 570
/*    */     //   #93	-> 573
/*    */     //   #94	-> 588
/*    */     //   #96	-> 591
/*    */     //   #97	-> 631
/*    */     //   #99	-> 642
/*    */     //   #100	-> 681
/*    */     //   #101	-> 707
/*    */     //   #102	-> 729
/*    */     //   #103	-> 740
/*    */     //   #105	-> 751
/*    */     //   #106	-> 754
/*    */     //   #108	-> 757
/*    */     //   #109	-> 761
/*    */     //   #110	-> 780
/*    */     //   #111	-> 797
/*    */     //   #112	-> 841
/*    */     //   #113	-> 859
/*    */     //   #114	-> 869
/*    */     //   #110	-> 882
/*    */     //   #117	-> 886
/*    */     //   #118	-> 922
/*    */     //   #119	-> 935
/*    */     //   #120	-> 938
/*    */     //   #121	-> 949
/*    */     //   #122	-> 955
/*    */     //   #123	-> 967
/*    */     //   #124	-> 982
/*    */     //   #125	-> 985
/*    */     //   #126	-> 1008
/*    */     //   #127	-> 1020
/*    */     //   #120	-> 1023
/*    */     //   #130	-> 1029
/*    */     //   #131	-> 1034
/*    */     //   #132	-> 1055
/*    */     //   #133	-> 1068
/*    */     //   #134	-> 1089
/*    */     //   #136	-> 1109
/*    */     //   #137	-> 1118
/*    */     //   #138	-> 1142
/*    */     //   #139	-> 1150
/*    */     //   #140	-> 1171
/*    */     //   #141	-> 1191
/*    */     //   #142	-> 1219
/*    */     //   #143	-> 1247
/*    */     //   #144	-> 1273
/*    */     //   #145	-> 1286
/*    */     //   #139	-> 1289
/*    */     //   #150	-> 1295
/*    */     //   #151	-> 1308
/*    */     //   #152	-> 1323
/*    */     //   #153	-> 1330
/*    */     //   #154	-> 1336
/*    */     //   #156	-> 1343
/*    */     //   #157	-> 1358
/*    */     //   #159	-> 1389
/*    */     //   #161	-> 1410
/*    */     //   #162	-> 1414
/*    */     //   #163	-> 1433
/*    */     //   #164	-> 1484
/*    */     //   #163	-> 1513
/*    */     //   #168	-> 1517
/*    */     //   #169	-> 1521
/*    */     //   #170	-> 1540
/*    */     //   #171	-> 1557
/*    */     //   #172	-> 1591
/*    */     //   #171	-> 1628
/*    */     //   #176	-> 1632
/*    */     //   #177	-> 1637
/*    */     //   #178	-> 1640
/*    */     //   #179	-> 1653
/*    */     //   #180	-> 1656
/*    */     //   #181	-> 1680
/*    */     //   #183	-> 1684
/*    */     //   #184	-> 1699
/*    */     //   #185	-> 1731
/*    */     //   #186	-> 1762
/*    */     //   #187	-> 1769
/*    */     //   #188	-> 1805
/*    */     //   #189	-> 1827
/*    */     //   #190	-> 1832
/*    */     //   #191	-> 1835
/*    */     //   #192	-> 1838
/*    */     //   #193	-> 1849
/*    */     //   #194	-> 1855
/*    */     //   #195	-> 1867
/*    */     //   #196	-> 1913
/*    */     //   #197	-> 1925
/*    */     //   #198	-> 1950
/*    */     //   #192	-> 1953
/*    */     //   #201	-> 1959
/*    */     //   #203	-> 1975
/*    */     //   #206	-> 2007
/*    */     //   #209	-> 2010
/*    */     //   #211	-> 2013
/*    */     //   #213	-> 2028
/*    */     //   #219	-> 2068
/*    */     //   #220	-> 2073
/*    */     //   #221	-> 2084
/*    */     //   #225	-> 2089
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   164	17	28	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   240	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   264	15	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   364	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   410	26	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   503	9	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   536	9	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   662	14	29	_plr	Lnet/minecraft/world/entity/player/Player;
/*    */     //   761	125	30	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   941	88	30	index0	I
/*    */     //   1191	98	32	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
/*    */     //   1153	142	31	_idx	I
/*    */     //   1118	177	30	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
/*    */     //   1330	13	31	_setstack	Lnet/minecraft/world/item/ItemStack;
/*    */     //   1323	20	30	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1375	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1358	31	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1414	103	30	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1521	111	30	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1841	118	36	index1	I
/*    */     //   1762	245	35	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   1699	311	32	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   1731	279	33	_entfound	Ljava/util/List;
/*    */     //   1656	357	31	_worldorig	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   1653	360	30	_origLevel	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   0	2090	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	2090	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	2090	2	x	D
/*    */     //   0	2090	4	y	D
/*    */     //   0	2090	6	z	D
/*    */     //   0	2090	8	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	2090	9	sourceentity	Lnet/minecraft/world/entity/Entity;
/*    */     //   16	2074	10	ITEM1	Lnet/minecraft/world/item/ItemStack;
/*    */     //   19	2071	11	SUCCESS	Z
/*    */     //   22	2068	12	Friend	Z
/*    */     //   25	2065	13	logic_a	Z
/*    */     //   29	2061	14	STR1	Ljava/lang/String;
/*    */     //   33	2057	15	Name	Ljava/lang/String;
/*    */     //   36	2054	16	x_pos	D
/*    */     //   39	2051	18	y_pos	D
/*    */     //   42	2048	20	z_pos	D
/*    */     //   45	2045	22	NUM1	D
/*    */     //   48	2042	24	NUM2	D
/*    */     //   51	2039	26	NUM3	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   1118	177	30	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
/*    */     //   1731	279	33	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Test1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */