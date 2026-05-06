/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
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
/*    */ class null
/*    */   implements BiFunction<LevelAccessor, String, Entity>
/*    */ {
/*    */   public Entity apply(LevelAccessor levelAccessor, String uuid) {
/* 49 */     if (levelAccessor instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)levelAccessor;
/*    */       try {
/* 51 */         return serverLevel.m_8791_(UUID.fromString(uuid));
/* 52 */       } catch (Exception exception) {} }
/*    */ 
/*    */     
/* 55 */     return null;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeTargetProcedure$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */