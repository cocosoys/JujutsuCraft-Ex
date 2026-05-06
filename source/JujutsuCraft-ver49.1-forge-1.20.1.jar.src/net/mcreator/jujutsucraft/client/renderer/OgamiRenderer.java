/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelogami;
/*    */ import net.mcreator.jujutsucraft.entity.OgamiEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class OgamiRenderer extends MobRenderer<OgamiEntity, Modelogami<OgamiEntity>> {
/*    */   public OgamiRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelogami(context.m_174023_(Modelogami.LAYER_LOCATION)), 0.5F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(OgamiEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/ogami.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\OgamiRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */