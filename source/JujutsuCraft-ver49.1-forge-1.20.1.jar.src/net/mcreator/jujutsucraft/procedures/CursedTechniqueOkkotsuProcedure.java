/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueOkkotsuProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     double skill = 0.0D;
/* 11 */     skill = entity.getPersistentData().m_128459_("skill");
/* 12 */     if (skill == 503.0D) {
/* 13 */       AttackSpeedProcedure.execute(world, x, y, z, entity);
/* 14 */     } else if (skill == 505.0D) {
/* 15 */       TechniqueImitation1Procedure.execute(world, x, y, z, entity);
/* 16 */     } else if (skill == 506.0D) {
/* 17 */       SkillDhruv3Procedure.execute(world, entity);
/* 18 */     } else if (skill == 507.0D) {
/* 19 */       ThinIceBreakerProcedure.execute(world, x, y, z, entity);
/* 20 */     } else if (skill == 510.0D) {
/* 21 */       TechniqueRika1Procedure.execute(world, entity);
/* 22 */     } else if (skill == 515.0D) {
/* 23 */       TechniquePureLoveProcedure.execute(world, entity);
/* 24 */     } else if (skill == 520.0D) {
/* 25 */       AuthenticMutualLoveProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 27 */       TechniqueRika2Procedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueOkkotsuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */