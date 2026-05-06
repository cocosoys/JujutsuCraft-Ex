/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_15;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade315Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CursedSpiritGrade315Renderer extends MobRenderer<CursedSpiritGrade315Entity, Modelcursedspirit3_15<CursedSpiritGrade315Entity>> {
/*    */   public CursedSpiritGrade315Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelcursedspirit3_15(context.m_174023_(Modelcursedspirit3_15.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade315Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_15.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade315Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */