/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import net.mcreator.jujutsucraft.client.model.ModelMahitoHand3;
/*    */ import net.mcreator.jujutsucraft.entity.EntityMahitoHand3Entity;
/*    */ import net.mcreator.jujutsucraft.procedures.SizeByNBTProcedure;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ public class EntityMahitoHand3Renderer extends MobRenderer<EntityMahitoHand3Entity, ModelMahitoHand3<EntityMahitoHand3Entity>> {
/*    */   public EntityMahitoHand3Renderer(EntityRendererProvider.Context context) {
/* 17 */     super(context, (EntityModel)new ModelMahitoHand3(context.m_174023_(ModelMahitoHand3.LAYER_LOCATION)), 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scale(EntityMahitoHand3Entity entity, PoseStack poseStack, float f) {
/* 22 */     Level world = entity.m_9236_();
/* 23 */     double x = entity.m_20185_();
/* 24 */     double y = entity.m_20186_();
/* 25 */     double z = entity.m_20189_();
/* 26 */     float scale = (float)SizeByNBTProcedure.execute((Entity)entity);
/* 27 */     poseStack.m_85841_(scale, scale, scale);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(EntityMahitoHand3Entity entity) {
/* 32 */     return new ResourceLocation("jujutsucraft:textures/entities/mahitohand3.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\EntityMahitoHand3Renderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */