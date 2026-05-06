/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modeldhruv_lakdawalla;
/*    */ import net.mcreator.jujutsucraft.entity.DhruvLakdawallaEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class DhruvLakdawallaRenderer extends MobRenderer<DhruvLakdawallaEntity, Modeldhruv_lakdawalla<DhruvLakdawallaEntity>> {
/*    */   public DhruvLakdawallaRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modeldhruv_lakdawalla(context.m_174023_(Modeldhruv_lakdawalla.LAYER_LOCATION)), 0.5F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(DhruvLakdawallaEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/dhruv_lakdawalla.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\DhruvLakdawallaRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */