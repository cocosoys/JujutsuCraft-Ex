/*     */ package net.mcreator.jujutsucraft.client.screens;
/*     */ 
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicCooldownCombatProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicCooldownMagicOnlyProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicCooldownProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicDoubleCursedTechniqueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OChangeProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OCoolTimeCombatProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OCoolTimeProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OCoolTimeSelectingProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OCostProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OCursePowerProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OSwitchProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OTechniqueNameProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OUseProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayCooldown2Procedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayCooldown2TimerProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayCursedSkillProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayDefaultSkillProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayDomainSkillProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayHaveTechniqueProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayPassiveProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.OverlayPhysicalSkillProcedure;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.player.LocalPlayer;
/*     */ import net.minecraft.client.renderer.GameRenderer;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.client.event.RenderGuiEvent;
/*     */ import net.minecraftforge.eventbus.api.EventPriority;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber({Dist.CLIENT})
/*     */ public class OverlayDefaultOverlay
/*     */ {
/*     */   @SubscribeEvent(priority = EventPriority.HIGH)
/*     */   public static void eventHandler(RenderGuiEvent.Pre event) {
/*  47 */     int w = event.getWindow().m_85445_();
/*  48 */     int h = event.getWindow().m_85446_();
/*  49 */     Level world = null;
/*  50 */     double x = 0.0D;
/*  51 */     double y = 0.0D;
/*  52 */     double z = 0.0D;
/*  53 */     LocalPlayer localPlayer = (Minecraft.m_91087_()).f_91074_;
/*  54 */     if (localPlayer != null) {
/*  55 */       world = localPlayer.m_9236_();
/*  56 */       x = localPlayer.m_20185_();
/*  57 */       y = localPlayer.m_20186_();
/*  58 */       z = localPlayer.m_20189_();
/*     */     } 
/*  60 */     RenderSystem.disableDepthTest();
/*  61 */     RenderSystem.depthMask(false);
/*  62 */     RenderSystem.enableBlend();
/*  63 */     RenderSystem.setShader(GameRenderer::m_172817_);
/*  64 */     RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
/*  65 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  66 */     if (OverlayHaveTechniqueProcedure.execute((Entity)localPlayer)) {
/*  67 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/tex_transblack.png"), -7, h - 43, 0.0F, 0.0F, 128, 48, 128, 48);
/*     */       
/*  69 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_magic.png"), 14, h - 22, 0.0F, 0.0F, 16, 16, 16, 16);
/*     */       
/*  71 */       if (LogicCooldownProcedure.execute((Entity)localPlayer)) {
/*  72 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_cooldown.png"), 14, h - 22, 0.0F, 0.0F, 16, 16, 16, 16);
/*     */       }
/*  74 */       event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_punch.png"), 2, h - 22, 0.0F, 0.0F, 16, 16, 16, 16);
/*     */       
/*  76 */       if (LogicCooldownCombatProcedure.execute((Entity)localPlayer)) {
/*  77 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_cooldown.png"), 2, h - 22, 0.0F, 0.0F, 16, 16, 16, 16);
/*     */       }
/*  79 */       if (OverlayDomainSkillProcedure.execute((Entity)localPlayer)) {
/*  80 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_domain_expansion2.png"), 0, h - 45, 0.0F, 0.0F, 32, 32, 32, 32);
/*     */       }
/*  82 */       if (OverlayCursedSkillProcedure.execute((Entity)localPlayer)) {
/*  83 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_magic.png"), 0, h - 45, 0.0F, 0.0F, 32, 32, 32, 32);
/*     */       }
/*  85 */       if (OverlayDefaultSkillProcedure.execute((Entity)localPlayer)) {
/*  86 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_default.png"), 0, h - 45, 0.0F, 0.0F, 32, 32, 32, 32);
/*     */       }
/*  88 */       if (OverlayPhysicalSkillProcedure.execute((Entity)localPlayer)) {
/*  89 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_punch.png"), 0, h - 45, 0.0F, 0.0F, 32, 32, 32, 32);
/*     */       }
/*  91 */       if (OverlayPassiveProcedure.execute((Entity)localPlayer)) {
/*  92 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_passive.png"), 0, h - 45, 0.0F, 0.0F, 32, 32, 32, 32);
/*     */       }
/*  94 */       if (OverlayCooldown2Procedure.execute((Entity)localPlayer)) {
/*  95 */         event.getGuiGraphics().m_280163_(new ResourceLocation("jujutsucraft:textures/screens/icon_cooldown.png"), 0, h - 45, 0.0F, 0.0F, 32, 32, 32, 32);
/*     */       }
/*  97 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */           
/*  99 */           OCursePowerProcedure.execute((Entity)localPlayer), 33, h - 40, -205, false);
/* 100 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */           
/* 102 */           OTechniqueNameProcedure.execute((Entity)localPlayer), 33, h - 31, -205, false);
/* 103 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */           
/* 105 */           OCostProcedure.execute((Entity)localPlayer), 33, h - 22, -205, false);
/* 106 */       if (OverlayCooldown2TimerProcedure.execute((Entity)localPlayer))
/* 107 */         event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */             
/* 109 */             OCoolTimeSelectingProcedure.execute((Entity)localPlayer), 13, h - 33, -205, false); 
/* 110 */       if (LogicCooldownCombatProcedure.execute((Entity)localPlayer))
/* 111 */         event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */             
/* 113 */             OCoolTimeCombatProcedure.execute((Entity)localPlayer), 7, h - 19, -205, false); 
/* 114 */       if (LogicCooldownMagicOnlyProcedure.execute((Entity)localPlayer))
/* 115 */         event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */             
/* 117 */             OCoolTimeProcedure.execute((Entity)localPlayer), 20, h - 19, -205, false); 
/* 118 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */           
/* 120 */           OUseProcedure.execute((Entity)localPlayer), 88, h - 10, -6710887, false);
/* 121 */       if (LogicDoubleCursedTechniqueProcedure.execute((Entity)localPlayer))
/* 122 */         event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */             
/* 124 */             OSwitchProcedure.execute((Entity)localPlayer), 34, h - 10, -6736897, false); 
/* 125 */       event.getGuiGraphics().m_280056_((Minecraft.m_91087_()).f_91062_, 
/*     */           
/* 127 */           OChangeProcedure.execute((Entity)localPlayer), 88, h - 19, -6710887, false);
/*     */     } 
/* 129 */     RenderSystem.depthMask(true);
/* 130 */     RenderSystem.defaultBlendFunc();
/* 131 */     RenderSystem.enableDepthTest();
/* 132 */     RenderSystem.disableBlend();
/* 133 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\screens\OverlayDefaultOverlay.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */