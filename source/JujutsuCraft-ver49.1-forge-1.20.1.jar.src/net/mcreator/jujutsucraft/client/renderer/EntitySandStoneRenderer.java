/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelrock_fragment;
/*    */ import net.mcreator.jujutsucraft.entity.EntitySandStoneEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class EntitySandStoneRenderer extends MobRenderer<EntitySandStoneEntity, Modelrock_fragment<EntitySandStoneEntity>> {
/*    */   public EntitySandStoneRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelrock_fragment(context.m_174023_(Modelrock_fragment.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(EntitySandStoneEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(1.5F, 1.5F, 1.5F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntitySandStoneEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/tex_sandstone.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntitySandStoneRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */