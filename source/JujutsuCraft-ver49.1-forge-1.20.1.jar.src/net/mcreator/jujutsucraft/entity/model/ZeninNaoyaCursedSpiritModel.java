/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.ZeninNaoyaCursedSpiritEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ 
/*    */ public class ZeninNaoyaCursedSpiritModel
/*    */   extends GeoModel<ZeninNaoyaCursedSpiritEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(ZeninNaoyaCursedSpiritEntity entity) {
/* 13 */     if (((Integer)entity.m_20088_().m_135370_(ZeninNaoyaCursedSpiritEntity.DATA_form)).intValue() == 3)
/* 14 */       return new ResourceLocation("jujutsucraft", "animations/human.animation.json"); 
/* 15 */     if (((Integer)entity.m_20088_().m_135370_(ZeninNaoyaCursedSpiritEntity.DATA_form)).intValue() == 2) {
/* 16 */       return new ResourceLocation("jujutsucraft", "animations/naoya_cursed_spirit2.animation.json");
/*    */     }
/* 18 */     return new ResourceLocation("jujutsucraft", "animations/naoya_cursed_spirit1.animation.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(ZeninNaoyaCursedSpiritEntity entity) {
/* 24 */     if (((Integer)entity.m_20088_().m_135370_(ZeninNaoyaCursedSpiritEntity.DATA_form)).intValue() == 3)
/* 25 */       return new ResourceLocation("jujutsucraft", "geo/human.geo.json"); 
/* 26 */     if (((Integer)entity.m_20088_().m_135370_(ZeninNaoyaCursedSpiritEntity.DATA_form)).intValue() == 2) {
/* 27 */       return new ResourceLocation("jujutsucraft", "geo/naoya_cursed_spirit2.geo.json");
/*    */     }
/* 29 */     return new ResourceLocation("jujutsucraft", "geo/naoya_cursed_spirit1.geo.json");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(ZeninNaoyaCursedSpiritEntity entity) {
/* 35 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\ZeninNaoyaCursedSpiritModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */