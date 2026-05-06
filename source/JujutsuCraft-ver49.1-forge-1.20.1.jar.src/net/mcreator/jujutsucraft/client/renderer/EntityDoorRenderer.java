/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modelentity_door;
/*    */ import net.mcreator.jujutsucraft.entity.EntityDoorEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class EntityDoorRenderer extends MobRenderer<EntityDoorEntity, Modelentity_door<EntityDoorEntity>> {
/*    */   public EntityDoorRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modelentity_door(context.m_174023_(Modelentity_door.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityDoorEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/entity_door.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityDoorRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */