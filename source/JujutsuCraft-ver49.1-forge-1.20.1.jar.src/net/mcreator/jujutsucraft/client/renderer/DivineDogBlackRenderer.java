/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.ModelDivineDog;
/*    */ import net.mcreator.jujutsucraft.entity.DivineDogBlackEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ public class DivineDogBlackRenderer extends MobRenderer<DivineDogBlackEntity, ModelDivineDog<DivineDogBlackEntity>> {
/*    */   public DivineDogBlackRenderer(EntityRendererProvider.Context context) {
/* 15 */     super(context, (EntityModel)new ModelDivineDog(context.m_174023_(ModelDivineDog.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(DivineDogBlackEntity entity, PoseStack poseStack, float f) {
/* 20 */     poseStack.m_85841_(1.2F, 1.2F, 1.2F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(DivineDogBlackEntity entity) {
/* 25 */     return new ResourceLocation("jujutsucraft:textures/entities/divinedogblack.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\DivineDogBlackRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */