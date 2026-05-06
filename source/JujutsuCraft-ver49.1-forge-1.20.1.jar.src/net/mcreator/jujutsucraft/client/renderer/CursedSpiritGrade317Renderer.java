/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit3_17;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade317Entity;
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
/*    */ 
/*    */ public class CursedSpiritGrade317Renderer extends MobRenderer<CursedSpiritGrade317Entity, Modelcursedspirit3_17<CursedSpiritGrade317Entity>> {
/*    */   public CursedSpiritGrade317Renderer(EntityRendererProvider.Context context) {
/* 20 */     super(context, (EntityModel)new Modelcursedspirit3_17(context.m_174023_(Modelcursedspirit3_17.LAYER_LOCATION)), 0.0F);
/* 21 */     m_115326_(new RenderLayer<CursedSpiritGrade317Entity, Modelcursedspirit3_17<CursedSpiritGrade317Entity>>((RenderLayerParent)this) {
/* 22 */           final ResourceLocation LAYER_TEXTURE = new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_17_glow.png");
/*    */ 
/*    */           
/*    */           public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, CursedSpiritGrade317Entity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 26 */             VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110488_(this.LAYER_TEXTURE));
/* 27 */             ((Modelcursedspirit3_17)m_117386_()).m_7695_(poseStack, vertexConsumer, light, LivingEntityRenderer.m_115338_((LivingEntity)entity, 0.0F), 1.0F, 1.0F, 1.0F, 1.0F);
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(CursedSpiritGrade317Entity entity) {
/* 34 */     return new ResourceLocation("jujutsucraft:textures/entities/cursedspirit3_17.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\CursedSpiritGrade317Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */