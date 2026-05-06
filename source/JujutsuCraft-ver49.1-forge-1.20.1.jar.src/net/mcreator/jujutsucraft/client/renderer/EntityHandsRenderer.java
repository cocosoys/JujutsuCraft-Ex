/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelself_embodiment_of_perfection;
/*    */ import net.mcreator.jujutsucraft.entity.EntityHandsEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class EntityHandsRenderer extends MobRenderer<EntityHandsEntity, Modelself_embodiment_of_perfection<EntityHandsEntity>> {
/*    */   public EntityHandsRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelself_embodiment_of_perfection(context.m_174023_(Modelself_embodiment_of_perfection.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityHandsEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/self_embodiment_of_perfection.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityHandsRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */