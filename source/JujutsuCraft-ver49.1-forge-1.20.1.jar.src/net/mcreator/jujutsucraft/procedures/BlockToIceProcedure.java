/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.GameRules;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BlockToIceProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 22 */     if (entity == null)
/*    */       return; 
/* 24 */     BlockState block_a = Blocks.f_50016_.m_49966_();
/* 25 */     String destroy_type = "";
/* 26 */     double x_pos = 0.0D;
/* 27 */     double y_pos = 0.0D;
/* 28 */     double z_pos = 0.0D;
/* 29 */     double RANGE = 0.0D;
/* 30 */     double hardness = 0.0D;
/* 31 */     double x_dis = 0.0D;
/* 32 */     double y_dis = 0.0D;
/* 33 */     double cnt_x = 0.0D;
/* 34 */     double distance = 0.0D;
/* 35 */     boolean logic_a = false;
/* 36 */     boolean rock = false;
/* 37 */     boolean wood = false;
/* 38 */     boolean glass = false;
/* 39 */     boolean type_flame = false;
/* 40 */     if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_)) {
/* 41 */       if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46136_)) {
/* 42 */         logic_a = true;
/* 43 */         ((GameRules.BooleanValue)world.m_6106_().m_5470_().m_46170_(GameRules.f_46136_)).m_46246_(false, world.m_7654_());
/*    */       } 
/* 45 */       destroy_type = "replace";
/* 46 */       if (entity.getPersistentData().m_128459_("BlockRange") >= 1.0D) {
/* 47 */         RANGE = Math.round(entity.getPersistentData().m_128459_("BlockRange") * 2.0D);
/*    */       } else {
/* 49 */         entity.getPersistentData().m_128347_("BlockRange", 0.0D);
/* 50 */         RANGE = 1.0D;
/*    */       } 
/* 52 */       x_pos = Math.round(x - entity.getPersistentData().m_128459_("BlockRange"));
/* 53 */       for (int index0 = 0; index0 < (int)RANGE; index0++) {
/* 54 */         x_dis = Math.pow(x_pos - x, 2.0D);
/* 55 */         y_pos = Math.round(y - entity.getPersistentData().m_128459_("BlockRange"));
/* 56 */         for (int index1 = 0; index1 < (int)RANGE; index1++) {
/* 57 */           y_dis = Math.pow(y_pos - y, 2.0D);
/* 58 */           z_pos = Math.round(z - Math.round(entity.getPersistentData().m_128459_("BlockRange")));
/* 59 */           for (int index2 = 0;; index2++);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 86 */           y_pos++; continue;
/*    */         } 
/* 88 */         x_pos++;
/*    */       } 
/* 90 */       if (logic_a) {
/* 91 */         ((GameRules.BooleanValue)world.m_6106_().m_5470_().m_46170_(GameRules.f_46136_)).m_46246_(true, world.m_7654_());
/*    */       }
/*    */     } 
/* 94 */     entity.getPersistentData().m_128347_("BlockRange", 0.0D);
/* 95 */     entity.getPersistentData().m_128347_("BlockDamage", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BlockToIceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */