/*     */ package net.mcreator.jujutsucraft.client.gui;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import java.util.HashMap;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModScreens;
/*     */ import net.mcreator.jujutsucraft.network.SelectTechnique2ButtonMessage;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectTechnique2Menu;
/*     */ import net.minecraft.client.gui.GuiGraphics;
/*     */ import net.minecraft.client.gui.components.Button;
/*     */ import net.minecraft.client.gui.components.events.GuiEventListener;
/*     */ import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.world.entity.player.Inventory;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*     */ import net.minecraft.world.level.Level;
/*     */ 
/*     */ public class SelectTechnique2Screen
/*     */   extends AbstractContainerScreen<SelectTechnique2Menu> implements JujutsucraftModScreens.WidgetScreen {
/*  22 */   private static final HashMap<String, Object> guistate = SelectTechnique2Menu.guistate; private final Level world; private final int x;
/*     */   private final int y;
/*     */   private final int z;
/*     */   private final Player entity;
/*  26 */   private static final HashMap<String, String> textstate = new HashMap<>();
/*     */   Button button_smallpox00;
/*     */   Button button_rozetsu;
/*     */   Button button_empty;
/*     */   Button button_crystal_curse;
/*     */   
/*     */   public SelectTechnique2Screen(SelectTechnique2Menu container, Inventory inventory, Component text) {
/*  33 */     super((AbstractContainerMenu)container, inventory, text);
/*  34 */     this.world = container.world;
/*  35 */     this.x = container.x;
/*  36 */     this.y = container.y;
/*  37 */     this.z = container.z;
/*  38 */     this.entity = container.entity;
/*  39 */     this.f_97726_ = 419;
/*  40 */     this.f_97727_ = 246;
/*     */   }
/*     */   
/*  43 */   private static final ResourceLocation texture = new ResourceLocation("jujutsucraft:textures/screens/select_technique_2.png");
/*     */ 
/*     */   
/*     */   public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
/*  47 */     m_280273_(guiGraphics);
/*  48 */     super.m_88315_(guiGraphics, mouseX, mouseY, partialTicks);
/*  49 */     m_280072_(guiGraphics, mouseX, mouseY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
/*  54 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  55 */     RenderSystem.enableBlend();
/*  56 */     RenderSystem.defaultBlendFunc();
/*  57 */     guiGraphics.m_280163_(texture, this.f_97735_, this.f_97736_, 0.0F, 0.0F, this.f_97726_, this.f_97727_, this.f_97726_, this.f_97727_);
/*  58 */     RenderSystem.disableBlend();
/*     */   }
/*     */   
/*     */   public HashMap<String, Object> getWidgets() {
/*  62 */     return guistate;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7933_(int key, int b, int c) {
/*  67 */     if (key == 256) {
/*  68 */       this.f_96541_.f_91074_.m_6915_();
/*  69 */       return true;
/*     */     } 
/*  71 */     return super.m_7933_(key, b, c);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void m_280003_(GuiGraphics guiGraphics, int mouseX, int mouseY) {}
/*     */ 
/*     */   
/*     */   public void m_7856_() {
/*  80 */     super.m_7856_();
/*  81 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  86 */       .button_smallpox00 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique_2.button_smallpox00"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechnique2ButtonMessage(0, this.x, this.y, this.z, textstate)); SelectTechnique2ButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 20, 77, 20).m_253136_();
/*  87 */     guistate.put("button:button_smallpox00", this.button_smallpox00);
/*  88 */     m_142416_((GuiEventListener)this.button_smallpox00);
/*  89 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  94 */       .button_rozetsu = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique_2.button_rozetsu"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechnique2ButtonMessage(1, this.x, this.y, this.z, textstate)); SelectTechnique2ButtonMessage.handleButtonAction(this.entity, 1, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 200, 77, 20).m_253136_();
/*  95 */     guistate.put("button:button_rozetsu", this.button_rozetsu);
/*  96 */     m_142416_((GuiEventListener)this.button_rozetsu);
/*  97 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       .button_empty = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique_2.button_empty"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechnique2ButtonMessage(2, this.x, this.y, this.z, textstate)); SelectTechnique2ButtonMessage.handleButtonAction(this.entity, 2, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 223, 18, 20).m_253136_();
/* 103 */     guistate.put("button:button_empty", this.button_empty);
/* 104 */     m_142416_((GuiEventListener)this.button_empty);
/* 105 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 110 */       .button_crystal_curse = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique_2.button_crystal_curse"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechnique2ButtonMessage(3, this.x, this.y, this.z, textstate)); SelectTechnique2ButtonMessage.handleButtonAction(this.entity, 3, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 178, 77, 20).m_253136_();
/* 111 */     guistate.put("button:button_crystal_curse", this.button_crystal_curse);
/* 112 */     m_142416_((GuiEventListener)this.button_crystal_curse);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\gui\SelectTechnique2Screen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */