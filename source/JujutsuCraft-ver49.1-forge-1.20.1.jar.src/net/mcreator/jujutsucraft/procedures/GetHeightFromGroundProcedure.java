/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GetHeightFromGroundProcedure {
/*    */   public static double execute(LevelAccessor world, Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return 0.0D; 
/* 11 */     double dis = 0.0D;
/* 12 */     double x_pos = 0.0D;
/* 13 */     double y_pos = 0.0D;
/* 14 */     double z_pos = 0.0D;
/* 15 */     x_pos = entity.m_20185_();
/* 16 */     y_pos = entity.m_20186_();
/* 17 */     z_pos = entity.m_20189_();
/* 18 */     dis = 0.0D;
/* 19 */     for (int index0 = 0; index0 < 255 && 
/* 20 */       world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - dis, z_pos)); index0++)
/*    */     {
/*    */       
/* 23 */       dis++;
/*    */     }
/* 25 */     return dis;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetHeightFromGroundProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */