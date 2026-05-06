/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class Effect2Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/*  8 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 10 */     double x_pos = 0.0D;
/* 11 */     double y_pos = 0.0D;
/* 12 */     double z_pos = 0.0D;
/* 13 */     Entity entity_a = null;
/* 14 */     entity_a = entityiterator;
/* 15 */     x_pos = entity_a.m_20185_();
/* 16 */     y_pos = entity_a.m_20186_() + (entity_a.m_20206_() * 0.0F);
/* 17 */     z_pos = entity_a.m_20189_();
/* 18 */     Effect4Procedure.execute(world, entity, entityiterator);
/* 19 */     entity.getPersistentData().m_128347_("BlockRange", 4.0D);
/* 20 */     entity.getPersistentData().m_128347_("BlockDamage", 6.0D);
/* 21 */     BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */