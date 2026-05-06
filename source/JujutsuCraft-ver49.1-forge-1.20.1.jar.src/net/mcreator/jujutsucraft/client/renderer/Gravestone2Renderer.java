/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelgravestone2;
/*    */ import net.mcreator.jujutsucraft.entity.Gravestone2Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class Gravestone2Renderer extends MobRenderer<Gravestone2Entity, Modelgravestone2<Gravestone2Entity>> {
/*    */   public Gravestone2Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelgravestone2(context.m_174023_(Modelgravestone2.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(Gravestone2Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/gravestone.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\Gravestone2Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */