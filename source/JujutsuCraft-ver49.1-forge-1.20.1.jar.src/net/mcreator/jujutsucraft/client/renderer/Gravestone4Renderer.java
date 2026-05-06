/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelgravestone4;
/*    */ import net.mcreator.jujutsucraft.entity.Gravestone4Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class Gravestone4Renderer extends MobRenderer<Gravestone4Entity, Modelgravestone4<Gravestone4Entity>> {
/*    */   public Gravestone4Renderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelgravestone4(context.m_174023_(Modelgravestone4.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(Gravestone4Entity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(3.0F, 3.0F, 3.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(Gravestone4Entity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/gravestone.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\Gravestone4Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */