/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.procedures.ProfessionCurseUserProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.ProfessionCursedSpiritProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.ProfessionSorcererProcedure;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectProfessionMenu;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ 
/*     */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*     */ public class SelectProfessionButtonMessage {
/*     */   private final int buttonID;
/*     */   private final int x;
/*     */   
/*     */   public SelectProfessionButtonMessage(FriendlyByteBuf buffer) {
/*  31 */     this.buttonID = buffer.readInt();
/*  32 */     this.x = buffer.readInt();
/*  33 */     this.y = buffer.readInt();
/*  34 */     this.z = buffer.readInt();
/*  35 */     this.textstate = readTextState(buffer);
/*     */   }
/*     */   private final int y; private final int z; private HashMap<String, String> textstate;
/*     */   public SelectProfessionButtonMessage(int buttonID, int x, int y, int z, HashMap<String, String> textstate) {
/*  39 */     this.buttonID = buttonID;
/*  40 */     this.x = x;
/*  41 */     this.y = y;
/*  42 */     this.z = z;
/*  43 */     this.textstate = textstate;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void buffer(SelectProfessionButtonMessage message, FriendlyByteBuf buffer) {
/*  48 */     buffer.writeInt(message.buttonID);
/*  49 */     buffer.writeInt(message.x);
/*  50 */     buffer.writeInt(message.y);
/*  51 */     buffer.writeInt(message.z);
/*  52 */     writeTextState(message.textstate, buffer);
/*     */   }
/*     */   
/*     */   public static void handler(SelectProfessionButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/*  56 */     NetworkEvent.Context context = contextSupplier.get();
/*  57 */     context.enqueueWork(() -> {
/*     */           ServerPlayer serverPlayer = context.getSender();
/*     */           int buttonID = message.buttonID;
/*     */           int x = message.x;
/*     */           int y = message.y;
/*     */           int z = message.z;
/*     */           HashMap<String, String> textstate = message.textstate;
/*     */           handleButtonAction((Player)serverPlayer, buttonID, x, y, z, textstate);
/*     */         });
/*  66 */     context.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z, HashMap<String, String> textstate) {
/*  70 */     Level world = entity.m_9236_();
/*  71 */     HashMap<String, String> guistate = SelectProfessionMenu.guistate;
/*  72 */     for (Map.Entry<String, String> entry : textstate.entrySet()) {
/*  73 */       String key = entry.getKey();
/*  74 */       String value = entry.getValue();
/*  75 */       guistate.put(key, value);
/*     */     } 
/*     */     
/*  78 */     if (!world.m_46805_(new BlockPos(x, y, z)))
/*     */       return; 
/*  80 */     if (buttonID == 0)
/*     */     {
/*  82 */       ProfessionCurseUserProcedure.execute((Entity)entity);
/*     */     }
/*  84 */     if (buttonID == 1)
/*     */     {
/*  86 */       ProfessionSorcererProcedure.execute((Entity)entity);
/*     */     }
/*  88 */     if (buttonID == 2)
/*     */     {
/*  90 */       ProfessionCursedSpiritProcedure.execute((Entity)entity);
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void registerMessage(FMLCommonSetupEvent event) {
/*  96 */     JujutsucraftMod.addNetworkMessage(SelectProfessionButtonMessage.class, SelectProfessionButtonMessage::buffer, SelectProfessionButtonMessage::new, SelectProfessionButtonMessage::handler);
/*     */   }
/*     */   
/*     */   public static void writeTextState(HashMap<String, String> map, FriendlyByteBuf buffer) {
/* 100 */     buffer.writeInt(map.size());
/* 101 */     for (Map.Entry<String, String> entry : map.entrySet()) {
/* 102 */       buffer.m_130083_((Component)Component.m_237113_(entry.getKey()));
/* 103 */       buffer.m_130083_((Component)Component.m_237113_(entry.getValue()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static HashMap<String, String> readTextState(FriendlyByteBuf buffer) {
/* 108 */     int size = buffer.readInt();
/* 109 */     HashMap<String, String> map = new HashMap<>();
/* 110 */     for (int i = 0; i < size; i++) {
/* 111 */       String key = buffer.m_130238_().getString();
/* 112 */       String value = buffer.m_130238_().getString();
/* 113 */       map.put(key, value);
/*     */     } 
/* 115 */     return map;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\SelectProfessionButtonMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */