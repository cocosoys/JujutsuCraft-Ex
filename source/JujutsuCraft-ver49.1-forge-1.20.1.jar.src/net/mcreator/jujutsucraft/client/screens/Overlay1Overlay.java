/*    */ package net.mcreator.jujutsucraft.client.screens;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.OOverlay1Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OOverlay2Procedure;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.player.LocalPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.client.event.RenderGuiEvent;
/*    */ import net.minecraftforge.eventbus.api.EventPriority;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber({Dist.CLIENT})
/*    */ public class Overlay1Overlay
/*    */ {
/*    */   @SubscribeEvent(priority = EventPriority.NORMAL)
/*    */   public static void eventHandler(RenderGuiEvent.Pre event) {
/* 23 */     int w = event.getWindow().m_85445_();
/* 24 */     int h = event.getWindow().m_85446_();
/* 25 */     Level world = null;
/* 26 */     double x = 0.0D;
/* 27 */     double y = 0.0D;
/* 28 */     double z = 0.0D;
/* 29 */     LocalPlayer localPlayer = (Minecraft.m_91087_()).f_91074_;
/* 30 */     if (localPlayer != null) {
/* 31 */       world = localPlayer.m_9236_();
/* 32 */       x = localPlayer.m_20185_();
/* 33 */       y = localPlayer.m_20186_();
/* 34 */       z = localPlayer.m_20189_();
/*    */     } 
/*    */     
/* 37 */     event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */         
/* 39 */         OOverlay1Procedure.execute((Entity)localPlayer), w / 2 + 108, h - 43, -1, false);
/* 40 */     event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */         
/* 42 */         OOverlay2Procedure.execute((Entity)localPlayer), w / 2 + 108, h - 34, -1, false);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\screens\Overlay1Overlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */