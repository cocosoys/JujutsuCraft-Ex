/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelball;
/*    */ import net.mcreator.jujutsucraft.entity.EntityWater2Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EntityWater2Renderer extends MobRenderer<EntityWater2Entity, Modelball<EntityWater2Entity>> {
/*    */   public EntityWater2Renderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelball(context.m_174023_(Modelball.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(EntityWater2Entity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(5.0F, 5.0F, 5.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityWater2Entity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/tex_water.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityWater2Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */