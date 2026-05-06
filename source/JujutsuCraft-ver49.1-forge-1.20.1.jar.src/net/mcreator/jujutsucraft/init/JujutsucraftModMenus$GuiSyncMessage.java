/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraftforge.network.NetworkEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GuiSyncMessage
/*    */ {
/*    */   private final String textboxid;
/*    */   private final String data;
/*    */   
/*    */   public GuiSyncMessage(FriendlyByteBuf buffer) {
/* 51 */     this.textboxid = buffer.m_130238_().getString();
/* 52 */     this.data = buffer.m_130238_().getString();
/*    */   }
/*    */   
/*    */   public GuiSyncMessage(String textboxid, String data) {
/* 56 */     this.textboxid = textboxid;
/* 57 */     this.data = data;
/*    */   }
/*    */   
/*    */   public static void buffer(GuiSyncMessage message, FriendlyByteBuf buffer) {
/* 61 */     buffer.m_130083_((Component)Component.m_237113_(message.textboxid));
/* 62 */     buffer.m_130083_((Component)Component.m_237113_(message.data));
/*    */   }
/*    */   
/*    */   public static void handleData(GuiSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 66 */     NetworkEvent.Context context = contextSupplier.get();
/* 67 */     context.enqueueWork(() -> {
/*    */           if (!context.getDirection().getReceptionSide().isServer()) {
/*    */             JujutsucraftModScreens.handleTextBoxMessage(message);
/*    */           }
/*    */         });
/* 72 */     context.setPacketHandled(true);
/*    */   }
/*    */   
/*    */   String editbox() {
/* 76 */     return this.textboxid;
/*    */   }
/*    */   
/*    */   String value() {
/* 80 */     return this.data;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModMenus$GuiSyncMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */