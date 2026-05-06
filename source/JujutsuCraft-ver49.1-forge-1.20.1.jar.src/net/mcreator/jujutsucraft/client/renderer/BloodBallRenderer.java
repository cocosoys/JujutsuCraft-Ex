/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelball;
/*    */ import net.mcreator.jujutsucraft.entity.BloodBallEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class BloodBallRenderer extends MobRenderer<BloodBallEntity, Modelball<BloodBallEntity>> {
/*    */   public BloodBallRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelball(context.m_174023_(Modelball.LAYER_LOCATION)), 0.2F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(BloodBallEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/tex_darkred.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\BloodBallRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */