/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.ModelMahitoCar;
/*    */ import net.mcreator.jujutsucraft.entity.HumanCarEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class HumanCarRenderer extends MobRenderer<HumanCarEntity, ModelMahitoCar<HumanCarEntity>> {
/*    */   public HumanCarRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new ModelMahitoCar(context.m_174023_(ModelMahitoCar.LAYER_LOCATION)), 1.2F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(HumanCarEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/mahitocar.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\HumanCarRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */