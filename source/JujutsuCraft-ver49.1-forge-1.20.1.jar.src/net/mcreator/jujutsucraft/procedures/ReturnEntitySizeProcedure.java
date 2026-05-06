/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class ReturnEntitySizeProcedure {
/*    */   public static double execute(Entity entity) {
/* 10 */     if (entity == null)
/* 11 */       return 0.0D; 
/* 12 */     double size = 0.0D;
/* 13 */     size = (entity.m_20206_() + entity.m_20205_()) * 0.42D;
/* 14 */     size = entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) ? Math.sqrt(size) : Math.cbrt(size);
/* 15 */     return size;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnEntitySizeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */