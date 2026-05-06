/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcockroach_warm;
/*    */ import net.mcreator.jujutsucraft.entity.CockroachLarvaEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class CockroachLarvaRenderer extends MobRenderer<CockroachLarvaEntity, Modelcockroach_warm<CockroachLarvaEntity>> {
/*    */   public CockroachLarvaRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelcockroach_warm(context.m_174023_(Modelcockroach_warm.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(CockroachLarvaEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(0.7F, 0.7F, 0.7F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CockroachLarvaEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/cockroach_eggs.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CockroachLarvaRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */