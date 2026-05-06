/*    */ package net.mcreator.jujutsucraft.item.renderer;
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ import net.mcreator.jujutsucraft.item.DeathPaintingItem;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemDisplayContext;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ 
/*    */ public class DeathPaintingItemRenderer extends GeoItemRenderer<DeathPaintingItem> {
/*    */   private static final float SCALE_RECIPROCAL = 0.0625F;
/*    */   protected boolean renderArms;
/*    */   protected MultiBufferSource currentBuffer;
/*    */   protected RenderType renderType;
/*    */   
/*    */   public DeathPaintingItemRenderer() {
/* 23 */     super((GeoModel)new DeathPaintingItemModel());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     this.renderArms = false;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 37 */     this.hiddenBones = new HashSet<>();
/* 38 */     this.suppressedBones = new HashSet<>();
/*    */   } public ItemDisplayContext transformType; protected DeathPaintingItem animatable; private final Set<String> hiddenBones; private final Set<String> suppressedBones; public RenderType getRenderType(DeathPaintingItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/*    */     return RenderType.m_110473_(getTextureLocation(animatable));
/*    */   } public void m_108829_(ItemStack stack, ItemDisplayContext transformType, PoseStack matrixStack, MultiBufferSource bufferIn, int combinedLightIn, int p_239207_6_) {
/* 42 */     this.transformType = transformType;
/* 43 */     super.m_108829_(stack, transformType, matrixStack, bufferIn, combinedLightIn, p_239207_6_);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void actuallyRender(PoseStack matrixStackIn, DeathPaintingItem animatable, BakedGeoModel model, RenderType type, MultiBufferSource renderTypeBuffer, VertexConsumer vertexBuilder, boolean isRenderer, float partialTicks, int packedLightIn, int packedOverlayIn, float red, float green, float blue, float alpha) {
/* 49 */     this.currentBuffer = renderTypeBuffer;
/* 50 */     this.renderType = type;
/* 51 */     this.animatable = animatable;
/* 52 */     super.actuallyRender(matrixStackIn, (Item)animatable, model, type, renderTypeBuffer, vertexBuilder, isRenderer, partialTicks, packedLightIn, packedOverlayIn, red, green, blue, alpha);
/* 53 */     if (this.renderArms) {
/* 54 */       this.renderArms = false;
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(DeathPaintingItem instance) {
/* 60 */     return super.getTextureLocation((Item)instance);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\renderer\DeathPaintingItemRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */