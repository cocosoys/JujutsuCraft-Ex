/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelreceipt;
/*    */ import net.mcreator.jujutsucraft.entity.EntityReceiptEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class EntityReceiptRenderer extends MobRenderer<EntityReceiptEntity, Modelreceipt<EntityReceiptEntity>> {
/*    */   public EntityReceiptRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelreceipt(context.m_174023_(Modelreceipt.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityReceiptEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/receipt.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityReceiptRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */