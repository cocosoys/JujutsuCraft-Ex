/*    */ package net.mcreator.jujutsucraft.entity.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.SlotEntity;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class SlotModel
/*    */   extends GeoModel<SlotEntity>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(SlotEntity entity) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/slot_machine.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(SlotEntity entity) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/slot_machine.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(SlotEntity entity) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/entities/" + entity.getTexture() + ".png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\model\SlotModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */