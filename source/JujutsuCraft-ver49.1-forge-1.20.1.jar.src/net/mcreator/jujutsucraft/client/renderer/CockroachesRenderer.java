/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelrock_fragment;
/*    */ import net.mcreator.jujutsucraft.entity.CockroachesEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CockroachesRenderer extends MobRenderer<CockroachesEntity, Modelrock_fragment<CockroachesEntity>> {
/*    */   public CockroachesRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelrock_fragment(context.m_174023_(Modelrock_fragment.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CockroachesEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/clear.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CockroachesRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */