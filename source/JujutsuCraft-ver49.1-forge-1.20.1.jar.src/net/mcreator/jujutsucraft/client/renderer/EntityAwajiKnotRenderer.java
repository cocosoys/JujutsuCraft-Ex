/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelawaji_knot;
/*    */ import net.mcreator.jujutsucraft.entity.EntityAwajiKnotEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EntityAwajiKnotRenderer extends MobRenderer<EntityAwajiKnotEntity, Modelawaji_knot<EntityAwajiKnotEntity>> {
/*    */   public EntityAwajiKnotRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelawaji_knot(context.m_174023_(Modelawaji_knot.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(EntityAwajiKnotEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(3.4F, 3.4F, 3.4F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityAwajiKnotEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/awaji_knot.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityAwajiKnotRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */