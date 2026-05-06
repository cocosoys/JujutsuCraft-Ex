/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.ModelPiercing_Ox;
/*    */ import net.mcreator.jujutsucraft.entity.PiercingOxEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class PiercingOxRenderer extends MobRenderer<PiercingOxEntity, ModelPiercing_Ox<PiercingOxEntity>> {
/*    */   public PiercingOxRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new ModelPiercing_Ox(context.m_174023_(ModelPiercing_Ox.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(PiercingOxEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/piercingox.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\PiercingOxRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */