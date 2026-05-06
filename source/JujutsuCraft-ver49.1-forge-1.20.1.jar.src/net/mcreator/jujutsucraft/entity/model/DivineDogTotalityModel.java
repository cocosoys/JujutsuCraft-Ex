/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.DivineDogTotalityEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class DivineDogTotalityModel
/*    */   extends GeoModel<DivineDogTotalityEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(DivineDogTotalityEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/divinedogtotality.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(DivineDogTotalityEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/divinedogtotality.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(DivineDogTotalityEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\DivineDogTotalityModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */