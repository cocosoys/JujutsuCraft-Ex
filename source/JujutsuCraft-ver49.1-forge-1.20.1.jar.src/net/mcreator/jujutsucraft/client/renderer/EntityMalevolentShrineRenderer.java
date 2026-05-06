/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelmalevolent_shrine;
/*    */ import net.mcreator.jujutsucraft.entity.EntityMalevolentShrineEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class EntityMalevolentShrineRenderer extends MobRenderer<EntityMalevolentShrineEntity, Modelmalevolent_shrine<EntityMalevolentShrineEntity>> {
/*    */   public EntityMalevolentShrineRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelmalevolent_shrine(context.m_174023_(Modelmalevolent_shrine.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityMalevolentShrineEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/malevolent_shrine.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityMalevolentShrineRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */