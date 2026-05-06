/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.gui.components.EditBox;
/*    */ import net.minecraft.client.gui.screens.MenuScreens;
/*    */ import net.minecraft.client.gui.screens.Screen;
/*    */ import net.minecraft.world.inventory.MenuType;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
/*    */ public class JujutsucraftModScreens
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void clientLoad(FMLClientSetupEvent event) {
/* 28 */     event.enqueueWork(() -> {
/*    */           MenuScreens.m_96206_((MenuType)JujutsucraftModMenus.SELECT_TECHNIQUE.get(), net.mcreator.jujutsucraft.client.gui.SelectTechniqueScreen::new);
/*    */           MenuScreens.m_96206_((MenuType)JujutsucraftModMenus.SELECT_PROFESSION.get(), net.mcreator.jujutsucraft.client.gui.SelectProfessionScreen::new);
/*    */           MenuScreens.m_96206_((MenuType)JujutsucraftModMenus.SELECT_TECHNIQUE_2.get(), net.mcreator.jujutsucraft.client.gui.SelectTechnique2Screen::new);
/*    */         });
/*    */   }
/*    */   
/*    */   static void handleTextBoxMessage(JujutsucraftModMenus.GuiSyncMessage message) {
/* 36 */     String editbox = message.editbox();
/* 37 */     String value = message.value();
/* 38 */     Screen currentScreen = (Minecraft.m_91087_()).f_91080_;
/* 39 */     if (currentScreen instanceof WidgetScreen) { WidgetScreen sc = (WidgetScreen)currentScreen;
/* 40 */       HashMap<String, Object> widgets = sc.getWidgets();
/* 41 */       Object obj = widgets.get("text:" + editbox);
/* 42 */       if (obj instanceof EditBox) { EditBox box = (EditBox)obj;
/* 43 */         box.m_94144_(value); }
/*    */        }
/*    */   
/*    */   }
/*    */   
/*    */   public static interface WidgetScreen {
/*    */     HashMap<String, Object> getWidgets();
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModScreens.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */