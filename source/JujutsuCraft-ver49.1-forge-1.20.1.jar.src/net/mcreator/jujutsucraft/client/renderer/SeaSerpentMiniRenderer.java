/*    */ package net.mcreator.jujutsucraft.client.renderer;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.client.model.Modeldagon_fish_mini;
/*    */ import net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity;
/*    */ import net.minecraft.client.model.EntityModel;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererProvider;
/*    */ import net.minecraft.client.renderer.entity.MobRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class SeaSerpentMiniRenderer extends MobRenderer<SeaSerpentMiniEntity, Modeldagon_fish_mini<SeaSerpentMiniEntity>> {
/*    */   public SeaSerpentMiniRenderer(EntityRendererProvider.Context context) {
/* 13 */     super(context, (EntityModel)new Modeldagon_fish_mini(context.m_174023_(Modeldagon_fish_mini.LAYER_LOCATION)), 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ResourceLocation getTextureLocation(SeaSerpentMiniEntity entity) {
/* 18 */     return new ResourceLocation("jujutsucraft:textures/entities/dagon_fish_mini.png");
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\renderer\SeaSerpentMiniRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */