/*     */ package net.mcreator.jujutsucraft.client.gui;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import java.util.HashMap;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModScreens;
/*     */ import net.mcreator.jujutsucraft.network.SelectProfessionButtonMessage;
/*     */ import net.mcreator.jujutsucraft.procedures.ProfessionLogicProcedure;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectProfessionMenu;
/*     */ import net.minecraft.client.gui.GuiGraphics;
/*     */ import net.minecraft.client.gui.components.Button;
/*     */ import net.minecraft.client.gui.components.events.GuiEventListener;
/*     */ import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Inventory;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*     */ import net.minecraft.world.level.Level;
/*     */ 
/*     */ public class SelectProfessionScreen extends AbstractContainerScreen<SelectProfessionMenu> implements JujutsucraftModScreens.WidgetScreen {
/*  23 */   private static final HashMap<String, Object> guistate = SelectProfessionMenu.guistate; private final Level world; private final int x;
/*     */   private final int y;
/*     */   private final int z;
/*     */   private final Player entity;
/*  27 */   private static final HashMap<String, String> textstate = new HashMap<>();
/*     */   Button button_curse_user;
/*     */   Button button_jujutsu_sorcerer;
/*     */   Button button_cursed_spirit;
/*     */   
/*     */   public SelectProfessionScreen(SelectProfessionMenu container, Inventory inventory, Component text) {
/*  33 */     super((AbstractContainerMenu)container, inventory, text);
/*  34 */     this.world = container.world;
/*  35 */     this.x = container.x;
/*  36 */     this.y = container.y;
/*  37 */     this.z = container.z;
/*  38 */     this.entity = container.entity;
/*  39 */     this.f_97726_ = 128;
/*  40 */     this.f_97727_ = 100;
/*     */   }
/*     */   
/*  43 */   private static final ResourceLocation texture = new ResourceLocation("jujutsucraft:textures/screens/select_profession.png");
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
/*     */   protected void m_280003_(GuiGraphics guiGraphics, int mouseX, int mouseY) {
/*  76 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_profession.label_you_are"), 18, 10, -12829636, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7856_() {
/*  81 */     super.m_7856_();
/*  82 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  87 */       .button_curse_user = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_profession.button_curse_user"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectProfessionButtonMessage(0, this.x, this.y, this.z, textstate)); SelectProfessionButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 18, this.f_97736_ + 46, 90, 20).m_253136_();
/*  88 */     guistate.put("button:button_curse_user", this.button_curse_user);
/*  89 */     m_142416_((GuiEventListener)this.button_curse_user);
/*  90 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  95 */       .button_jujutsu_sorcerer = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_profession.button_jujutsu_sorcerer"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectProfessionButtonMessage(1, this.x, this.y, this.z, textstate)); SelectProfessionButtonMessage.handleButtonAction(this.entity, 1, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 18, this.f_97736_ + 24, 90, 20).m_253136_();
/*  96 */     guistate.put("button:button_jujutsu_sorcerer", this.button_jujutsu_sorcerer);
/*  97 */     m_142416_((GuiEventListener)this.button_jujutsu_sorcerer);
/*  98 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 103 */       .button_cursed_spirit = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_profession.button_cursed_spirit"), e -> { if (ProfessionLogicProcedure.execute((Entity)this.entity)) { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectProfessionButtonMessage(2, this.x, this.y, this.z, textstate)); SelectProfessionButtonMessage.handleButtonAction(this.entity, 2, this.x, this.y, this.z, textstate); }  }).m_252987_(this.f_97735_ + 18, this.f_97736_ + 69, 90, 20).build(builder -> new Button(builder)
/*     */         {
/*     */           public void m_88315_(GuiGraphics guiGraphics, int gx, int gy, float ticks) {
/* 106 */             if (ProfessionLogicProcedure.execute((Entity)SelectProfessionScreen.this.entity))
/* 107 */               super.m_88315_(guiGraphics, gx, gy, ticks); 
/*     */           }
/*     */         });
/* 110 */     guistate.put("button:button_cursed_spirit", this.button_cursed_spirit);
/* 111 */     m_142416_((GuiEventListener)this.button_cursed_spirit);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\gui\SelectProfessionScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */