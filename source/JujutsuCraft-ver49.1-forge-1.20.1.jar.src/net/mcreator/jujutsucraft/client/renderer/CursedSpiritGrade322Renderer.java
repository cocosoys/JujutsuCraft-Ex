/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_22;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade322Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CursedSpiritGrade322Renderer extends MobRenderer<CursedSpiritGrade322Entity, Modelcursedspirit3_22<CursedSpiritGrade322Entity>> {
/*    */   public CursedSpiritGrade322Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelcursedspirit3_22(context.m_174023_(Modelcursedspirit3_22.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade322Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/curesdspirit3_22.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade322Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */