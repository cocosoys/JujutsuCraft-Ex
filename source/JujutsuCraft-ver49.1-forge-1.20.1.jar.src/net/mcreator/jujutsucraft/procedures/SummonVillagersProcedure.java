/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SummonVillagersProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 14 */     for (int index0 = 0; index0 < 10; index0++) {
/* 15 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 16 */         Entity entityToSpawn = EntityType.f_20492_.m_262496_(_level, BlockPos.m_274561_(x, y, z), MobSpawnType.MOB_SUMMONED);
/* 17 */         if (entityToSpawn != null) {
/* 18 */           entityToSpawn.m_146922_((float)Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 360.0D));
/* 19 */           entityToSpawn.m_5618_((float)Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 360.0D));
/* 20 */           entityToSpawn.m_5616_((float)Mth.m_216263_(RandomSource.m_216327_(), 0.0D, 360.0D));
/* 21 */           entityToSpawn.m_20334_(Mth.m_216263_(RandomSource.m_216327_(), -1.0D, 1.0D), Mth.m_216263_(RandomSource.m_216327_(), -0.25D, 0.25D), Mth.m_216263_(RandomSource.m_216327_(), -1.0D, 1.0D));
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonVillagersProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */