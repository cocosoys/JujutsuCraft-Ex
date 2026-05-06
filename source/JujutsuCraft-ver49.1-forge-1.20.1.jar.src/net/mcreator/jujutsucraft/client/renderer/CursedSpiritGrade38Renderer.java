/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_8;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade38Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class CursedSpiritGrade38Renderer extends MobRenderer<CursedSpiritGrade38Entity, Modelcursedspirit3_8<CursedSpiritGrade38Entity>> {
/*    */   public CursedSpiritGrade38Renderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelcursedspirit3_8(context.m_174023_(Modelcursedspirit3_8.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade38Entity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_8.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade38Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */