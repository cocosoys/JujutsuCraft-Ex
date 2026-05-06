/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelskull1;
/*    */ import net.mcreator.jujutsucraft.entity.EntitySkullEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class EntitySkullRenderer extends MobRenderer<EntitySkullEntity, Modelskull1<EntitySkullEntity>> {
/*    */   public EntitySkullRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelskull1(context.m_174023_(Modelskull1.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntitySkullEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/skull1.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntitySkullRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */