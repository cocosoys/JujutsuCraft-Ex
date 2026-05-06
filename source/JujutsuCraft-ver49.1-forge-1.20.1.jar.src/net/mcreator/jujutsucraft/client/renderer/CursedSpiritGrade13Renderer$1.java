/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit1_3;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade13Entity;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.LivingEntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.RenderLayerParent;
/*    */ import net.minecraft.client.renderer.entity.layers.RenderLayer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ 
/*    */ class null
/*    */   extends RenderLayer<CursedSpiritGrade13Entity, Modelcursedspirit1_3<CursedSpiritGrade13Entity>> {
/*    */   final ResourceLocation LAYER_TEXTURE;
/*    */   
/*    */   null(RenderLayerParent<CursedSpiritGrade13Entity, Modelcursedspirit1_3<CursedSpiritGrade13Entity>> arg0) {
/* 21 */     super(arg0);
/* 22 */     this.LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/cursedspirit1_3__glow.png");
/*    */   }
/*    */   
/*    */   public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, CursedSpiritGrade13Entity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 26 */     VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 27 */     ((Modelcursedspirit1_3)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade13Renderer$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */