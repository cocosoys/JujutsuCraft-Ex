/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcrow;
/*    */ import net.mcreator.jujutsucraft.entity.CrowEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CrowRenderer extends MobRenderer<CrowEntity, Modelcrow<CrowEntity>> {
/*    */   public CrowRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelcrow(context.m_174023_(Modelcrow.LAYER_LOCATION)), 0.3F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CrowEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/crow.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CrowRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */