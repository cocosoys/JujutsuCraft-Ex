/*    */ package net.mcreator.jujutsucraft.client.screens;
/*    */ 
/*    */ import com.mojang.blaze3d.platform.GlStateManager;
/*    */ import com.mojang.blaze3d.systems.RenderSystem;
/*    */ import net.mcreator.jujutsucraft.procedures.LogicCantJustGuardProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.LogicGuardProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.LogicJustGuardProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OBackstepProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.ODoubleJumpDispProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.ODoubleJumpProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OFlyDispProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OFlyProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.OverlayHaveTechniqueProcedure;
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
/*    */ public class OverlayBackstepOverlay
/*    */ {
/*    */   @SubscribeEvent(priority = EventPriority.LOW)
/*    */   public static void eventHandler(RenderGuiEvent.Pre event) {
/* 35 */     int w = event.getWindow().m_85445_();
/* 36 */     int h = event.getWindow().m_85446_();
/* 37 */     Level world = null;
/* 38 */     double x = 0.0D;
/* 39 */     double y = 0.0D;
/* 40 */     double z = 0.0D;
/* 41 */     LocalPlayer localPlayer = (Minecraft.m_91087_()).f_91074_;
/* 42 */     if (localPlayer != null) {
/* 43 */       world = localPlayer.m_9236_();
/* 44 */       x = localPlayer.m_20185_();
/* 45 */       y = localPlayer.m_20186_();
/* 46 */       z = localPlayer.m_20189_();
/*    */     } 
/* 48 */     RenderSystem.disableDepthTest();
/* 49 */     RenderSystem.depthMask(false);
/* 50 */     RenderSystem.enableBlend();
/* 51 */     RenderSystem.setShader(GameRenderer::m_172817_);
/* 52 */     RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
/* 53 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 54 */     if (OverlayHaveTechniqueProcedure.execute((Entity)localPlayer)) {
/* 55 */       if (LogicCantJustGuardProcedure.execute((Entity)localPlayer)) {
/* 56 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_guard_cooldown.png"), w / 2 + -8, h - 53, 0.0F, 0.0F, 16, 16, 16, 16);
/*    */       }
/* 58 */       if (LogicGuardProcedure.execute((Entity)localPlayer)) {
/* 59 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/guard.png"), w / 2 + -8, h - 53, 0.0F, 0.0F, 16, 16, 16, 16);
/*    */       }
/* 61 */       if (LogicJustGuardProcedure.execute((Entity)localPlayer)) {
/* 62 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/guard_just.png"), w / 2 + -16, h - 61, 0.0F, 0.0F, 32, 32, 32, 32);
/*    */       }
/* 64 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_backstep.png"), w / 2 + 6, h - 53, 0.0F, 0.0F, 16, 16, 16, 16);
/*    */       
/* 66 */       if (ODoubleJumpDispProcedure.execute((Entity)localPlayer)) {
/* 67 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_double_jump.png"), w / 2 + 6, h - 62, 0.0F, 0.0F, 16, 16, 16, 16);
/*    */       }
/* 69 */       if (OFlyDispProcedure.execute((Entity)localPlayer)) {
/* 70 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_fly.png"), w / 2 + 6, h - 71, 0.0F, 0.0F, 16, 16, 16, 16);
/*    */       }
/* 72 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */           
/* 74 */           OBackstepProcedure.execute((Entity)localPlayer), w / 2 + 19, h - 48, -1, false);
/* 75 */       if (ODoubleJumpDispProcedure.execute((Entity)localPlayer))
/* 76 */         event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */             
/* 78 */             ODoubleJumpProcedure.execute((Entity)localPlayer), w / 2 + 19, h - 57, -1, false); 
/* 79 */       if (OFlyDispProcedure.execute((Entity)localPlayer))
/* 80 */         event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*    */             
/* 82 */             OFlyProcedure.execute((Entity)localPlayer), w / 2 + 19, h - 66, -1, false); 
/*    */     } 
/* 84 */     RenderSystem.depthMask(true);
/* 85 */     RenderSystem.defaultBlendFunc();
/* 86 */     RenderSystem.enableDepthTest();
/* 87 */     RenderSystem.disableBlend();
/* 88 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\screens\OverlayBackstepOverlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */