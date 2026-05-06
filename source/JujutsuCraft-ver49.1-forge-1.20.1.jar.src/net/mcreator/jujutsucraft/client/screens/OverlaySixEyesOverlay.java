/*    */ package net.mcreator.jujutsucraft.client.screens;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyes4Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyes5Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyes6Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyes7Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyes8Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyes9Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DataSixEyesDisplayOverlayIngameProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OSixEye1Procedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OSixEye2Procedure;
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
/*    */ public class OverlaySixEyesOverlay
/*    */ {
/*    */   @SubscribeEvent(priority = EventPriority.NORMAL)
/*    */   public static void eventHandler(RenderGuiEvent.Pre event) {
/* 30 */     int w = event.getWindow().m_85445_();
/* 31 */     int h = event.getWindow().m_85446_();
/* 32 */     Level world = null;
/* 33 */     double x = 0.0D;
/* 34 */     double y = 0.0D;
/* 35 */     double z = 0.0D;
/* 36 */     LocalPlayer localPlayer = (Minecraft.m_91087_()).f_91074_;
/* 37 */     if (localPlayer != null) {
/* 38 */       world = localPlayer.m_9236_();
/* 39 */       x = localPlayer.m_20185_();
/* 40 */       y = localPlayer.m_20186_();
/* 41 */       z = localPlayer.m_20189_();
/*    */     } 
/* 43 */     if (DataSixEyesDisplayOverlayIngameProcedure.execute((Entity)localPlayer)) {
/* 44 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 46 */           DataSixEyes4Procedure.execute((Entity)localPlayer), 6, 71, -205, false);
/* 47 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 49 */           DataSixEyes5Procedure.execute((Entity)localPlayer), 6, 80, -205, false);
/* 50 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 52 */           DataSixEyes6Procedure.execute((Entity)localPlayer), 6, 98, -205, false);
/* 53 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 55 */           DataSixEyes7Procedure.execute((Entity)localPlayer), 6, 107, -205, false);
/* 56 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 58 */           DataSixEyes8Procedure.execute((Entity)localPlayer), 6, 116, -205, false);
/* 59 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 61 */           DataSixEyes9Procedure.execute((Entity)localPlayer), 6, 125, -205, false);
/* 62 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 64 */           OSixEye1Procedure.execute((Entity)localPlayer), w / 2 + -45, h / 2 + -121, -205, false);
/* 65 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 67 */           OSixEye2Procedure.execute((Entity)localPlayer), w / 2 + -45, h / 2 + -112, -205, false);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\screens\OverlaySixEyesOverlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */