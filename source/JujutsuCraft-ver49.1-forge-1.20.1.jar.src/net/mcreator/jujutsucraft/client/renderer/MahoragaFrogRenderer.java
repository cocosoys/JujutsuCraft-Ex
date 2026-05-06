/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.ModelMahoraga_frog6;
/*    */ import net.mcreator.jujutsucraft.entity.MahoragaFrogEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class MahoragaFrogRenderer extends MobRenderer<MahoragaFrogEntity, ModelMahoraga_frog6<MahoragaFrogEntity>> {
/*    */   public MahoragaFrogRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new ModelMahoraga_frog6(context.m_174023_(ModelMahoraga_frog6.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(MahoragaFrogEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(0.6F, 0.6F, 0.6F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(MahoragaFrogEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/mahoraga_frog6.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\MahoragaFrogRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */