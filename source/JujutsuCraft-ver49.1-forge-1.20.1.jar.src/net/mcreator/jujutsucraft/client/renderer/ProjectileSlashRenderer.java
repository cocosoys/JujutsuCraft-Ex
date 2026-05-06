/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.mcreator.jujutsucraft.entity.ProjectileSlashEntity;
/*    */ import net.mcreator.jujutsucraft.entity.model.ProjectileSlashModel;
/*    */ import net.mcreator.jujutsucraft.procedures.CanSeeSukunaSlashProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.player.LocalPlayer;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import software.bernie.geckolib.cache.object.BakedGeoModel;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.renderer.GeoEntityRenderer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProjectileSlashRenderer
/*    */   extends GeoEntityRenderer<ProjectileSlashEntity>
/*    */ {
/*    */   public ProjectileSlashRenderer(EntityRendererProvider.Context renderManager) {
/* 30 */     super(renderManager, (GeoModel)new ProjectileSlashModel());
/* 31 */     this.f_114477_ = 0.0F;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void render(ProjectileSlashEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
/* 38 */     LocalPlayer localPlayer = (Minecraft.m_91087_()).f_91074_;
/* 39 */     Level world = entity.m_9236_();
/* 40 */     if (localPlayer != null && !CanSeeSukunaSlashProcedure.execute((LevelAccessor)world, (Entity)entity, (Entity)localPlayer)) {
/*    */       return;
/*    */     }
/* 43 */     super.m_7392_((Entity)entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public RenderType getRenderType(ProjectileSlashEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/* 49 */     return RenderType.m_110473_(m_5478_((Entity)animatable));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void preRender(PoseStack poseStack, ProjectileSlashEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/* 55 */     Level world = entity.m_9236_();
/* 56 */     double x = entity.m_20185_();
/* 57 */     double y = entity.m_20186_();
/* 58 */     double z = entity.m_20189_();
/* 59 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 60 */     this.scaleHeight = scale;
/* 61 */     this.scaleWidth = scale;
/* 62 */     super.preRender(poseStack, (Entity)entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getDeathMaxRotation(ProjectileSlashEntity entityLivingBaseIn) {
/* 67 */     return 0.0F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\ProjectileSlashRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */