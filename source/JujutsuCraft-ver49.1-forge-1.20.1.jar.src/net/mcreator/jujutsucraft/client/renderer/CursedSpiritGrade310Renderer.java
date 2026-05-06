/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_10;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade310Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CursedSpiritGrade310Renderer extends MobRenderer<CursedSpiritGrade310Entity, Modelcursedspirit3_10<CursedSpiritGrade310Entity>> {
/*    */   public CursedSpiritGrade310Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelcursedspirit3_10(context.m_174023_(Modelcursedspirit3_10.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade310Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_10.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade310Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */