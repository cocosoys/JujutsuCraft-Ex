/*    */ package net.mcreator.jujutsucraft.item.model;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.item.MythicalBeastAmberItem;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*    */ import software.bernie.geckolib.model.GeoModel;
/*    */ 
/*    */ public class MythicalBeastAmberModel
/*    */   extends GeoModel<MythicalBeastAmberItem>
/*    */ {
/*    */   public ResourceLocation getAnimationResource(MythicalBeastAmberItem object) {
/* 12 */     return new ResourceLocation("jujutsucraft", "animations/mythicalbeastamber_head.animation.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getModelResource(MythicalBeastAmberItem object) {
/* 17 */     return new ResourceLocation("jujutsucraft", "geo/mythicalbeastamber_head.geo.json");
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureResource(MythicalBeastAmberItem object) {
/* 22 */     return new ResourceLocation("jujutsucraft", "textures/item/mythical_beast_amber_head.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\model\MythicalBeastAmberModel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */