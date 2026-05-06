/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.entity.Killer1Entity;
/*    */ import net.minecraft.client.model.HumanoidModel;
/*    */ import net.minecraft.client.model.geom.ModelLayers;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class Killer1Renderer extends HumanoidMobRenderer<Killer1Entity, HumanoidModel<Killer1Entity>> {
/*    */   public Killer1Renderer(EntityRendererProvider.Context context) {
/* 17 */     super(context, new HumanoidModel(context.m_174023_(ModelLayers.f_171162_)), 0.0F);
/* 18 */     m_115326_((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.m_174023_(ModelLayers.f_171164_)), new HumanoidModel(context.m_174023_(ModelLayers.f_171165_)), context.m_266367_()));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(Killer1Entity entity, PoseStack poseStack, float f) {
/* 23 */     poseStack.m_85841_(1.5F, 1.5F, 1.5F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(Killer1Entity entity) {
/* 28 */     return new ResourceLocation("jujutsucraft:textures/entities/killer1.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\Killer1Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */