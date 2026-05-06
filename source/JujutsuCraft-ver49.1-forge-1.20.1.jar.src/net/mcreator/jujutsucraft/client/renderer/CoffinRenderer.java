/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcoffin;
/*    */ import net.mcreator.jujutsucraft.entity.CoffinEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class CoffinRenderer extends MobRenderer<CoffinEntity, Modelcoffin<CoffinEntity>> {
/*    */   public CoffinRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelcoffin(context.m_174023_(Modelcoffin.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(CoffinEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(1.1F, 1.1F, 1.1F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CoffinEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/coffin.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CoffinRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */