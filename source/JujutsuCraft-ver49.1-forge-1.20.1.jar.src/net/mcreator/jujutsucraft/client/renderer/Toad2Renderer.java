/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modeltoad2;
/*    */ import net.mcreator.jujutsucraft.entity.Toad2Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class Toad2Renderer extends MobRenderer<Toad2Entity, Modeltoad2<Toad2Entity>> {
/*    */   public Toad2Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modeltoad2(context.m_174023_(Modeltoad2.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(Toad2Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/toad2.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\Toad2Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */