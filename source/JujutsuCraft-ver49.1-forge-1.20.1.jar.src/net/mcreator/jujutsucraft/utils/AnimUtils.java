/*    */ package net.mcreator.jujutsucraft.utils;
/*    */ 
/*    */ import com.mojang.blaze3d.vertex.PoseStack;
/*    */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*    */ import net.minecraft.client.model.geom.ModelPart;
/*    */ import software.bernie.geckolib.cache.object.GeoBone;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnimUtils
/*    */ {
/*    */   public static void renderPartOverBone(ModelPart model, GeoBone bone, PoseStack stack, VertexConsumer buffer, int packedLightIn, int packedOverlayIn, float alpha) {
/* 14 */     renderPartOverBone(model, bone, stack, buffer, packedLightIn, packedOverlayIn, 1.0F, 1.0F, 1.0F, alpha);
/*    */   }
/*    */   
/*    */   public static void renderPartOverBone(ModelPart model, GeoBone bone, PoseStack stack, VertexConsumer buffer, int packedLightIn, int packedOverlayIn, float r, float g, float b, float a) {
/* 18 */     setupModelFromBone(model, bone);
/* 19 */     model.m_104306_(stack, buffer, packedLightIn, packedOverlayIn, r, g, b, a);
/*    */   }
/*    */   
/*    */   public static void setupModelFromBone(ModelPart model, GeoBone bone) {
/* 23 */     model.m_104227_(bone.getPivotX(), bone.getPivotY(), bone.getPivotZ());
/* 24 */     model.f_104203_ = 0.0F;
/* 25 */     model.f_104204_ = 0.0F;
/* 26 */     model.f_104205_ = 0.0F;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraf\\utils\AnimUtils.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */