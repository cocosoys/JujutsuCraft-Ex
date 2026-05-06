/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ import net.mcreator.jujutsucraft.item.MythicalBeastAmberItem;
/*    */ import net.mcreator.jujutsucraft.item.model.MythicalBeastAmberModel;
/*    */ import net.minecraft.client.renderer.MultiBufferSource;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.item.Item;
/*    */ import software.bernie.geckolib.cache.object.GeoBone;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ import software.bernie.geckolib.renderer.GeoArmorRenderer;
/*    */ 
/*    */ public class MythicalBeastAmberArmorRenderer extends GeoArmorRenderer<MythicalBeastAmberItem> {
/*    */   public MythicalBeastAmberArmorRenderer() {
/* 15 */     super((GeoModel)new MythicalBeastAmberModel());
/* 16 */     this.head = new GeoBone(null, "armorHead", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 17 */     this.body = new GeoBone(null, "armorBody", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 18 */     this.rightArm = new GeoBone(null, "armorRightArm", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 19 */     this.leftArm = new GeoBone(null, "armorLeftArm", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 20 */     this.rightLeg = new GeoBone(null, "armorRightLeg", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 21 */     this.leftLeg = new GeoBone(null, "armorLeftLeg", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 22 */     this.rightBoot = new GeoBone(null, "armorRightBoot", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/* 23 */     this.leftBoot = new GeoBone(null, "armorLeftBoot", Boolean.valueOf(false), Double.valueOf(0.0D), Boolean.valueOf(false), Boolean.valueOf(false));
/*    */   }
/*    */ 
/*    */   
/*    */   public RenderType getRenderType(MythicalBeastAmberItem animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
/* 28 */     return RenderType.m_110473_(getTextureLocation((GeoAnimatable)animatable));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\MythicalBeastAmberArmorRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */