/*     */ package net.mcreator.jujutsucraft.client.gui;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import java.util.HashMap;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModScreens;
/*     */ import net.mcreator.jujutsucraft.network.SelectTechniqueButtonMessage;
/*     */ import net.mcreator.jujutsucraft.procedures.ButtonMakiProcedure;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectTechniqueMenu;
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
/*     */ public class SelectTechniqueScreen extends AbstractContainerScreen<SelectTechniqueMenu> implements JujutsucraftModScreens.WidgetScreen {
/*  23 */   private static final HashMap<String, Object> guistate = SelectTechniqueMenu.guistate; private final Level world; private final int x;
/*     */   private final int y;
/*     */   private final int z;
/*     */   private final Player entity;
/*  27 */   private static final HashMap<String, String> textstate = new HashMap<>();
/*     */   Button button_random1;
/*     */   Button button_gojo1;
/*     */   Button button_megumi_fushiguro1;
/*     */   Button button_maki_zenin1;
/*     */   Button button_sukuna1;
/*     */   Button button_inumaki1;
/*     */   Button button_okkotsu1;
/*     */   Button button_jogo1;
/*     */   Button button_kashimo1;
/*     */   Button button_dagon1;
/*     */   Button button_tsukumo1;
/*     */   Button button_choso1;
/*     */   Button button_mei_mei1;
/*     */   Button button_ishigori1;
/*     */   Button button_nanami1;
/*     */   Button button_hanami1;
/*     */   Button button_mahito1;
/*     */   Button button_mahoraga1;
/*     */   Button button_nonsorcerer1;
/*     */   Button button_takaba1;
/*     */   Button button_geto1;
/*     */   Button button_naoya1;
/*     */   Button button_todo1;
/*     */   Button button_itadori1;
/*     */   Button button_jinichi1;
/*     */   Button button_0123456789;
/*     */   Button button_uraume1234;
/*     */   Button button_ogi1234566;
/*     */   Button button_higuruma01;
/*     */   Button button_angel01234;
/*     */   Button button_hakari0000;
/*     */   Button button_miguel0124;
/*     */   Button button_kusakabe00;
/*     */   Button button_chojuro000;
/*     */   Button button_yaga000000;
/*     */   Button button_kugisaki00;
/*     */   Button button_junpei0000;
/*     */   Button button_nishimiya0;
/*     */   Button button_dhruv00000;
/*     */   Button button_yorozu0000;
/*     */   Button button_uro0000000;
/*     */   Button button_ino0000000;
/*     */   Button button_kaori00000;
/*     */   Button button_reggie_star;
/*     */   Button button_iori_hazenoki;
/*     */   Button button_ranta_zenin;
/*     */   Button button_empty;
/*     */   
/*     */   public SelectTechniqueScreen(SelectTechniqueMenu container, Inventory inventory, Component text) {
/*  77 */     super((AbstractContainerMenu)container, inventory, text);
/*  78 */     this.world = container.world;
/*  79 */     this.x = container.x;
/*  80 */     this.y = container.y;
/*  81 */     this.z = container.z;
/*  82 */     this.entity = container.entity;
/*  83 */     this.f_97726_ = 419;
/*  84 */     this.f_97727_ = 246;
/*     */   }
/*     */   
/*  87 */   private static final ResourceLocation texture = new ResourceLocation("jujutsucraft:textures/screens/select_technique.png");
/*     */ 
/*     */   
/*     */   public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
/*  91 */     m_280273_(guiGraphics);
/*  92 */     super.m_88315_(guiGraphics, mouseX, mouseY, partialTicks);
/*  93 */     m_280072_(guiGraphics, mouseX, mouseY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
/*  98 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  99 */     RenderSystem.enableBlend();
/* 100 */     RenderSystem.defaultBlendFunc();
/* 101 */     guiGraphics.m_280163_(texture, this.f_97735_, this.f_97736_, 0.0F, 0.0F, this.f_97726_, this.f_97727_, this.f_97726_, this.f_97727_);
/* 102 */     RenderSystem.disableBlend();
/*     */   }
/*     */   
/*     */   public HashMap<String, Object> getWidgets() {
/* 106 */     return guistate;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7933_(int key, int b, int c) {
/* 111 */     if (key == 256) {
/* 112 */       this.f_96541_.f_91074_.m_6915_();
/* 113 */       return true;
/*     */     } 
/* 115 */     return super.m_7933_(key, b, c);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_280003_(GuiGraphics guiGraphics, int mouseX, int mouseY) {
/* 120 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_other"), 11, 11, -12829636, false);
/* 121 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_jujutsu_sorcerer"), 110, 11, -12829636, false);
/* 122 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_sorcerer"), 191, 11, -12829636, false);
/* 123 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_culling_game"), 254, 11, -12829636, false);
/* 124 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_cursed_spirits_curse_users"), 335, 2, -12829636, false);
/* 125 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_curse_users"), 335, 11, -12829636, false);
/* 126 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_jujutsu"), 173, 2, -12829636, false);
/* 127 */     guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_("gui.jujutsucraft.select_technique.label_jujutsu1"), 92, 2, -12829636, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7856_() {
/* 132 */     super.m_7856_();
/* 133 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 138 */       .button_random1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_random1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(0, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 20, 77, 20).m_253136_();
/* 139 */     guistate.put("button:button_random1", this.button_random1);
/* 140 */     m_142416_((GuiEventListener)this.button_random1);
/* 141 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 146 */       .button_gojo1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_gojo1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(1, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 1, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 20, 77, 20).m_253136_();
/* 147 */     guistate.put("button:button_gojo1", this.button_gojo1);
/* 148 */     m_142416_((GuiEventListener)this.button_gojo1);
/* 149 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 154 */       .button_megumi_fushiguro1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_megumi_fushiguro1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(2, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 2, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 65, 77, 20).m_253136_();
/* 155 */     guistate.put("button:button_megumi_fushiguro1", this.button_megumi_fushiguro1);
/* 156 */     m_142416_((GuiEventListener)this.button_megumi_fushiguro1);
/* 157 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 162 */       .button_maki_zenin1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_maki_zenin1"), e -> { if (ButtonMakiProcedure.execute((Entity)this.entity)) { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(3, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 3, this.x, this.y, this.z, textstate); }  }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 133, 77, 20).build(builder -> new Button(builder)
/*     */         {
/*     */           public void m_88315_(GuiGraphics guiGraphics, int gx, int gy, float ticks) {
/* 165 */             if (ButtonMakiProcedure.execute((Entity)SelectTechniqueScreen.this.entity))
/* 166 */               super.m_88315_(guiGraphics, gx, gy, ticks); 
/*     */           }
/*     */         });
/* 169 */     guistate.put("button:button_maki_zenin1", this.button_maki_zenin1);
/* 170 */     m_142416_((GuiEventListener)this.button_maki_zenin1);
/* 171 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 176 */       .button_sukuna1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_sukuna1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(4, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 4, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 20, 77, 20).m_253136_();
/* 177 */     guistate.put("button:button_sukuna1", this.button_sukuna1);
/* 178 */     m_142416_((GuiEventListener)this.button_sukuna1);
/* 179 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 184 */       .button_inumaki1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_inumaki1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(5, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 5, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 110, 77, 20).m_253136_();
/* 185 */     guistate.put("button:button_inumaki1", this.button_inumaki1);
/* 186 */     m_142416_((GuiEventListener)this.button_inumaki1);
/* 187 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 192 */       .button_okkotsu1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_okkotsu1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(6, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 6, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 155, 77, 20).m_253136_();
/* 193 */     guistate.put("button:button_okkotsu1", this.button_okkotsu1);
/* 194 */     m_142416_((GuiEventListener)this.button_okkotsu1);
/* 195 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 200 */       .button_jogo1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_jogo1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(7, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 7, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 133, 77, 20).m_253136_();
/* 201 */     guistate.put("button:button_jogo1", this.button_jogo1);
/* 202 */     m_142416_((GuiEventListener)this.button_jogo1);
/* 203 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 208 */       .button_kashimo1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_kashimo1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(8, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 8, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 110, 77, 20).m_253136_();
/* 209 */     guistate.put("button:button_kashimo1", this.button_kashimo1);
/* 210 */     m_142416_((GuiEventListener)this.button_kashimo1);
/* 211 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 216 */       .button_dagon1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_dagon1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(9, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 9, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 110, 77, 20).m_253136_();
/* 217 */     guistate.put("button:button_dagon1", this.button_dagon1);
/* 218 */     m_142416_((GuiEventListener)this.button_dagon1);
/* 219 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 224 */       .button_tsukumo1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_tsukumo1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(10, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 10, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 110, 77, 20).m_253136_();
/* 225 */     guistate.put("button:button_tsukumo1", this.button_tsukumo1);
/* 226 */     m_142416_((GuiEventListener)this.button_tsukumo1);
/* 227 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 232 */       .button_choso1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_choso1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(11, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 11, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 110, 77, 20).m_253136_();
/* 233 */     guistate.put("button:button_choso1", this.button_choso1);
/* 234 */     m_142416_((GuiEventListener)this.button_choso1);
/* 235 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 240 */       .button_mei_mei1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_mei_mei1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(12, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 12, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 65, 77, 20).m_253136_();
/* 241 */     guistate.put("button:button_mei_mei1", this.button_mei_mei1);
/* 242 */     m_142416_((GuiEventListener)this.button_mei_mei1);
/* 243 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 248 */       .button_ishigori1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_ishigori1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(13, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 13, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 200, 77, 20).m_253136_();
/* 249 */     guistate.put("button:button_ishigori1", this.button_ishigori1);
/* 250 */     m_142416_((GuiEventListener)this.button_ishigori1);
/* 251 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 256 */       .button_nanami1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_nanami1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(14, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 14, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 20, 77, 20).m_253136_();
/* 257 */     guistate.put("button:button_nanami1", this.button_nanami1);
/* 258 */     m_142416_((GuiEventListener)this.button_nanami1);
/* 259 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 264 */       .button_hanami1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_hanami1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(15, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 15, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 88, 77, 20).m_253136_();
/* 265 */     guistate.put("button:button_hanami1", this.button_hanami1);
/* 266 */     m_142416_((GuiEventListener)this.button_hanami1);
/* 267 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 272 */       .button_mahito1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_mahito1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(16, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 16, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 155, 77, 20).m_253136_();
/* 273 */     guistate.put("button:button_mahito1", this.button_mahito1);
/* 274 */     m_142416_((GuiEventListener)this.button_mahito1);
/* 275 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 280 */       .button_mahoraga1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_mahoraga1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(17, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 17, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 133, 77, 20).m_253136_();
/* 281 */     guistate.put("button:button_mahoraga1", this.button_mahoraga1);
/* 282 */     m_142416_((GuiEventListener)this.button_mahoraga1);
/* 283 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 288 */       .button_nonsorcerer1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_nonsorcerer1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(18, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 18, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 43, 77, 20).m_253136_();
/* 289 */     guistate.put("button:button_nonsorcerer1", this.button_nonsorcerer1);
/* 290 */     m_142416_((GuiEventListener)this.button_nonsorcerer1);
/* 291 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 296 */       .button_takaba1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_takaba1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(19, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 19, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 20, 77, 20).m_253136_();
/* 297 */     guistate.put("button:button_takaba1", this.button_takaba1);
/* 298 */     m_142416_((GuiEventListener)this.button_takaba1);
/* 299 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 304 */       .button_geto1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_geto1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(20, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 20, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 65, 77, 20).m_253136_();
/* 305 */     guistate.put("button:button_geto1", this.button_geto1);
/* 306 */     m_142416_((GuiEventListener)this.button_geto1);
/* 307 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 312 */       .button_naoya1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_naoya1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(21, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 21, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 223, 77, 20).m_253136_();
/* 313 */     guistate.put("button:button_naoya1", this.button_naoya1);
/* 314 */     m_142416_((GuiEventListener)this.button_naoya1);
/* 315 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 320 */       .button_todo1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_todo1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(22, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 22, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 223, 77, 20).m_253136_();
/* 321 */     guistate.put("button:button_todo1", this.button_todo1);
/* 322 */     m_142416_((GuiEventListener)this.button_todo1);
/* 323 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 328 */       .button_itadori1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_itadori1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(23, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 23, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 43, 77, 20).m_253136_();
/* 329 */     guistate.put("button:button_itadori1", this.button_itadori1);
/* 330 */     m_142416_((GuiEventListener)this.button_itadori1);
/* 331 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 336 */       .button_jinichi1 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_jinichi1"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(24, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 24, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 200, 77, 20).m_253136_();
/* 337 */     guistate.put("button:button_jinichi1", this.button_jinichi1);
/* 338 */     m_142416_((GuiEventListener)this.button_jinichi1);
/* 339 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 344 */       .button_0123456789 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_0123456789"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(25, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 25, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 155, 77, 20).m_253136_();
/* 345 */     guistate.put("button:button_0123456789", this.button_0123456789);
/* 346 */     m_142416_((GuiEventListener)this.button_0123456789);
/* 347 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 352 */       .button_uraume1234 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_uraume1234"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(26, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 26, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 335, this.f_97736_ + 43, 77, 20).m_253136_();
/* 353 */     guistate.put("button:button_uraume1234", this.button_uraume1234);
/* 354 */     m_142416_((GuiEventListener)this.button_uraume1234);
/* 355 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 360 */       .button_ogi1234566 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_ogi1234566"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(27, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 27, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 178, 77, 20).m_253136_();
/* 361 */     guistate.put("button:button_ogi1234566", this.button_ogi1234566);
/* 362 */     m_142416_((GuiEventListener)this.button_ogi1234566);
/* 363 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 368 */       .button_higuruma01 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_higuruma01"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(28, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 28, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 88, 77, 20).m_253136_();
/* 369 */     guistate.put("button:button_higuruma01", this.button_higuruma01);
/* 370 */     m_142416_((GuiEventListener)this.button_higuruma01);
/* 371 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 376 */       .button_angel01234 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_angel01234"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(29, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 29, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 200, 77, 20).m_253136_();
/* 377 */     guistate.put("button:button_angel01234", this.button_angel01234);
/* 378 */     m_142416_((GuiEventListener)this.button_angel01234);
/* 379 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 384 */       .button_hakari0000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_hakari0000"), e -> { if (ButtonMakiProcedure.execute((Entity)this.entity)) { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(30, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 30, this.x, this.y, this.z, textstate); }  }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 178, 77, 20).build(builder -> new Button(builder)
/*     */         {
/*     */           public void m_88315_(GuiGraphics guiGraphics, int gx, int gy, float ticks) {
/* 387 */             if (ButtonMakiProcedure.execute((Entity)SelectTechniqueScreen.this.entity))
/* 388 */               super.m_88315_(guiGraphics, gx, gy, ticks); 
/*     */           }
/*     */         });
/* 391 */     guistate.put("button:button_hakari0000", this.button_hakari0000);
/* 392 */     m_142416_((GuiEventListener)this.button_hakari0000);
/* 393 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 398 */       .button_miguel0124 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_miguel0124"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(31, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 31, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 65, 77, 20).m_253136_();
/* 399 */     guistate.put("button:button_miguel0124", this.button_miguel0124);
/* 400 */     m_142416_((GuiEventListener)this.button_miguel0124);
/* 401 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 406 */       .button_kusakabe00 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_kusakabe00"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(32, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 32, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 88, 77, 20).m_253136_();
/* 407 */     guistate.put("button:button_kusakabe00", this.button_kusakabe00);
/* 408 */     m_142416_((GuiEventListener)this.button_kusakabe00);
/* 409 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 414 */       .button_chojuro000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_chojuro000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(33, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 33, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 155, 77, 20).m_253136_();
/* 415 */     guistate.put("button:button_chojuro000", this.button_chojuro000);
/* 416 */     m_142416_((GuiEventListener)this.button_chojuro000);
/* 417 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 422 */       .button_yaga000000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_yaga000000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(34, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 34, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 178, 77, 20).m_253136_();
/* 423 */     guistate.put("button:button_yaga000000", this.button_yaga000000);
/* 424 */     m_142416_((GuiEventListener)this.button_yaga000000);
/* 425 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 430 */       .button_kugisaki00 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_kugisaki00"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(35, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 35, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 88, 77, 20).m_253136_();
/* 431 */     guistate.put("button:button_kugisaki00", this.button_kugisaki00);
/* 432 */     m_142416_((GuiEventListener)this.button_kugisaki00);
/* 433 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 438 */       .button_junpei0000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_junpei0000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(36, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 36, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 88, 77, 20).m_253136_();
/* 439 */     guistate.put("button:button_junpei0000", this.button_junpei0000);
/* 440 */     m_142416_((GuiEventListener)this.button_junpei0000);
/* 441 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 446 */       .button_nishimiya0 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_nishimiya0"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(37, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 37, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 92, this.f_97736_ + 200, 77, 20).m_253136_();
/* 447 */     guistate.put("button:button_nishimiya0", this.button_nishimiya0);
/* 448 */     m_142416_((GuiEventListener)this.button_nishimiya0);
/* 449 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 454 */       .button_dhruv00000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_dhruv00000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(38, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 38, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 133, 77, 20).m_253136_();
/* 455 */     guistate.put("button:button_dhruv00000", this.button_dhruv00000);
/* 456 */     m_142416_((GuiEventListener)this.button_dhruv00000);
/* 457 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 462 */       .button_yorozu0000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_yorozu0000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(39, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 39, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 223, 77, 20).m_253136_();
/* 463 */     guistate.put("button:button_yorozu0000", this.button_yorozu0000);
/* 464 */     m_142416_((GuiEventListener)this.button_yorozu0000);
/* 465 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 470 */       .button_uro0000000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_uro0000000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(40, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 40, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 178, 77, 20).m_253136_();
/* 471 */     guistate.put("button:button_uro0000000", this.button_uro0000000);
/* 472 */     m_142416_((GuiEventListener)this.button_uro0000000);
/* 473 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 478 */       .button_ino0000000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_ino0000000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(41, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 41, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 43, 77, 20).m_253136_();
/* 479 */     guistate.put("button:button_ino0000000", this.button_ino0000000);
/* 480 */     m_142416_((GuiEventListener)this.button_ino0000000);
/* 481 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 486 */       .button_kaori00000 = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_kaori00000"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(42, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 42, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 11, this.f_97736_ + 155, 77, 20).m_253136_();
/* 487 */     guistate.put("button:button_kaori00000", this.button_kaori00000);
/* 488 */     m_142416_((GuiEventListener)this.button_kaori00000);
/* 489 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 494 */       .button_reggie_star = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_reggie_star"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(43, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 43, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 65, 77, 20).m_253136_();
/* 495 */     guistate.put("button:button_reggie_star", this.button_reggie_star);
/* 496 */     m_142416_((GuiEventListener)this.button_reggie_star);
/* 497 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 502 */       .button_iori_hazenoki = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_iori_hazenoki"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(44, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 44, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 254, this.f_97736_ + 43, 77, 20).m_253136_();
/* 503 */     guistate.put("button:button_iori_hazenoki", this.button_iori_hazenoki);
/* 504 */     m_142416_((GuiEventListener)this.button_iori_hazenoki);
/* 505 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 510 */       .button_ranta_zenin = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_ranta_zenin"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(45, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 45, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 173, this.f_97736_ + 133, 77, 20).m_253136_();
/* 511 */     guistate.put("button:button_ranta_zenin", this.button_ranta_zenin);
/* 512 */     m_142416_((GuiEventListener)this.button_ranta_zenin);
/* 513 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 518 */       .button_empty = Button.m_253074_((Component)Component.m_237115_("gui.jujutsucraft.select_technique.button_empty"), e -> { JujutsucraftMod.PACKET_HANDLER.sendToServer(new SelectTechniqueButtonMessage(46, this.x, this.y, this.z, textstate)); SelectTechniqueButtonMessage.handleButtonAction(this.entity, 46, this.x, this.y, this.z, textstate); }).m_252987_(this.f_97735_ + 394, this.f_97736_ + 223, 18, 20).m_253136_();
/* 519 */     guistate.put("button:button_empty", this.button_empty);
/* 520 */     m_142416_((GuiEventListener)this.button_empty);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\gui\SelectTechniqueScreen.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */