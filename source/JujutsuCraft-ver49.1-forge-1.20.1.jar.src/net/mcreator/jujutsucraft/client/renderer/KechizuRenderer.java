/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelkechizu;
/*    */ import net.mcreator.jujutsucraft.entity.KechizuEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class KechizuRenderer extends MobRenderer<KechizuEntity, Modelkechizu<KechizuEntity>> {
/*    */   public KechizuRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelkechizu(context.m_174023_(Modelkechizu.LAYER_LOCATION)), 0.6F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(KechizuEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/kechizu.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\KechizuRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */