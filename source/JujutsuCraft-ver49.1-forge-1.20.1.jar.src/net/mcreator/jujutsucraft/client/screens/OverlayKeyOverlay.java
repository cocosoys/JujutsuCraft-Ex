/*    */ package net.mcreator.jujutsucraft.client.screens;
/*    */ 
/*    */ import com.mojang.blaze3d.platform.GlStateManager;
/*    */ import com.mojang.blaze3d.systems.RenderSystem;
/*    */ import net.mcreator.jujutsucraft.procedures.OverlayHaveCursedTechniqueProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OverlayKeyGProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OverlayKeyMProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OverlayKeyNProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OverlayKeyVProcedure;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.player.LocalPlayer;
/*    */ import net.minecraft.client.renderer.GameRenderer;
/*    */ import net.minecraft.resources.ResourceLocation;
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
/*    */ 
/*    */ @EventBusSubscriber({Dist.CLIENT})
/*    */ public class OverlayKeyOverlay
/*    */ {
/*    */   @SubscribeEvent(priority = EventPriority.LOW)
/*    */   public static void eventHandler(RenderGuiEvent.Pre event) {
/* 31 */     int w = event.getWindow().m_85445_();
/* 32 */     int h = event.getWindow().m_85446_();
/* 33 */     Level world = null;
/* 34 */     double x = 0.0D;
/* 35 */     double y = 0.0D;
/* 36 */     double z = 0.0D;
/* 37 */     LocalPlayer localPlayer = (Minecraft.m_91087_()).f_91074_;
/* 38 */     if (localPlayer != null) {
/* 39 */       world = localPlayer.m_9236_();
/* 40 */       x = localPlayer.m_20185_();
/* 41 */       y = localPlayer.m_20186_();
/* 42 */       z = localPlayer.m_20189_();
/*    */     } 
/* 44 */     RenderSystem.disableDepthTest();
/* 45 */     RenderSystem.depthMask(false);
/* 46 */     RenderSystem.enableBlend();
/* 47 */     RenderSystem.setShader(GameRenderer::m_172817_);
/* 48 */     RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
/* 49 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 50 */     if (OverlayHaveCursedTechniqueProcedure.execute((Entity)localPlayer)) {
/* 51 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/overlay_technique.png"), w / 2 + 91, h - 25, 0.0F, 0.0F, 26, 26, 26, 26);
/*    */       
/* 53 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/overlay_simple_domain.png"), w / 2 + 117, h - 25, 0.0F, 0.0F, 26, 26, 26, 26);
/*    */       
/* 55 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/overlay_reversed_cursed_technique.png"), w / 2 + 143, h - 25, 0.0F, 0.0F, 26, 26, 26, 26);
/*    */       
/* 57 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/overlay_domain_amplification.png"), w / 2 + 169, h - 25, 0.0F, 0.0F, 26, 26, 26, 26);
/*    */       
/* 59 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 61 */           OverlayKeyVProcedure.execute((Entity)localPlayer), w / 2 + 102, h - 9, -1, false);
/* 62 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 64 */           OverlayKeyGProcedure.execute((Entity)localPlayer), w / 2 + 128, h - 9, -1, false);
/* 65 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 67 */           OverlayKeyMProcedure.execute((Entity)localPlayer), w / 2 + 154, h - 9, -1, false);
/* 68 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 70 */           OverlayKeyNProcedure.execute((Entity)localPlayer), w / 2 + 180, h - 9, -1, false);
/*    */     } 
/* 72 */     RenderSystem.depthMask(true);
/* 73 */     RenderSystem.defaultBlendFunc();
/* 74 */     RenderSystem.enableDepthTest();
/* 75 */     RenderSystem.disableBlend();
/* 76 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\screens\OverlayKeyOverlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */