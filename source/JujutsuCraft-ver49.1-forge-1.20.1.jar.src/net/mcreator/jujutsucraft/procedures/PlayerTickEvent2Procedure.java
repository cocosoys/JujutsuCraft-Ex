/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.TickEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class PlayerTickEvent2Procedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
/* 24 */     if (event.phase == TickEvent.Phase.END) {
/* 25 */       execute((Event)event, (LevelAccessor)event.player.m_9236_(), event.player.m_20185_(), event.player.m_20186_(), event.player.m_20189_(), (Entity)event.player);
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 30 */     execute(null, world, x, y, z, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
/* 34 */     if (entity == null)
/*    */       return; 
/* 36 */     boolean changeTechnique = false;
/* 37 */     String old_name = "";
/* 38 */     if (entity.m_6084_() && 
/* 39 */       entity instanceof ServerPlayer) { ServerPlayer serverPlayer = (ServerPlayer)entity; if (serverPlayer.f_19797_ % 2 == 0) {
/* 40 */         JujutsucraftModVariables.PlayerVariables playerVars = (JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/* 41 */         if (entity.m_6144_()) {
/* 42 */           StartGuardProcedure.execute(world, entity);
/* 43 */           serverPlayer.m_21195_(MobEffects.f_19596_);
/* 44 */           if (!playerVars.flag_shift) {
/* 45 */             playerVars.flag_shift = true;
/* 46 */             changeTechnique = true;
/*    */           }
/*    */         
/* 49 */         } else if (playerVars.flag_shift) {
/* 50 */           playerVars.flag_shift = false;
/* 51 */           changeTechnique = true;
/*    */         } 
/*    */         
/* 54 */         if (changeTechnique && (
/* 55 */           playerVars.PlayerCurseTechnique == 6.0D || playerVars.PlayerCurseTechnique2 == 6.0D)) {
/* 56 */           old_name = playerVars.PlayerSelectCurseTechniqueName;
/* 57 */           playerVars.noChangeTechnique = true;
/* 58 */           playerVars.syncPlayerVariables(entity);
/* 59 */           KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 60 */           if (!old_name.equals(playerVars.PlayerSelectCurseTechniqueName)) {
/*    */             
/* 62 */             Entity _ent = entity;
/* 63 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 64 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 65 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound ui.button.click master @s"); 
/*    */           } 
/*    */         } 
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayerTickEvent2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */