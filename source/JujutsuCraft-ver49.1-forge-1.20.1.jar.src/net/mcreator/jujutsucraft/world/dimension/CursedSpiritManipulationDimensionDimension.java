/*    */ package net.mcreator.jujutsucraft.world.dimension;
/*    */ 
/*    */ import net.minecraft.client.renderer.DimensionSpecialEffects;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.client.event.RegisterDimensionSpecialEffectsEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class CursedSpiritManipulationDimensionDimension
/*    */ {
/*    */   @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */   public static class CursedSpiritManipulationDimensionSpecialEffectsHandler {
/*    */     @SubscribeEvent
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void registerDimensionSpecialEffects(RegisterDimensionSpecialEffectsEvent event) {
/* 21 */       DimensionSpecialEffects customEffect = new DimensionSpecialEffects(Float.NaN, true, DimensionSpecialEffects.SkyType.NONE, false, false)
/*    */         {
/*    */           public Vec3 m_5927_(Vec3 color, float sunHeight) {
/* 24 */             return new Vec3(0.0D, 0.0D, 0.0D);
/*    */           }
/*    */ 
/*    */           
/*    */           public boolean m_5781_(int x, int y) {
/* 29 */             return true;
/*    */           }
/*    */         };
/* 32 */       event.register(new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension"), customEffect);
/*    */     }
/*    */   }
/*    */   
/*    */   class null extends DimensionSpecialEffects {
/*    */     null(float arg0, boolean arg1, DimensionSpecialEffects.SkyType arg2, boolean arg3, boolean arg4) {
/*    */       super(arg0, arg1, arg2, arg3, arg4);
/*    */     }
/*    */     
/*    */     public Vec3 m_5927_(Vec3 color, float sunHeight) {
/*    */       return new Vec3(0.0D, 0.0D, 0.0D);
/*    */     }
/*    */     
/*    */     public boolean m_5781_(int x, int y) {
/*    */       return true;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\world\dimension\CursedSpiritManipulationDimensionDimension.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */