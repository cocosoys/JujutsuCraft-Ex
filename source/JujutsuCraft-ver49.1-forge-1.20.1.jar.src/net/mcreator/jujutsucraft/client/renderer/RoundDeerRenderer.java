/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.ModelRoundDeer;
/*    */ import net.mcreator.jujutsucraft.entity.RoundDeerEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class RoundDeerRenderer extends MobRenderer<RoundDeerEntity, ModelRoundDeer<RoundDeerEntity>> {
/*    */   public RoundDeerRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new ModelRoundDeer(context.m_174023_(ModelRoundDeer.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(RoundDeerEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/rounddeer.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\RoundDeerRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */