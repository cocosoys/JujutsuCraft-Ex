/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.TamableAnimal;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CrowRightClickedOnEntityProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
/* 14 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 16 */     if (((JujutsucraftModVariables.PlayerVariables)sourceentity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 11.0D || ((JujutsucraftModVariables.PlayerVariables)sourceentity
/* 17 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 11.0D) {
/* 18 */       if (sourceentity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/* 19 */         sourceentity.getPersistentData().m_128347_("friend_num", Math.random());
/*    */       }
/* 21 */       entity.getPersistentData().m_128347_("friend_num", sourceentity.getPersistentData().m_128459_("friend_num"));
/* 22 */       if (entity instanceof TamableAnimal) { TamableAnimal _toTame = (TamableAnimal)entity; if (sourceentity instanceof Player) { Player _owner = (Player)sourceentity;
/* 23 */           _toTame.m_21828_(_owner); }  }
/* 24 */        if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 25 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123750_, x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.1D); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CrowRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */