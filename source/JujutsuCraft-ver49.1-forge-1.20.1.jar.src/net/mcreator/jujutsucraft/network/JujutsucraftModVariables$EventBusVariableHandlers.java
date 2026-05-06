/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.saveddata.SavedData;
/*     */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.network.PacketDistributor;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class EventBusVariableHandlers
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
/*  56 */     if (!event.getEntity().m_9236_().m_5776_()) {
/*  57 */       for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/*  58 */         ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
/*  65 */     if (!event.getEntity().m_9236_().m_5776_()) {
/*  66 */       for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/*  67 */         ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
/*  74 */     if (!event.getEntity().m_9236_().m_5776_()) {
/*  75 */       for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/*  76 */         ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void clonePlayer(PlayerEvent.Clone event) {
/*  83 */     event.getOriginal().revive();
/*  84 */     JujutsucraftModVariables.PlayerVariables original = (JujutsucraftModVariables.PlayerVariables)event.getOriginal().getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*  85 */     JujutsucraftModVariables.PlayerVariables clone = (JujutsucraftModVariables.PlayerVariables)event.getEntity().getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*  86 */     clone.flag_sukuna = original.flag_sukuna;
/*  87 */     clone.FlagSixEyes = original.FlagSixEyes;
/*  88 */     clone.noChangeTechnique = original.noChangeTechnique;
/*  89 */     clone.PlayerFlag_A = original.PlayerFlag_A;
/*  90 */     clone.friend_num_keep = original.friend_num_keep;
/*  91 */     clone.PlayerCursePower = original.PlayerCursePower;
/*  92 */     clone.PlayerCursePowerFormer = original.PlayerCursePowerFormer;
/*  93 */     clone.PlayerCursePowerMAX = original.PlayerCursePowerMAX;
/*  94 */     clone.PlayerCurseTechnique = original.PlayerCurseTechnique;
/*  95 */     clone.PlayerCurseTechnique2 = original.PlayerCurseTechnique2;
/*  96 */     clone.PlayerExperience = original.PlayerExperience;
/*  97 */     clone.PlayerFame = original.PlayerFame;
/*  98 */     clone.PlayerLevel = original.PlayerLevel;
/*  99 */     clone.PlayerProfession = original.PlayerProfession;
/* 100 */     clone.PlayerSelectCurseTechnique = original.PlayerSelectCurseTechnique;
/* 101 */     clone.PlayerSelectCurseTechniqueCost = original.PlayerSelectCurseTechniqueCost;
/* 102 */     clone.PlayerSelectCurseTechniqueCostOrgin = original.PlayerSelectCurseTechniqueCostOrgin;
/* 103 */     clone.PlayerTechniqueUsedNumber = original.PlayerTechniqueUsedNumber;
/* 104 */     clone.OverlayCost = original.OverlayCost;
/* 105 */     clone.OverlayCursePower = original.OverlayCursePower;
/* 106 */     clone.PlayerSelectCurseTechniqueName = original.PlayerSelectCurseTechniqueName;
/* 107 */     clone.BodyItem = original.BodyItem;
/* 108 */     if (!event.isWasDeath()) {
/* 109 */       clone.flag_shift = original.flag_shift;
/* 110 */       clone.PassiveTechnique = original.PassiveTechnique;
/* 111 */       clone.PhysicalAttack = original.PhysicalAttack;
/* 112 */       clone.PlayerFlag_B = original.PlayerFlag_B;
/* 113 */       clone.SecondTechnique = original.SecondTechnique;
/* 114 */       clone.cnt_curse1 = original.cnt_curse1;
/* 115 */       clone.PlayerCharge = original.PlayerCharge;
/* 116 */       clone.PlayerCursePowerChange = original.PlayerCursePowerChange;
/* 117 */       clone.OVERLAY1 = original.OVERLAY1;
/* 118 */       clone.OVERLAY2 = original.OVERLAY2;
/* 119 */       clone.use_mainSkill = original.use_mainSkill;
/*     */     } 
/* 121 */     if (!event.getEntity().m_9236_().m_5776_()) {
/* 122 */       for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/* 123 */         ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */       }
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
/* 130 */     if (!event.getEntity().m_9236_().m_5776_()) {
/* 131 */       SavedData mapdata = JujutsucraftModVariables.MapVariables.get((LevelAccessor)event.getEntity().m_9236_());
/* 132 */       SavedData worlddata = JujutsucraftModVariables.WorldVariables.get((LevelAccessor)event.getEntity().m_9236_());
/* 133 */       if (mapdata != null)
/* 134 */         JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new JujutsucraftModVariables.SavedDataSyncMessage(0, mapdata)); 
/* 135 */       if (worlddata != null)
/* 136 */         JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new JujutsucraftModVariables.SavedDataSyncMessage(1, worlddata)); 
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
/* 142 */     if (!event.getEntity().m_9236_().m_5776_()) {
/* 143 */       SavedData worlddata = JujutsucraftModVariables.WorldVariables.get((LevelAccessor)event.getEntity().m_9236_());
/* 144 */       if (worlddata != null)
/* 145 */         JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new JujutsucraftModVariables.SavedDataSyncMessage(1, worlddata)); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables$EventBusVariableHandlers.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */