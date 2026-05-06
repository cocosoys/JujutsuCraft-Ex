/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.world.Difficulty;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameRules;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class CursedBlockUpdateTickProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 14 */     double NUM1 = 0.0D;
/* 15 */     boolean logic_start = false;
/* 16 */     NUM1 = Math.round((new Object() {
/*    */           public double getValue(LevelAccessor world, BlockPos pos, String tag) {
/* 18 */             BlockEntity blockEntity = world.m_7702_(pos);
/* 19 */             if (blockEntity != null)
/* 20 */               return blockEntity.getPersistentData().m_128459_(tag); 
/* 21 */             return -1.0D;
/*    */           }
/* 23 */         }).getValue(world, BlockPos.m_274561_(x, y, z), "run_type"));
/* 24 */     if (NUM1 != 0.0D) {
/* 25 */       if (!world.m_6443_(Player.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty() && 
/* 26 */         world.m_46791_() != Difficulty.PEACEFUL && 
/* 27 */         world.m_6106_().m_5470_().m_46207_(GameRules.f_46134_)) {
/* 28 */         if (NUM1 <= 5.0D) {
/* 29 */           if (NUM1 == 1.0D) {
/* 30 */             BuildReformatoryProcedure.execute(world, x, y, z);
/* 31 */           } else if (NUM1 == 2.0D) {
/* 32 */             BuildTempleWoodenProcedure.execute(world, x, y, z);
/* 33 */           } else if (NUM1 == 3.0D) {
/* 34 */             BuildGraveyardProcedure.execute(world, x, y, z);
/* 35 */           } else if (NUM1 == 4.0D) {
/* 36 */             BuildGraveyard2Procedure.execute(world, x, y, z);
/* 37 */           } else if (NUM1 == 5.0D) {
/* 38 */             BuildHospital1Procedure.execute(world, x, y, z);
/*    */           } 
/* 40 */         } else if (NUM1 <= 10.0D) {
/* 41 */           if (NUM1 == 6.0D) {
/* 42 */             BuildEatingHouse1Procedure.execute(world, x, y, z);
/* 43 */           } else if (NUM1 == 7.0D) {
/* 44 */             BuildSchoolProcedure.execute(world, x, y, z);
/* 45 */           } else if (NUM1 == 8.0D) {
/* 46 */             BuildShoppingStreetProcedure.execute(world, x, y, z);
/* 47 */           } else if (NUM1 == 9.0D) {
/* 48 */             BuildGate1Procedure.execute(world, x, y, z);
/* 49 */           } else if (NUM1 == 10.0D) {
/* 50 */             BuildApartmenthouse1Procedure.execute(world, x, y, z);
/*    */           } 
/* 52 */         } else if (NUM1 <= 15.0D) {
/* 53 */           if (NUM1 == 11.0D) {
/* 54 */             BuildHouseZeninProcedure.execute(world, x, y, z);
/* 55 */           } else if (NUM1 == 12.0D) {
/* 56 */             BuildTowerTempleProcedure.execute(world, x, y, z);
/*    */           } 
/*    */         } 
/*    */       }
/*    */ 
/*    */       
/* 62 */       if (NUM1 >= 29.0D)
/* 63 */         BuildVillageProcedure.execute(world, x, y, z); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedBlockUpdateTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */