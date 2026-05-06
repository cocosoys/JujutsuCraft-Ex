/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_14;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade314Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CursedSpiritGrade314Renderer extends MobRenderer<CursedSpiritGrade314Entity, Modelcursedspirit3_14<CursedSpiritGrade314Entity>> {
/*    */   public CursedSpiritGrade314Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelcursedspirit3_14(context.m_174023_(Modelcursedspirit3_14.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade314Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_14.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade314Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */