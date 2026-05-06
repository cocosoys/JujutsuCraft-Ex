/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelgravestone1;
/*    */ import net.mcreator.jujutsucraft.entity.Gravestone1Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class Gravestone1Renderer extends MobRenderer<Gravestone1Entity, Modelgravestone1<Gravestone1Entity>> {
/*    */   public Gravestone1Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelgravestone1(context.m_174023_(Modelgravestone1.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(Gravestone1Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/gravestone.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\Gravestone1Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */