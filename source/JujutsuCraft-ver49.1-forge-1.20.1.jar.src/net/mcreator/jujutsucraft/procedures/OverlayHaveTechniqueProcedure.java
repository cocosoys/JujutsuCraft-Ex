/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ 
/*    */ public class OverlayHaveTechniqueProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/* 13 */     if (entity == null)
/* 14 */       return false; 
/* 15 */     if (entity instanceof Player) {
/* 16 */       if ((new Object() {
/*    */           public boolean checkGamemode(Entity _ent) {
/* 18 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 19 */               return (_serverPlayer.f_8941_.m_9290_() == GameType.SPECTATOR); }
/* 20 */              if (_ent.m_9236_().m_5776_() && _ent instanceof Player) { Player _player = (Player)_ent;
/* 21 */               return (Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && 
/* 22 */                 Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.SPECTATOR); }
/*    */             
/* 24 */             return false;
/*    */           }
/* 26 */         }).checkGamemode(entity)) {
/* 27 */         return false;
/*    */       }
/* 29 */       Player player = (Player)entity;
/* 30 */       JujutsucraftModVariables.PlayerVariables playerVars = (JujutsucraftModVariables.PlayerVariables)player.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/* 31 */       if (playerVars.PlayerCurseTechnique != 0.0D) {
/* 32 */         return true;
/*    */       }
/* 34 */       return false;
/*    */     } 
/* 36 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OverlayHaveTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */