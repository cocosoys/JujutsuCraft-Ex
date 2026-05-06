/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.ModelWombProfusion;
/*    */ import net.mcreator.jujutsucraft.entity.EntityWombProfusionEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EntityWombProfusionRenderer extends MobRenderer<EntityWombProfusionEntity, ModelWombProfusion<EntityWombProfusionEntity>> {
/*    */   public EntityWombProfusionRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new ModelWombProfusion(context.m_174023_(ModelWombProfusion.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(EntityWombProfusionEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(2.25F, 2.25F, 2.25F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityWombProfusionEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/wombprofusion.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityWombProfusionRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */