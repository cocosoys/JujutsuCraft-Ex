/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityTsuchigumoEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class EntityTsuchigumoModel
/*    */   extends GeoModel<EntityTsuchigumoEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(EntityTsuchigumoEntity entity) {
/* 12 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 1)
/* 13 */       return new ResourceLocation("jujutsucraft", "animations/cursedspirit_tsuchigumo_mini_2.animation.json"); 
/* 14 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 2)
/* 15 */       return new ResourceLocation("jujutsucraft", "animations/cursedspirit_tsuchigumo_mini_3.animation.json"); 
/* 16 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 3) {
/* 17 */       return new ResourceLocation("jujutsucraft", "animations/cursedspirit_tsuchigumo_mini_4.animation.json");
/*    */     }
/* 19 */     return new ResourceLocation("jujutsucraft", "animations/cursedspirit_tsuchigumo_mini_1.animation.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(EntityTsuchigumoEntity entity) {
/* 25 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 1)
/* 26 */       return new ResourceLocation("jujutsucraft", "geo/cursedspirit_tsuchigumo_mini_2.geo.json"); 
/* 27 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 2)
/* 28 */       return new ResourceLocation("jujutsucraft", "geo/cursedspirit_tsuchigumo_mini_3.geo.json"); 
/* 29 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 3) {
/* 30 */       return new ResourceLocation("jujutsucraft", "geo/cursedspirit_tsuchigumo_mini_4.geo.json");
/*    */     }
/* 32 */     return new ResourceLocation("jujutsucraft", "geo/cursedspirit_tsuchigumo_mini_1.geo.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(EntityTsuchigumoEntity entity) {
/* 38 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 1)
/* 39 */       return new ResourceLocation("jujutsucraft", "textures/entities/cursedspirit_tsuchigumo_mini_2.png"); 
/* 40 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 2)
/* 41 */       return new ResourceLocation("jujutsucraft", "textures/entities/cursedspirit_tsuchigumo_mini_3.png"); 
/* 42 */     if (((Integer)entity.m_20088_().m_135370_(EntityTsuchigumoEntity.DATA_model)).intValue() == 3) {
/* 43 */       return new ResourceLocation("jujutsucraft", "textures/entities/cursedspirit_tsuchigumo_mini_4.png");
/*    */     }
/* 45 */     return new ResourceLocation("jujutsucraft", "textures/entities/cursedspirit_tsuchigumo_mini_1.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\EntityTsuchigumoModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */