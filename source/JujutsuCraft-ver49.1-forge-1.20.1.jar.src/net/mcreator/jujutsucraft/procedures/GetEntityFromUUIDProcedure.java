/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GetEntityFromUUIDProcedure
/*    */ {
/*    */   public static Entity execute(LevelAccessor world, String uuid) {
/* 11 */     if (uuid == null || uuid.isBlank()) {
/* 12 */       return null;
/*    */     }
/* 14 */     if (world instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)world;
/*    */       try {
/* 16 */         return serverLevel.m_8791_(UUID.fromString(uuid));
/* 17 */       } catch (IllegalArgumentException e) {
/* 18 */         return null;
/*    */       }  }
/*    */ 
/*    */     
/* 22 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetEntityFromUUIDProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */