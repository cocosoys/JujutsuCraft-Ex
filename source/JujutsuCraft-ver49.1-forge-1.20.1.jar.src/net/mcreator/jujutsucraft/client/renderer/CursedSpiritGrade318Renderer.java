/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_18;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade318Entity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class CursedSpiritGrade318Renderer extends MobRenderer<CursedSpiritGrade318Entity, Modelcursedspirit3_18<CursedSpiritGrade318Entity>> {
/*    */   public CursedSpiritGrade318Renderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new Modelcursedspirit3_18(context.m_174023_(Modelcursedspirit3_18.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(CursedSpiritGrade318Entity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(0.4F, 0.4F, 0.4F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade318Entity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_18.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade318Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */