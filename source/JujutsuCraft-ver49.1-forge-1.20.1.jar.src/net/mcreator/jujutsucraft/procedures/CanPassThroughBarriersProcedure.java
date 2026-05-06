/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class CanPassThroughBarriersProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/* 13 */     if (entity == null)
/* 14 */       return false; 
/* 15 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 16 */       if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerMAX == 0.0D) {
/* 17 */         return true;
/*    */       }
/*    */     }
/* 20 */     else if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:no_curse_power")))) {
/* 21 */       return true;
/*    */     } 
/*    */     
/* 24 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CanPassThroughBarriersProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */