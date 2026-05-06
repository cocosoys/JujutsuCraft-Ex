/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import com.mojang.math.Axis;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelkitchen_knife;
/*    */ import net.mcreator.jujutsucraft.entity.BulletKitchenKnifeEntity;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class BulletKitchenKnifeRenderer
/*    */   extends EntityRenderer<BulletKitchenKnifeEntity> {
/* 19 */   private static final ResourceLocation texture = new ResourceLocation("jujutsucraft:textures/entities/kitchen_knife.png");
/*    */   private final Modelkitchen_knife model;
/*    */   
/*    */   public BulletKitchenKnifeRenderer(EntityRendererProvider.Context context) {
/* 23 */     super(context);
/* 24 */     this.model = new Modelkitchen_knife(context.m_174023_(Modelkitchen_knife.LAYER_LOCATION));
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(BulletKitchenKnifeEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
/* 29 */     VertexConsumer vb = bufferIn.m_6299_(RenderType.m_110452_(getTextureLocation(entityIn)));
/* 30 */     poseStack.m_85836_();
/* 31 */     poseStack.m_252781_(Axis.f_252436_.m_252977_(Mth.m_14179_(partialTicks, entityIn.f_19859_, entityIn.m_146908_()) - 90.0F));
/* 32 */     poseStack.m_252781_(Axis.f_252403_.m_252977_(90.0F + Mth.m_14179_(partialTicks, entityIn.f_19860_, entityIn.m_146909_())));
/* 33 */     this.model.m_7695_(poseStack, vb, packedLightIn, OverlayTexture.f_118083_, 1.0F, 1.0F, 1.0F, 1.0F);
/* 34 */     poseStack.m_85849_();
/* 35 */     super.m_7392_((Entity)entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(BulletKitchenKnifeEntity entity) {
/* 40 */     return texture;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\BulletKitchenKnifeRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */