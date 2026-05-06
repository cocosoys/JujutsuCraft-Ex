/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelwooden_spear2;
/*    */ import net.mcreator.jujutsucraft.entity.WoodenSpear2Entity;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.WoodenSpear1DisplayConditionProcedure;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.LivingEntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class WoodenSpear2Renderer extends MobRenderer<WoodenSpear2Entity, Modelwooden_spear2<WoodenSpear2Entity>> {
/*    */   public WoodenSpear2Renderer(EntityRendererProvider.Context context) {
/* 23 */     super(context, (EntityModel)new Modelwooden_spear2(context.m_174023_(Modelwooden_spear2.LAYER_LOCATION)), 0.0F);
/* 24 */     m_115326_(new RenderLayer<WoodenSpear2Entity, Modelwooden_spear2<WoodenSpear2Entity>>((RenderLayerParent)this) {
/* 25 */           final ResourceLocation LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/hand.png");
/*    */ 
/*    */           
/*    */           public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, WoodenSpear2Entity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 29 */             Level world = entity.m_9236_();
/* 30 */             double x = entity.m_20185_();
/* 31 */             double y = entity.m_20186_();
/* 32 */             double z = entity.m_20189_();
/* 33 */             if (WoodenSpear1DisplayConditionProcedure.execute((Entity)entity)) {
/* 34 */               VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110458_(this.LAYER_TEXTURE));
/* 35 */               ((Modelwooden_spear2)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */             } 
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(WoodenSpear2Entity entity, PoseStack poseStack, float f) {
/* 43 */     Level world = entity.m_9236_();
/* 44 */     double x = entity.m_20185_();
/* 45 */     double y = entity.m_20186_();
/* 46 */     double z = entity.m_20189_();
/* 47 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 48 */     poseStack.m_85841_(scale, scale, scale);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(WoodenSpear2Entity entity) {
/* 53 */     return new ResourceLocation("jujutsucraft:textures/entities/tex_wood.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\WoodenSpear2Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */