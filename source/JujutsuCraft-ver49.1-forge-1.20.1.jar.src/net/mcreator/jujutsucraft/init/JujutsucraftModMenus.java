/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.mcreator.jujutsucraft.world.inventory.SelectProfessionMenu;
/*    */ import net.mcreator.jujutsucraft.world.inventory.SelectTechnique2Menu;
/*    */ import net.mcreator.jujutsucraft.world.inventory.SelectTechniqueMenu;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.inventory.MenuType;
/*    */ import net.minecraftforge.common.extensions.IForgeMenuType;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*    */ import net.minecraftforge.network.IContainerFactory;
/*    */ import net.minecraftforge.network.NetworkEvent;
/*    */ import net.minecraftforge.network.PacketDistributor;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class JujutsucraftModMenus
/*    */ {
/* 33 */   public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, "jujutsucraft");
/* 34 */   public static final RegistryObject<MenuType<SelectTechniqueMenu>> SELECT_TECHNIQUE = REGISTRY.register("select_technique", () -> IForgeMenuType.create(SelectTechniqueMenu::new));
/* 35 */   public static final RegistryObject<MenuType<SelectProfessionMenu>> SELECT_PROFESSION = REGISTRY.register("select_profession", () -> IForgeMenuType.create(SelectProfessionMenu::new));
/* 36 */   public static final RegistryObject<MenuType<SelectTechnique2Menu>> SELECT_TECHNIQUE_2 = REGISTRY.register("select_technique_2", () -> IForgeMenuType.create(SelectTechnique2Menu::new));
/*    */   
/*    */   public static void setText(String boxname, String value, @Nullable ServerPlayer player) {
/* 39 */     if (player != null) {
/* 40 */       JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> player), new GuiSyncMessage(boxname, value));
/*    */     } else {
/* 42 */       JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new GuiSyncMessage(boxname, value));
/*    */     } 
/*    */   }
/*    */   
/*    */   public static class GuiSyncMessage {
/*    */     private final String textboxid;
/*    */     private final String data;
/*    */     
/*    */     public GuiSyncMessage(FriendlyByteBuf buffer) {
/* 51 */       this.textboxid = buffer.m_130238_().getString();
/* 52 */       this.data = buffer.m_130238_().getString();
/*    */     }
/*    */     
/*    */     public GuiSyncMessage(String textboxid, String data) {
/* 56 */       this.textboxid = textboxid;
/* 57 */       this.data = data;
/*    */     }
/*    */     
/*    */     public static void buffer(GuiSyncMessage message, FriendlyByteBuf buffer) {
/* 61 */       buffer.m_130083_((Component)Component.m_237113_(message.textboxid));
/* 62 */       buffer.m_130083_((Component)Component.m_237113_(message.data));
/*    */     }
/*    */     
/*    */     public static void handleData(GuiSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 66 */       NetworkEvent.Context context = contextSupplier.get();
/* 67 */       context.enqueueWork(() -> {
/*    */             if (!context.getDirection().getReceptionSide().isServer()) {
/*    */               JujutsucraftModScreens.handleTextBoxMessage(message);
/*    */             }
/*    */           });
/* 72 */       context.setPacketHandled(true);
/*    */     }
/*    */     
/*    */     String editbox() {
/* 76 */       return this.textboxid;
/*    */     }
/*    */     
/*    */     String value() {
/* 80 */       return this.data;
/*    */     }
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void init(FMLCommonSetupEvent event) {
/* 86 */     JujutsucraftMod.addNetworkMessage(GuiSyncMessage.class, GuiSyncMessage::buffer, GuiSyncMessage::new, GuiSyncMessage::handleData);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModMenus.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */