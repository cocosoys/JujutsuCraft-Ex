/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ public class BlazingCourageEntitySwingsItemProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     boolean old_second = false;
/* 14 */     double old_technique = 0.0D;
/* 15 */     double old_select = 0.0D;
/* 16 */     if (entity instanceof net.minecraft.world.entity.player.Player && 
/* 17 */       entity.getPersistentData().m_128459_("skill") == 0.0D) {
/* 18 */       old_select = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechnique;
/*    */       
/* 20 */       double d = 0.0D;
/* 21 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.PlayerSelectCurseTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 26 */       StartCursedTechniqueProcedure.execute(world, x, y, z, entity);
/*    */       
/* 28 */       d = old_select;
/* 29 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.PlayerSelectCurseTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/*    */       
/* 35 */       boolean _setval = true;
/* 36 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 41 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BlazingCourageEntitySwingsItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */