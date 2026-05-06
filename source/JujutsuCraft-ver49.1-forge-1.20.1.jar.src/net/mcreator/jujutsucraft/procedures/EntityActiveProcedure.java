/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.event.entity.living.LivingEvent;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class EntityActiveProcedure
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void onEntityTick(LivingEvent.LivingTickEvent event) {
/*  50 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
/*     */   }
/*     */   
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  54 */     execute(null, world, x, y, z, entity);
/*     */   }
/*     */   
/*     */   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #8
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: ldc ''
/*     */     //   8: astore #9
/*     */     //   10: aconst_null
/*     */     //   11: astore #10
/*     */     //   13: aconst_null
/*     */     //   14: astore #11
/*     */     //   16: dconst_0
/*     */     //   17: dstore #12
/*     */     //   19: dconst_0
/*     */     //   20: dstore #14
/*     */     //   22: dconst_0
/*     */     //   23: dstore #16
/*     */     //   25: dconst_0
/*     */     //   26: dstore #18
/*     */     //   28: iconst_0
/*     */     //   29: istore #20
/*     */     //   31: iconst_0
/*     */     //   32: istore #21
/*     */     //   34: iconst_0
/*     */     //   35: istore #22
/*     */     //   37: iconst_0
/*     */     //   38: istore #23
/*     */     //   40: iconst_0
/*     */     //   41: istore #24
/*     */     //   43: iconst_0
/*     */     //   44: istore #25
/*     */     //   46: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   49: astore #26
/*     */     //   51: aload #8
/*     */     //   53: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   56: ifeq -> 85
/*     */     //   59: aload #8
/*     */     //   61: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   64: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   67: new net/minecraft/resources/ResourceLocation
/*     */     //   70: dup
/*     */     //   71: ldc 'forge:ranged_ammo'
/*     */     //   73: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   76: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   79: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   82: ifeq -> 86
/*     */     //   85: return
/*     */     //   86: aload #8
/*     */     //   88: instanceof net/minecraft/world/entity/Mob
/*     */     //   91: ifeq -> 109
/*     */     //   94: aload #8
/*     */     //   96: checkcast net/minecraft/world/entity/Mob
/*     */     //   99: astore #27
/*     */     //   101: aload #27
/*     */     //   103: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   106: goto -> 110
/*     */     //   109: aconst_null
/*     */     //   110: astore #11
/*     */     //   112: aload #11
/*     */     //   114: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   117: ifeq -> 172
/*     */     //   120: aload #8
/*     */     //   122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   125: ldc 'cnt_target'
/*     */     //   127: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   130: dconst_1
/*     */     //   131: dadd
/*     */     //   132: dstore #18
/*     */     //   134: aload #8
/*     */     //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   139: ldc 'cnt_target'
/*     */     //   141: dload #18
/*     */     //   143: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   146: dload #18
/*     */     //   148: ldc2_w 7.0
/*     */     //   151: dcmpl
/*     */     //   152: ifne -> 183
/*     */     //   155: aload_1
/*     */     //   156: aload #8
/*     */     //   158: aload #11
/*     */     //   160: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   163: ifne -> 183
/*     */     //   166: iconst_1
/*     */     //   167: istore #22
/*     */     //   169: goto -> 183
/*     */     //   172: aload #8
/*     */     //   174: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   177: ldc 'cnt_target'
/*     */     //   179: dconst_0
/*     */     //   180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   183: aload #8
/*     */     //   185: getfield f_19797_ : I
/*     */     //   188: bipush #11
/*     */     //   190: irem
/*     */     //   191: ifne -> 1383
/*     */     //   194: aload_1
/*     */     //   195: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   198: getfield BlastGame : Z
/*     */     //   201: ifeq -> 753
/*     */     //   204: iconst_1
/*     */     //   205: istore #25
/*     */     //   207: aload #8
/*     */     //   209: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   212: ifeq -> 257
/*     */     //   215: aload #8
/*     */     //   217: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   220: astore #27
/*     */     //   222: aload #27
/*     */     //   224: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
/*     */     //   227: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
/*     */     //   230: getstatic net/minecraft/world/level/GameType.SURVIVAL : Lnet/minecraft/world/level/GameType;
/*     */     //   233: if_acmpeq -> 250
/*     */     //   236: aload #27
/*     */     //   238: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
/*     */     //   241: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
/*     */     //   244: getstatic net/minecraft/world/level/GameType.ADVENTURE : Lnet/minecraft/world/level/GameType;
/*     */     //   247: if_acmpne -> 254
/*     */     //   250: iconst_1
/*     */     //   251: goto -> 255
/*     */     //   254: iconst_0
/*     */     //   255: istore #25
/*     */     //   257: iload #25
/*     */     //   259: ifeq -> 753
/*     */     //   262: aload #8
/*     */     //   264: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   267: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
/*     */     //   270: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   273: new net/minecraft/resources/ResourceLocation
/*     */     //   276: dup
/*     */     //   277: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*     */     //   279: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   282: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*     */     //   285: if_acmpeq -> 753
/*     */     //   288: aload_1
/*     */     //   289: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   292: getfield BlastGameDistance : D
/*     */     //   295: ldc2_w 0.5
/*     */     //   298: dmul
/*     */     //   299: dstore #18
/*     */     //   301: aload #8
/*     */     //   303: invokevirtual m_20185_ : ()D
/*     */     //   306: aload_1
/*     */     //   307: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   310: getfield BlastGameXCenter : D
/*     */     //   313: dsub
/*     */     //   314: invokestatic abs : (D)D
/*     */     //   317: aload #8
/*     */     //   319: invokevirtual m_20205_ : ()F
/*     */     //   322: f2d
/*     */     //   323: ldc2_w 0.5
/*     */     //   326: dmul
/*     */     //   327: dadd
/*     */     //   328: dload #18
/*     */     //   330: dcmpl
/*     */     //   331: ifgt -> 389
/*     */     //   334: aload #8
/*     */     //   336: invokevirtual m_20186_ : ()D
/*     */     //   339: aload_1
/*     */     //   340: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   343: getfield BlastGameYCenter : D
/*     */     //   346: dsub
/*     */     //   347: invokestatic abs : (D)D
/*     */     //   350: dload #18
/*     */     //   352: dcmpl
/*     */     //   353: ifgt -> 389
/*     */     //   356: aload #8
/*     */     //   358: invokevirtual m_20189_ : ()D
/*     */     //   361: aload_1
/*     */     //   362: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   365: getfield BlastGameZCenter : D
/*     */     //   368: dsub
/*     */     //   369: invokestatic abs : (D)D
/*     */     //   372: aload #8
/*     */     //   374: invokevirtual m_20205_ : ()F
/*     */     //   377: f2d
/*     */     //   378: ldc2_w 0.5
/*     */     //   381: dmul
/*     */     //   382: dadd
/*     */     //   383: dload #18
/*     */     //   385: dcmpl
/*     */     //   386: ifle -> 753
/*     */     //   389: aload #8
/*     */     //   391: new net/minecraft/world/phys/Vec3
/*     */     //   394: dup
/*     */     //   395: aload #8
/*     */     //   397: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   400: invokevirtual m_7096_ : ()D
/*     */     //   403: aload #8
/*     */     //   405: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   408: invokevirtual m_7098_ : ()D
/*     */     //   411: ldc2_w 8.0
/*     */     //   414: invokestatic max : (DD)D
/*     */     //   417: aload #8
/*     */     //   419: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   422: invokevirtual m_7094_ : ()D
/*     */     //   425: invokespecial <init> : (DDD)V
/*     */     //   428: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   431: aload_1
/*     */     //   432: instanceof net/minecraft/world/level/Level
/*     */     //   435: ifeq -> 638
/*     */     //   438: aload_1
/*     */     //   439: checkcast net/minecraft/world/level/Level
/*     */     //   442: astore #27
/*     */     //   444: aload #27
/*     */     //   446: invokevirtual m_5776_ : ()Z
/*     */     //   449: ifne -> 638
/*     */     //   452: aload #27
/*     */     //   454: aconst_null
/*     */     //   455: dload_2
/*     */     //   456: dload #4
/*     */     //   458: dload #6
/*     */     //   460: ldc_w 4.0
/*     */     //   463: getstatic net/minecraft/world/level/Level$ExplosionInteraction.MOB : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   466: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   469: pop
/*     */     //   470: aload #27
/*     */     //   472: aconst_null
/*     */     //   473: dload_2
/*     */     //   474: dload #4
/*     */     //   476: dload #6
/*     */     //   478: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   481: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   484: new net/minecraft/resources/ResourceLocation
/*     */     //   487: dup
/*     */     //   488: ldc_w 'jujutsucraft:flame_explode'
/*     */     //   491: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   494: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   499: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   502: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   505: ldc_w 99.0
/*     */     //   508: fconst_1
/*     */     //   509: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   512: aload #27
/*     */     //   514: aconst_null
/*     */     //   515: dload_2
/*     */     //   516: dload #4
/*     */     //   518: dload #6
/*     */     //   520: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   523: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   526: new net/minecraft/resources/ResourceLocation
/*     */     //   529: dup
/*     */     //   530: ldc_w 'jujutsucraft:glass_crash'
/*     */     //   533: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   536: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   541: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   544: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   547: ldc_w 99.0
/*     */     //   550: fconst_1
/*     */     //   551: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   554: aload #27
/*     */     //   556: aconst_null
/*     */     //   557: dload_2
/*     */     //   558: dload #4
/*     */     //   560: dload #6
/*     */     //   562: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   565: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   568: new net/minecraft/resources/ResourceLocation
/*     */     //   571: dup
/*     */     //   572: ldc_w 'entity.lightning_bolt.impact'
/*     */     //   575: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   578: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   583: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   586: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   589: ldc_w 99.0
/*     */     //   592: fconst_1
/*     */     //   593: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   596: aload #27
/*     */     //   598: aconst_null
/*     */     //   599: dload_2
/*     */     //   600: dload #4
/*     */     //   602: dload #6
/*     */     //   604: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   607: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   610: new net/minecraft/resources/ResourceLocation
/*     */     //   613: dup
/*     */     //   614: ldc_w 'entity.lightning_bolt.thunder'
/*     */     //   617: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   620: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   625: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   628: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   631: ldc_w 99.0
/*     */     //   634: fconst_1
/*     */     //   635: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   638: aload_1
/*     */     //   639: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   642: ifeq -> 748
/*     */     //   645: aload_1
/*     */     //   646: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   649: astore #27
/*     */     //   651: new net/minecraft/commands/CommandSourceStack
/*     */     //   654: dup
/*     */     //   655: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*     */     //   658: new net/minecraft/world/phys/Vec3
/*     */     //   661: dup
/*     */     //   662: dload_2
/*     */     //   663: dload #4
/*     */     //   665: dload #6
/*     */     //   667: invokespecial <init> : (DDD)V
/*     */     //   670: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
/*     */     //   673: aload #27
/*     */     //   675: iconst_4
/*     */     //   676: ldc ''
/*     */     //   678: ldc ''
/*     */     //   680: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   683: aload #27
/*     */     //   685: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   688: aconst_null
/*     */     //   689: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   692: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
/*     */     //   695: astore #28
/*     */     //   697: aload #27
/*     */     //   699: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   702: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   705: aload #28
/*     */     //   707: ldc_w 'particle jujutsucraft:particle_thunder_blue ~ ~ ~ 1 1 1 4 50 force'
/*     */     //   710: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   713: pop
/*     */     //   714: aload #27
/*     */     //   716: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   719: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   722: aload #28
/*     */     //   724: ldc_w 'particle jujutsucraft:particle_broken_glass ~ ~ ~ 1 1 1 4 100 force'
/*     */     //   727: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   730: pop
/*     */     //   731: aload #27
/*     */     //   733: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   736: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*     */     //   739: aload #28
/*     */     //   741: ldc_w 'particle flash ~ ~ ~ 2 2 2 4 100 force'
/*     */     //   744: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*     */     //   747: pop
/*     */     //   748: aload #8
/*     */     //   750: invokevirtual m_6074_ : ()V
/*     */     //   753: aload #8
/*     */     //   755: instanceof net/minecraft/world/entity/player/Player
/*     */     //   758: ifne -> 1296
/*     */     //   761: aload #8
/*     */     //   763: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   766: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
/*     */     //   769: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   772: new net/minecraft/resources/ResourceLocation
/*     */     //   775: dup
/*     */     //   776: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
/*     */     //   778: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   781: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*     */     //   784: if_acmpeq -> 1296
/*     */     //   787: aload #8
/*     */     //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   792: ldc_w 'friend_num_worker'
/*     */     //   795: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   798: dconst_0
/*     */     //   799: dcmpl
/*     */     //   800: ifeq -> 999
/*     */     //   803: aload #8
/*     */     //   805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   808: ldc_w 'cnt_settarget'
/*     */     //   811: aload #8
/*     */     //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   816: ldc_w 'cnt_settarget'
/*     */     //   819: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   822: dconst_1
/*     */     //   823: dadd
/*     */     //   824: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   827: aload #8
/*     */     //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   832: ldc_w 'cnt_settarget'
/*     */     //   835: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   838: dconst_0
/*     */     //   839: dcmpl
/*     */     //   840: ifle -> 999
/*     */     //   843: aload #8
/*     */     //   845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   848: ldc_w 'cnt_settarget'
/*     */     //   851: ldc2_w -3.0
/*     */     //   854: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   857: aload #8
/*     */     //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   862: ldc 'cnt_target'
/*     */     //   864: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   867: ldc2_w 6.0
/*     */     //   870: dcmpg
/*     */     //   871: ifge -> 988
/*     */     //   874: aload #8
/*     */     //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   879: ldc_w 'OWNER_UUID'
/*     */     //   882: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   885: invokevirtual isEmpty : ()Z
/*     */     //   888: ifne -> 988
/*     */     //   891: aload_1
/*     */     //   892: aload #8
/*     */     //   894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   897: ldc_w 'OWNER_UUID'
/*     */     //   900: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   903: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   906: astore #10
/*     */     //   908: aload #10
/*     */     //   910: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   913: ifeq -> 975
/*     */     //   916: aload #8
/*     */     //   918: aload #10
/*     */     //   920: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
/*     */     //   923: ldc2_w 5.0
/*     */     //   926: dcmpl
/*     */     //   927: ifle -> 988
/*     */     //   930: aload #8
/*     */     //   932: instanceof net/minecraft/world/entity/Mob
/*     */     //   935: ifeq -> 972
/*     */     //   938: aload #8
/*     */     //   940: checkcast net/minecraft/world/entity/Mob
/*     */     //   943: astore #27
/*     */     //   945: aload #27
/*     */     //   947: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
/*     */     //   950: aload #10
/*     */     //   952: invokevirtual m_20185_ : ()D
/*     */     //   955: aload #10
/*     */     //   957: invokevirtual m_20186_ : ()D
/*     */     //   960: aload #10
/*     */     //   962: invokevirtual m_20189_ : ()D
/*     */     //   965: ldc2_w 1.25
/*     */     //   968: invokevirtual m_26519_ : (DDDD)Z
/*     */     //   971: pop
/*     */     //   972: goto -> 988
/*     */     //   975: aload #8
/*     */     //   977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   980: ldc_w 'OWNER_UUID'
/*     */     //   983: ldc ''
/*     */     //   985: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   988: aload_1
/*     */     //   989: dload_2
/*     */     //   990: dload #4
/*     */     //   992: dload #6
/*     */     //   994: aload #8
/*     */     //   996: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   999: aload #8
/*     */     //   1001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1004: ldc_w 'TARGET_UUID'
/*     */     //   1007: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1010: invokevirtual isEmpty : ()Z
/*     */     //   1013: ifne -> 1296
/*     */     //   1016: aload_1
/*     */     //   1017: aload #8
/*     */     //   1019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1022: ldc_w 'TARGET_UUID'
/*     */     //   1025: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1028: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   1031: astore #10
/*     */     //   1033: aload #10
/*     */     //   1035: ifnull -> 1293
/*     */     //   1038: aload #10
/*     */     //   1040: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1043: ifeq -> 1287
/*     */     //   1046: aload #10
/*     */     //   1048: invokevirtual m_6084_ : ()Z
/*     */     //   1051: ifeq -> 1287
/*     */     //   1054: iconst_1
/*     */     //   1055: istore #25
/*     */     //   1057: aload #10
/*     */     //   1059: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   1062: ifeq -> 1107
/*     */     //   1065: aload #10
/*     */     //   1067: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   1070: astore #27
/*     */     //   1072: aload #27
/*     */     //   1074: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
/*     */     //   1077: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
/*     */     //   1080: getstatic net/minecraft/world/level/GameType.SURVIVAL : Lnet/minecraft/world/level/GameType;
/*     */     //   1083: if_acmpeq -> 1100
/*     */     //   1086: aload #27
/*     */     //   1088: getfield f_8941_ : Lnet/minecraft/server/level/ServerPlayerGameMode;
/*     */     //   1091: invokevirtual m_9290_ : ()Lnet/minecraft/world/level/GameType;
/*     */     //   1094: getstatic net/minecraft/world/level/GameType.ADVENTURE : Lnet/minecraft/world/level/GameType;
/*     */     //   1097: if_acmpne -> 1104
/*     */     //   1100: iconst_1
/*     */     //   1101: goto -> 1105
/*     */     //   1104: iconst_0
/*     */     //   1105: istore #25
/*     */     //   1107: iload #25
/*     */     //   1109: ifeq -> 1281
/*     */     //   1112: aload #8
/*     */     //   1114: instanceof net/minecraft/world/entity/Mob
/*     */     //   1117: ifeq -> 1135
/*     */     //   1120: aload #8
/*     */     //   1122: checkcast net/minecraft/world/entity/Mob
/*     */     //   1125: astore #27
/*     */     //   1127: aload #27
/*     */     //   1129: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1132: goto -> 1136
/*     */     //   1135: aconst_null
/*     */     //   1136: aload #10
/*     */     //   1138: if_acmpeq -> 1296
/*     */     //   1141: aload #8
/*     */     //   1143: instanceof net/minecraft/world/entity/Mob
/*     */     //   1146: ifeq -> 1164
/*     */     //   1149: aload #8
/*     */     //   1151: checkcast net/minecraft/world/entity/Mob
/*     */     //   1154: astore #28
/*     */     //   1156: aload #28
/*     */     //   1158: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
/*     */     //   1161: invokevirtual m_26573_ : ()V
/*     */     //   1164: aload #8
/*     */     //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1169: ldc 'cnt_target'
/*     */     //   1171: aload #8
/*     */     //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1176: ldc 'cnt_target'
/*     */     //   1178: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1181: ldc2_w 20.0
/*     */     //   1184: invokestatic max : (DD)D
/*     */     //   1187: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1190: aload #8
/*     */     //   1192: instanceof net/minecraft/world/entity/Mob
/*     */     //   1195: ifeq -> 1227
/*     */     //   1198: aload #8
/*     */     //   1200: checkcast net/minecraft/world/entity/Mob
/*     */     //   1203: astore #28
/*     */     //   1205: aload #10
/*     */     //   1207: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1210: ifeq -> 1227
/*     */     //   1213: aload #10
/*     */     //   1215: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1218: astore #29
/*     */     //   1220: aload #28
/*     */     //   1222: aload #29
/*     */     //   1224: invokevirtual m_6710_ : (Lnet/minecraft/world/entity/LivingEntity;)V
/*     */     //   1227: aload #8
/*     */     //   1229: instanceof net/minecraft/world/entity/PathfinderMob
/*     */     //   1232: ifeq -> 1264
/*     */     //   1235: aload #8
/*     */     //   1237: checkcast net/minecraft/world/entity/PathfinderMob
/*     */     //   1240: astore #28
/*     */     //   1242: aload #28
/*     */     //   1244: getfield f_21346_ : Lnet/minecraft/world/entity/ai/goal/GoalSelector;
/*     */     //   1247: iconst_1
/*     */     //   1248: new net/minecraft/world/entity/ai/goal/target/HurtByTargetGoal
/*     */     //   1251: dup
/*     */     //   1252: aload #28
/*     */     //   1254: iconst_0
/*     */     //   1255: anewarray java/lang/Class
/*     */     //   1258: invokespecial <init> : (Lnet/minecraft/world/entity/PathfinderMob;[Ljava/lang/Class;)V
/*     */     //   1261: invokevirtual m_25352_ : (ILnet/minecraft/world/entity/ai/goal/Goal;)V
/*     */     //   1264: aload_1
/*     */     //   1265: aload #8
/*     */     //   1267: aload #10
/*     */     //   1269: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1272: ifne -> 1296
/*     */     //   1275: iconst_1
/*     */     //   1276: istore #22
/*     */     //   1278: goto -> 1296
/*     */     //   1281: iconst_1
/*     */     //   1282: istore #22
/*     */     //   1284: goto -> 1296
/*     */     //   1287: iconst_1
/*     */     //   1288: istore #22
/*     */     //   1290: goto -> 1296
/*     */     //   1293: iconst_1
/*     */     //   1294: istore #22
/*     */     //   1296: iload #22
/*     */     //   1298: ifeq -> 1383
/*     */     //   1301: aload #8
/*     */     //   1303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1306: ldc_w 'TARGET_UUID'
/*     */     //   1309: ldc ''
/*     */     //   1311: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1314: aload #8
/*     */     //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1319: ldc 'cnt_target'
/*     */     //   1321: dconst_0
/*     */     //   1322: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1325: aload #8
/*     */     //   1327: instanceof net/minecraft/world/entity/Mob
/*     */     //   1330: ifeq -> 1383
/*     */     //   1333: aload #8
/*     */     //   1335: checkcast net/minecraft/world/entity/Mob
/*     */     //   1338: astore #27
/*     */     //   1340: aload #27
/*     */     //   1342: aconst_null
/*     */     //   1343: invokevirtual m_6710_ : (Lnet/minecraft/world/entity/LivingEntity;)V
/*     */     //   1346: aload #8
/*     */     //   1348: instanceof net/minecraft/world/entity/PathfinderMob
/*     */     //   1351: ifeq -> 1383
/*     */     //   1354: aload #8
/*     */     //   1356: checkcast net/minecraft/world/entity/PathfinderMob
/*     */     //   1359: astore #28
/*     */     //   1361: aload #28
/*     */     //   1363: getfield f_21346_ : Lnet/minecraft/world/entity/ai/goal/GoalSelector;
/*     */     //   1366: iconst_1
/*     */     //   1367: new net/minecraft/world/entity/ai/goal/target/HurtByTargetGoal
/*     */     //   1370: dup
/*     */     //   1371: aload #28
/*     */     //   1373: iconst_0
/*     */     //   1374: anewarray java/lang/Class
/*     */     //   1377: invokespecial <init> : (Lnet/minecraft/world/entity/PathfinderMob;[Ljava/lang/Class;)V
/*     */     //   1380: invokevirtual m_25352_ : (ILnet/minecraft/world/entity/ai/goal/Goal;)V
/*     */     //   1383: aload #8
/*     */     //   1385: invokevirtual m_6084_ : ()Z
/*     */     //   1388: ifeq -> 2689
/*     */     //   1391: aload #8
/*     */     //   1393: getfield f_19797_ : I
/*     */     //   1396: bipush #20
/*     */     //   1398: irem
/*     */     //   1399: ifne -> 2689
/*     */     //   1402: aload #8
/*     */     //   1404: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1407: ifeq -> 1428
/*     */     //   1410: aload #8
/*     */     //   1412: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1415: astore #27
/*     */     //   1417: aload #27
/*     */     //   1419: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*     */     //   1422: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*     */     //   1425: goto -> 1431
/*     */     //   1428: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1431: astore #26
/*     */     //   1433: aload #26
/*     */     //   1435: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1438: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1441: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1444: if_acmpeq -> 1461
/*     */     //   1447: aload #26
/*     */     //   1449: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1452: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_BODY_HELMET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1455: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1458: if_acmpne -> 2689
/*     */     //   1461: aload #8
/*     */     //   1463: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1466: ifeq -> 1500
/*     */     //   1469: aload #8
/*     */     //   1471: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1474: ifeq -> 1500
/*     */     //   1477: aload #8
/*     */     //   1479: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1482: astore #27
/*     */     //   1484: aload #27
/*     */     //   1486: invokevirtual m_36335_ : ()Lnet/minecraft/world/item/ItemCooldowns;
/*     */     //   1489: aload #26
/*     */     //   1491: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1494: invokevirtual m_41519_ : (Lnet/minecraft/world/item/Item;)Z
/*     */     //   1497: ifne -> 2689
/*     */     //   1500: aload #26
/*     */     //   1502: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1505: ldc_w 'cnt_adaptation'
/*     */     //   1508: aload #26
/*     */     //   1510: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1513: ldc_w 'cnt_adaptation'
/*     */     //   1516: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1519: dconst_1
/*     */     //   1520: dadd
/*     */     //   1521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1524: aload #8
/*     */     //   1526: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1529: aconst_null
/*     */     //   1530: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1533: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1536: dup
/*     */     //   1537: invokespecial <init> : ()V
/*     */     //   1540: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1543: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1546: astore #28
/*     */     //   1548: aload #8
/*     */     //   1550: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1553: ifeq -> 1588
/*     */     //   1556: aload #28
/*     */     //   1558: getfield PlayerCurseTechnique : D
/*     */     //   1561: ldc2_w 16.0
/*     */     //   1564: dcmpl
/*     */     //   1565: ifeq -> 1580
/*     */     //   1568: aload #28
/*     */     //   1570: getfield PlayerCurseTechnique2 : D
/*     */     //   1573: ldc2_w 16.0
/*     */     //   1576: dcmpl
/*     */     //   1577: ifne -> 1584
/*     */     //   1580: iconst_1
/*     */     //   1581: goto -> 1609
/*     */     //   1584: iconst_0
/*     */     //   1585: goto -> 1609
/*     */     //   1588: aload #8
/*     */     //   1590: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
/*     */     //   1593: ifne -> 1604
/*     */     //   1596: aload #8
/*     */     //   1598: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
/*     */     //   1601: ifeq -> 1608
/*     */     //   1604: iconst_1
/*     */     //   1605: goto -> 1609
/*     */     //   1608: iconst_0
/*     */     //   1609: istore #23
/*     */     //   1611: iconst_0
/*     */     //   1612: istore #20
/*     */     //   1614: iconst_0
/*     */     //   1615: istore #21
/*     */     //   1617: dconst_1
/*     */     //   1618: dstore #18
/*     */     //   1620: dconst_0
/*     */     //   1621: dstore #14
/*     */     //   1623: dconst_0
/*     */     //   1624: dstore #16
/*     */     //   1626: aload #26
/*     */     //   1628: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1631: ldc_w 'cnt_adaptation'
/*     */     //   1634: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1637: ldc2_w 6.0
/*     */     //   1640: dcmpl
/*     */     //   1641: iflt -> 1816
/*     */     //   1644: aload #26
/*     */     //   1646: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1649: ldc_w 'cnt_adaptation'
/*     */     //   1652: dconst_0
/*     */     //   1653: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1656: iconst_1
/*     */     //   1657: istore #21
/*     */     //   1659: iload #23
/*     */     //   1661: ifeq -> 1816
/*     */     //   1664: aload #8
/*     */     //   1666: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1669: ifeq -> 1687
/*     */     //   1672: aload #8
/*     */     //   1674: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1677: astore #29
/*     */     //   1679: aload #29
/*     */     //   1681: invokevirtual m_21223_ : ()F
/*     */     //   1684: goto -> 1690
/*     */     //   1687: ldc_w -1.0
/*     */     //   1690: aload #8
/*     */     //   1692: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1695: ifeq -> 1713
/*     */     //   1698: aload #8
/*     */     //   1700: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1703: astore #30
/*     */     //   1705: aload #30
/*     */     //   1707: invokevirtual m_21233_ : ()F
/*     */     //   1710: goto -> 1716
/*     */     //   1713: ldc_w -1.0
/*     */     //   1716: fcmpg
/*     */     //   1717: ifge -> 1804
/*     */     //   1720: aload #26
/*     */     //   1722: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1725: ldc_w 'cnt_heal'
/*     */     //   1728: aload #26
/*     */     //   1730: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1733: ldc_w 'cnt_heal'
/*     */     //   1736: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1739: dconst_1
/*     */     //   1740: dadd
/*     */     //   1741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1744: aload #26
/*     */     //   1746: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1749: ldc_w 'cnt_heal'
/*     */     //   1752: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1755: ldc2_w 2.0
/*     */     //   1758: dcmpl
/*     */     //   1759: iflt -> 1816
/*     */     //   1762: aload #26
/*     */     //   1764: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1767: ldc_w 'cnt_heal'
/*     */     //   1770: dconst_0
/*     */     //   1771: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1774: dload #16
/*     */     //   1776: aload #8
/*     */     //   1778: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1781: ifeq -> 1790
/*     */     //   1784: ldc2_w 0.2
/*     */     //   1787: goto -> 1793
/*     */     //   1790: ldc2_w 0.1
/*     */     //   1793: invokestatic max : (DD)D
/*     */     //   1796: dstore #16
/*     */     //   1798: iconst_1
/*     */     //   1799: istore #20
/*     */     //   1801: goto -> 1816
/*     */     //   1804: aload #26
/*     */     //   1806: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1809: ldc_w 'cnt_heal'
/*     */     //   1812: dconst_0
/*     */     //   1813: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1816: iconst_0
/*     */     //   1817: istore #29
/*     */     //   1819: iload #29
/*     */     //   1821: sipush #800
/*     */     //   1824: if_icmpge -> 2325
/*     */     //   1827: aload #26
/*     */     //   1829: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1832: dload #18
/*     */     //   1834: invokestatic round : (D)J
/*     */     //   1837: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
/*     */     //   1842: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1845: astore #9
/*     */     //   1847: aload #9
/*     */     //   1849: ldc ''
/*     */     //   1851: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   1854: ifeq -> 1860
/*     */     //   1857: goto -> 2325
/*     */     //   1860: aload #26
/*     */     //   1862: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1865: aload #9
/*     */     //   1867: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1870: dconst_0
/*     */     //   1871: dcmpl
/*     */     //   1872: ifle -> 2313
/*     */     //   1875: aload #26
/*     */     //   1877: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1880: aload #9
/*     */     //   1882: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1885: ldc2_w 1000.0
/*     */     //   1888: dcmpg
/*     */     //   1889: ifge -> 2313
/*     */     //   1892: new net/mcreator/jujutsucraft/procedures/EntityActiveProcedure$1
/*     */     //   1895: dup
/*     */     //   1896: invokespecial <init> : ()V
/*     */     //   1899: aload #9
/*     */     //   1901: ldc_w 'skill'
/*     */     //   1904: ldc ''
/*     */     //   1906: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   1909: invokevirtual convert : (Ljava/lang/String;)D
/*     */     //   1912: ldc2_w 205.0
/*     */     //   1915: dcmpl
/*     */     //   1916: iflt -> 1950
/*     */     //   1919: new net/mcreator/jujutsucraft/procedures/EntityActiveProcedure$2
/*     */     //   1922: dup
/*     */     //   1923: invokespecial <init> : ()V
/*     */     //   1926: aload #9
/*     */     //   1928: ldc_w 'skill'
/*     */     //   1931: ldc ''
/*     */     //   1933: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   1936: invokevirtual convert : (Ljava/lang/String;)D
/*     */     //   1939: ldc2_w 220.0
/*     */     //   1942: dcmpg
/*     */     //   1943: ifgt -> 1950
/*     */     //   1946: iconst_1
/*     */     //   1947: goto -> 1951
/*     */     //   1950: iconst_0
/*     */     //   1951: istore #24
/*     */     //   1953: aload #26
/*     */     //   1955: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1958: aload #9
/*     */     //   1960: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1963: dstore #12
/*     */     //   1965: iload #24
/*     */     //   1967: ifne -> 1981
/*     */     //   1970: aload #9
/*     */     //   1972: ldc_w 'domain'
/*     */     //   1975: invokevirtual contains : (Ljava/lang/CharSequence;)Z
/*     */     //   1978: ifeq -> 1987
/*     */     //   1981: ldc2_w 4.0
/*     */     //   1984: goto -> 1990
/*     */     //   1987: ldc2_w 20.0
/*     */     //   1990: dstore #14
/*     */     //   1992: aload #26
/*     */     //   1994: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1997: aload #9
/*     */     //   1999: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2002: ldc2_w 100.0
/*     */     //   2005: dcmpl
/*     */     //   2006: iflt -> 2021
/*     */     //   2009: dload #14
/*     */     //   2011: ldc2_w 0.5
/*     */     //   2014: dmul
/*     */     //   2015: invokestatic round : (D)J
/*     */     //   2018: l2d
/*     */     //   2019: dstore #14
/*     */     //   2021: aload #26
/*     */     //   2023: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2026: aload #9
/*     */     //   2028: aload #26
/*     */     //   2030: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2033: aload #9
/*     */     //   2035: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2038: dload #14
/*     */     //   2040: dadd
/*     */     //   2041: invokestatic round : (D)J
/*     */     //   2044: l2d
/*     */     //   2045: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2048: dload #12
/*     */     //   2050: ldc2_w 100.0
/*     */     //   2053: dcmpg
/*     */     //   2054: ifge -> 2159
/*     */     //   2057: aload #26
/*     */     //   2059: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2062: aload #9
/*     */     //   2064: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2067: ldc2_w 100.0
/*     */     //   2070: dcmpl
/*     */     //   2071: iflt -> 2159
/*     */     //   2074: iload #21
/*     */     //   2076: ifeq -> 2139
/*     */     //   2079: aload #8
/*     */     //   2081: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2084: ifeq -> 2123
/*     */     //   2087: aload #8
/*     */     //   2089: checkcast net/minecraft/world/entity/player/Player
/*     */     //   2092: astore #30
/*     */     //   2094: aload #30
/*     */     //   2096: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2099: invokevirtual m_5776_ : ()Z
/*     */     //   2102: ifne -> 2123
/*     */     //   2105: aload #30
/*     */     //   2107: ldc_w 'jujutsu.message.adaptation_complete'
/*     */     //   2110: invokestatic m_237115_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2113: invokevirtual getString : ()Ljava/lang/String;
/*     */     //   2116: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
/*     */     //   2119: iconst_0
/*     */     //   2120: invokevirtual m_5661_ : (Lnet/minecraft/network/chat/Component;Z)V
/*     */     //   2123: dload #16
/*     */     //   2125: ldc2_w 0.2
/*     */     //   2128: invokestatic max : (DD)D
/*     */     //   2131: dstore #16
/*     */     //   2133: iconst_1
/*     */     //   2134: istore #20
/*     */     //   2136: goto -> 2313
/*     */     //   2139: aload #26
/*     */     //   2141: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2144: aload #9
/*     */     //   2146: ldc_w 99.0
/*     */     //   2149: invokestatic round : (F)I
/*     */     //   2152: i2d
/*     */     //   2153: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2156: goto -> 2313
/*     */     //   2159: aload #26
/*     */     //   2161: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2164: aload #9
/*     */     //   2166: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2169: ldc2_w 1000.0
/*     */     //   2172: dcmpl
/*     */     //   2173: iflt -> 2224
/*     */     //   2176: iload #21
/*     */     //   2178: ifeq -> 2204
/*     */     //   2181: aload #26
/*     */     //   2183: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2186: aload #9
/*     */     //   2188: ldc_w 1000.0
/*     */     //   2191: invokestatic round : (F)I
/*     */     //   2194: i2d
/*     */     //   2195: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2198: iconst_1
/*     */     //   2199: istore #20
/*     */     //   2201: goto -> 2313
/*     */     //   2204: aload #26
/*     */     //   2206: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2209: aload #9
/*     */     //   2211: ldc_w 999.0
/*     */     //   2214: invokestatic round : (F)I
/*     */     //   2217: i2d
/*     */     //   2218: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2221: goto -> 2313
/*     */     //   2224: aload #26
/*     */     //   2226: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2229: aload #9
/*     */     //   2231: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2234: ldc2_w 100.0
/*     */     //   2237: ddiv
/*     */     //   2238: invokestatic floor : (D)D
/*     */     //   2241: dload #12
/*     */     //   2243: ldc2_w 100.0
/*     */     //   2246: ddiv
/*     */     //   2247: invokestatic floor : (D)D
/*     */     //   2250: dcmpl
/*     */     //   2251: ifle -> 2280
/*     */     //   2254: iload #21
/*     */     //   2256: ifeq -> 2265
/*     */     //   2259: iconst_1
/*     */     //   2260: istore #20
/*     */     //   2262: goto -> 2313
/*     */     //   2265: aload #26
/*     */     //   2267: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2270: aload #9
/*     */     //   2272: dload #12
/*     */     //   2274: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2277: goto -> 2313
/*     */     //   2280: iload #24
/*     */     //   2282: ifeq -> 2313
/*     */     //   2285: aload #26
/*     */     //   2287: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2290: aload #9
/*     */     //   2292: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2295: dconst_1
/*     */     //   2296: dsub
/*     */     //   2297: ldc2_w 20.0
/*     */     //   2300: drem
/*     */     //   2301: dconst_0
/*     */     //   2302: dcmpl
/*     */     //   2303: ifne -> 2310
/*     */     //   2306: iconst_1
/*     */     //   2307: goto -> 2311
/*     */     //   2310: iconst_0
/*     */     //   2311: istore #20
/*     */     //   2313: dload #18
/*     */     //   2315: dconst_1
/*     */     //   2316: dadd
/*     */     //   2317: dstore #18
/*     */     //   2319: iinc #29, 1
/*     */     //   2322: goto -> 1819
/*     */     //   2325: iload #20
/*     */     //   2327: ifeq -> 2689
/*     */     //   2330: aload #8
/*     */     //   2332: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade010Entity
/*     */     //   2335: ifne -> 2443
/*     */     //   2338: aload_1
/*     */     //   2339: instanceof net/minecraft/world/level/Level
/*     */     //   2342: ifeq -> 2443
/*     */     //   2345: aload_1
/*     */     //   2346: checkcast net/minecraft/world/level/Level
/*     */     //   2349: astore #29
/*     */     //   2351: aload #29
/*     */     //   2353: invokevirtual m_5776_ : ()Z
/*     */     //   2356: ifne -> 2404
/*     */     //   2359: aload #29
/*     */     //   2361: aconst_null
/*     */     //   2362: dload_2
/*     */     //   2363: dload #4
/*     */     //   2365: dload #6
/*     */     //   2367: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   2370: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2373: new net/minecraft/resources/ResourceLocation
/*     */     //   2376: dup
/*     */     //   2377: ldc_w 'jujutsucraft:gacon'
/*     */     //   2380: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2383: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2388: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2391: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2394: ldc_w 0.5
/*     */     //   2397: fconst_1
/*     */     //   2398: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   2401: goto -> 2443
/*     */     //   2404: aload #29
/*     */     //   2406: dload_2
/*     */     //   2407: dload #4
/*     */     //   2409: dload #6
/*     */     //   2411: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   2414: new net/minecraft/resources/ResourceLocation
/*     */     //   2417: dup
/*     */     //   2418: ldc_w 'jujutsucraft:gacon'
/*     */     //   2421: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2424: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   2429: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   2432: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   2435: ldc_w 0.5
/*     */     //   2438: fconst_1
/*     */     //   2439: iconst_0
/*     */     //   2440: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   2443: iload #23
/*     */     //   2445: ifeq -> 2689
/*     */     //   2448: iload #21
/*     */     //   2450: ifeq -> 2689
/*     */     //   2453: dload #16
/*     */     //   2455: dconst_0
/*     */     //   2456: dcmpl
/*     */     //   2457: ifle -> 2689
/*     */     //   2460: aload #8
/*     */     //   2462: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2465: ifeq -> 2539
/*     */     //   2468: aload #8
/*     */     //   2470: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2473: astore #29
/*     */     //   2475: aload #29
/*     */     //   2477: aload #8
/*     */     //   2479: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2482: ifeq -> 2500
/*     */     //   2485: aload #8
/*     */     //   2487: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2490: astore #30
/*     */     //   2492: aload #30
/*     */     //   2494: invokevirtual m_21223_ : ()F
/*     */     //   2497: goto -> 2503
/*     */     //   2500: ldc_w -1.0
/*     */     //   2503: f2d
/*     */     //   2504: aload #8
/*     */     //   2506: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2509: ifeq -> 2527
/*     */     //   2512: aload #8
/*     */     //   2514: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2517: astore #31
/*     */     //   2519: aload #31
/*     */     //   2521: invokevirtual m_21233_ : ()F
/*     */     //   2524: goto -> 2530
/*     */     //   2527: ldc_w -1.0
/*     */     //   2530: f2d
/*     */     //   2531: dload #16
/*     */     //   2533: dmul
/*     */     //   2534: dadd
/*     */     //   2535: d2f
/*     */     //   2536: invokevirtual m_21153_ : (F)V
/*     */     //   2539: aload #8
/*     */     //   2541: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2544: ifeq -> 2563
/*     */     //   2547: aload #8
/*     */     //   2549: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2552: astore #29
/*     */     //   2554: aload #29
/*     */     //   2556: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2559: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2562: pop
/*     */     //   2563: aload #26
/*     */     //   2565: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2568: ldc_w 'skill205'
/*     */     //   2571: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2574: ldc2_w 1000.0
/*     */     //   2577: dcmpl
/*     */     //   2578: iflt -> 2689
/*     */     //   2581: aload #8
/*     */     //   2583: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   2586: ifeq -> 2689
/*     */     //   2589: aload #8
/*     */     //   2591: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   2594: astore #29
/*     */     //   2596: aload #29
/*     */     //   2598: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*     */     //   2601: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*     */     //   2604: new net/minecraft/resources/ResourceLocation
/*     */     //   2607: dup
/*     */     //   2608: ldc_w 'jujutsucraft:skill_dismantle_cut_the_world'
/*     */     //   2611: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2614: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*     */     //   2617: astore #30
/*     */     //   2619: aload #29
/*     */     //   2621: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*     */     //   2624: aload #30
/*     */     //   2626: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*     */     //   2629: astore #31
/*     */     //   2631: aload #31
/*     */     //   2633: invokevirtual m_8193_ : ()Z
/*     */     //   2636: ifne -> 2689
/*     */     //   2639: aload #31
/*     */     //   2641: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*     */     //   2644: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   2649: astore #32
/*     */     //   2651: aload #32
/*     */     //   2653: invokeinterface hasNext : ()Z
/*     */     //   2658: ifeq -> 2689
/*     */     //   2661: aload #32
/*     */     //   2663: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   2668: checkcast java/lang/String
/*     */     //   2671: astore #33
/*     */     //   2673: aload #29
/*     */     //   2675: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*     */     //   2678: aload #30
/*     */     //   2680: aload #33
/*     */     //   2682: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*     */     //   2685: pop
/*     */     //   2686: goto -> 2651
/*     */     //   2689: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #58	-> 0
/*     */     //   #59	-> 5
/*     */     //   #60	-> 6
/*     */     //   #61	-> 10
/*     */     //   #62	-> 13
/*     */     //   #63	-> 16
/*     */     //   #64	-> 19
/*     */     //   #65	-> 22
/*     */     //   #66	-> 25
/*     */     //   #67	-> 28
/*     */     //   #68	-> 31
/*     */     //   #69	-> 34
/*     */     //   #70	-> 37
/*     */     //   #71	-> 40
/*     */     //   #72	-> 43
/*     */     //   #73	-> 46
/*     */     //   #74	-> 51
/*     */     //   #75	-> 85
/*     */     //   #77	-> 86
/*     */     //   #78	-> 112
/*     */     //   #79	-> 120
/*     */     //   #80	-> 134
/*     */     //   #81	-> 146
/*     */     //   #82	-> 155
/*     */     //   #83	-> 166
/*     */     //   #87	-> 172
/*     */     //   #89	-> 183
/*     */     //   #90	-> 194
/*     */     //   #91	-> 204
/*     */     //   #92	-> 207
/*     */     //   #93	-> 222
/*     */     //   #95	-> 257
/*     */     //   #96	-> 288
/*     */     //   #97	-> 301
/*     */     //   #98	-> 336
/*     */     //   #99	-> 358
/*     */     //   #100	-> 389
/*     */     //   #101	-> 431
/*     */     //   #102	-> 452
/*     */     //   #103	-> 470
/*     */     //   #104	-> 512
/*     */     //   #105	-> 554
/*     */     //   #106	-> 596
/*     */     //   #108	-> 638
/*     */     //   #109	-> 651
/*     */     //   #110	-> 697
/*     */     //   #111	-> 714
/*     */     //   #112	-> 731
/*     */     //   #114	-> 748
/*     */     //   #118	-> 753
/*     */     //   #119	-> 787
/*     */     //   #120	-> 803
/*     */     //   #121	-> 827
/*     */     //   #122	-> 843
/*     */     //   #123	-> 857
/*     */     //   #124	-> 874
/*     */     //   #125	-> 891
/*     */     //   #126	-> 908
/*     */     //   #127	-> 916
/*     */     //   #128	-> 930
/*     */     //   #129	-> 945
/*     */     //   #132	-> 975
/*     */     //   #136	-> 988
/*     */     //   #139	-> 999
/*     */     //   #140	-> 1016
/*     */     //   #141	-> 1033
/*     */     //   #142	-> 1038
/*     */     //   #143	-> 1054
/*     */     //   #144	-> 1057
/*     */     //   #145	-> 1072
/*     */     //   #147	-> 1107
/*     */     //   #148	-> 1112
/*     */     //   #149	-> 1141
/*     */     //   #150	-> 1156
/*     */     //   #151	-> 1164
/*     */     //   #152	-> 1190
/*     */     //   #153	-> 1220
/*     */     //   #154	-> 1227
/*     */     //   #155	-> 1242
/*     */     //   #157	-> 1264
/*     */     //   #158	-> 1275
/*     */     //   #162	-> 1281
/*     */     //   #165	-> 1287
/*     */     //   #168	-> 1293
/*     */     //   #172	-> 1296
/*     */     //   #173	-> 1301
/*     */     //   #174	-> 1314
/*     */     //   #175	-> 1325
/*     */     //   #176	-> 1340
/*     */     //   #177	-> 1346
/*     */     //   #178	-> 1361
/*     */     //   #183	-> 1383
/*     */     //   #184	-> 1391
/*     */     //   #185	-> 1402
/*     */     //   #186	-> 1433
/*     */     //   #187	-> 1461
/*     */     //   #188	-> 1500
/*     */     //   #189	-> 1524
/*     */     //   #190	-> 1548
/*     */     //   #191	-> 1556
/*     */     //   #192	-> 1588
/*     */     //   #193	-> 1611
/*     */     //   #194	-> 1614
/*     */     //   #195	-> 1617
/*     */     //   #196	-> 1620
/*     */     //   #197	-> 1623
/*     */     //   #198	-> 1626
/*     */     //   #199	-> 1644
/*     */     //   #200	-> 1656
/*     */     //   #201	-> 1659
/*     */     //   #202	-> 1664
/*     */     //   #203	-> 1720
/*     */     //   #204	-> 1744
/*     */     //   #205	-> 1762
/*     */     //   #206	-> 1774
/*     */     //   #207	-> 1798
/*     */     //   #210	-> 1804
/*     */     //   #214	-> 1816
/*     */     //   #215	-> 1827
/*     */     //   #216	-> 1847
/*     */     //   #217	-> 1857
/*     */     //   #219	-> 1860
/*     */     //   #220	-> 1892
/*     */     //   #228	-> 1906
/*     */     //   #236	-> 1933
/*     */     //   #237	-> 1953
/*     */     //   #238	-> 1965
/*     */     //   #239	-> 1992
/*     */     //   #240	-> 2009
/*     */     //   #242	-> 2021
/*     */     //   #243	-> 2048
/*     */     //   #244	-> 2074
/*     */     //   #245	-> 2079
/*     */     //   #246	-> 2105
/*     */     //   #247	-> 2123
/*     */     //   #248	-> 2133
/*     */     //   #250	-> 2139
/*     */     //   #252	-> 2159
/*     */     //   #253	-> 2176
/*     */     //   #254	-> 2181
/*     */     //   #255	-> 2198
/*     */     //   #257	-> 2204
/*     */     //   #259	-> 2224
/*     */     //   #260	-> 2254
/*     */     //   #261	-> 2259
/*     */     //   #263	-> 2265
/*     */     //   #266	-> 2280
/*     */     //   #267	-> 2285
/*     */     //   #271	-> 2313
/*     */     //   #214	-> 2319
/*     */     //   #274	-> 2325
/*     */     //   #275	-> 2330
/*     */     //   #276	-> 2338
/*     */     //   #277	-> 2351
/*     */     //   #278	-> 2359
/*     */     //   #280	-> 2404
/*     */     //   #284	-> 2443
/*     */     //   #285	-> 2460
/*     */     //   #286	-> 2475
/*     */     //   #287	-> 2539
/*     */     //   #288	-> 2554
/*     */     //   #289	-> 2563
/*     */     //   #290	-> 2581
/*     */     //   #291	-> 2596
/*     */     //   #292	-> 2619
/*     */     //   #293	-> 2631
/*     */     //   #294	-> 2639
/*     */     //   #295	-> 2673
/*     */     //   #305	-> 2689
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   101	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   222	35	27	sp	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   444	194	27	_level	Lnet/minecraft/world/level/Level;
/*     */     //   697	51	28	source	Lnet/minecraft/commands/CommandSourceStack;
/*     */     //   651	97	27	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   945	27	27	_entity	Lnet/minecraft/world/entity/Mob;
/*     */     //   1072	35	27	sp	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   1127	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1156	8	28	_entity	Lnet/minecraft/world/entity/Mob;
/*     */     //   1205	22	28	_entity	Lnet/minecraft/world/entity/Mob;
/*     */     //   1220	7	29	_ent	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1242	22	28	_pathfinderMob	Lnet/minecraft/world/entity/PathfinderMob;
/*     */     //   1361	22	28	_pathfinderMob	Lnet/minecraft/world/entity/PathfinderMob;
/*     */     //   1340	43	27	_entity	Lnet/minecraft/world/entity/Mob;
/*     */     //   1417	11	27	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1484	16	27	_plrCldCheck56	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1679	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1705	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2094	29	30	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1819	506	29	index0	I
/*     */     //   2351	92	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   2492	8	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2519	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2475	64	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2554	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2673	13	33	criteria	Ljava/lang/String;
/*     */     //   2619	70	30	_adv	Lnet/minecraft/advancements/Advancement;
/*     */     //   2631	58	31	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*     */     //   2596	93	29	_player	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   1548	1141	28	playerVars	Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables;
/*     */     //   0	2690	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*     */     //   0	2690	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2690	2	x	D
/*     */     //   0	2690	4	y	D
/*     */     //   0	2690	6	z	D
/*     */     //   0	2690	8	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   10	2680	9	STR1	Ljava/lang/String;
/*     */     //   13	2677	10	entity_a	Lnet/minecraft/world/entity/Entity;
/*     */     //   16	2674	11	target	Lnet/minecraft/world/entity/Entity;
/*     */     //   19	2671	12	old_num	D
/*     */     //   22	2668	14	NUM2	D
/*     */     //   25	2665	16	NUM3	D
/*     */     //   28	2662	18	NUM1	D
/*     */     //   31	2659	20	logic_adaptation	Z
/*     */     //   34	2656	21	logic_adaptation_start	Z
/*     */     //   37	2653	22	target_reset	Z
/*     */     //   40	2650	23	mahorage	Z
/*     */     //   43	2647	24	slow_adaptation	Z
/*     */     //   46	2644	25	isValidGamemode	Z
/*     */     //   51	2639	26	equipment_item_orgin	Lnet/minecraft/world/item/ItemStack;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */