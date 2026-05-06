/*     */ package net.mcreator.jujutsucraft.network;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.procedures.PageUndoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectCrystalCurseProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectRozetsuProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectSmallpoxDeityProcedure;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectTechnique2Menu;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ 
/*     */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*     */ public class SelectTechnique2ButtonMessage {
/*     */   private final int buttonID;
/*     */   private final int x;
/*     */   
/*     */   public SelectTechnique2ButtonMessage(FriendlyByteBuf buffer) {
/*  32 */     this.buttonID = buffer.readInt();
/*  33 */     this.x = buffer.readInt();
/*  34 */     this.y = buffer.readInt();
/*  35 */     this.z = buffer.readInt();
/*  36 */     this.textstate = readTextState(buffer);
/*     */   }
/*     */   private final int y; private final int z; private HashMap<String, String> textstate;
/*     */   public SelectTechnique2ButtonMessage(int buttonID, int x, int y, int z, HashMap<String, String> textstate) {
/*  40 */     this.buttonID = buttonID;
/*  41 */     this.x = x;
/*  42 */     this.y = y;
/*  43 */     this.z = z;
/*  44 */     this.textstate = textstate;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void buffer(SelectTechnique2ButtonMessage message, FriendlyByteBuf buffer) {
/*  49 */     buffer.writeInt(message.buttonID);
/*  50 */     buffer.writeInt(message.x);
/*  51 */     buffer.writeInt(message.y);
/*  52 */     buffer.writeInt(message.z);
/*  53 */     writeTextState(message.textstate, buffer);
/*     */   }
/*     */   
/*     */   public static void handler(SelectTechnique2ButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/*  57 */     NetworkEvent.Context context = contextSupplier.get();
/*  58 */     context.enqueueWork(() -> {
/*     */           ServerPlayer serverPlayer = context.getSender();
/*     */           int buttonID = message.buttonID;
/*     */           int x = message.x;
/*     */           int y = message.y;
/*     */           int z = message.z;
/*     */           HashMap<String, String> textstate = message.textstate;
/*     */           handleButtonAction((Player)serverPlayer, buttonID, x, y, z, textstate);
/*     */         });
/*  67 */     context.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z, HashMap<String, String> textstate) {
/*  71 */     Level world = entity.m_9236_();
/*  72 */     HashMap<String, String> guistate = SelectTechnique2Menu.guistate;
/*  73 */     for (Map.Entry<String, String> entry : textstate.entrySet()) {
/*  74 */       String key = entry.getKey();
/*  75 */       String value = entry.getValue();
/*  76 */       guistate.put(key, value);
/*     */     } 
/*     */     
/*  79 */     if (!world.m_46805_(new BlockPos(x, y, z)))
/*     */       return; 
/*  81 */     if (buttonID == 0)
/*     */     {
/*  83 */       SelectSmallpoxDeityProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/*  85 */     if (buttonID == 1)
/*     */     {
/*  87 */       SelectRozetsuProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/*  89 */     if (buttonID == 2)
/*     */     {
/*  91 */       PageUndoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/*  93 */     if (buttonID == 3)
/*     */     {
/*  95 */       SelectCrystalCurseProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void registerMessage(FMLCommonSetupEvent event) {
/* 101 */     JujutsucraftMod.addNetworkMessage(SelectTechnique2ButtonMessage.class, SelectTechnique2ButtonMessage::buffer, SelectTechnique2ButtonMessage::new, SelectTechnique2ButtonMessage::handler);
/*     */   }
/*     */   
/*     */   public static void writeTextState(HashMap<String, String> map, FriendlyByteBuf buffer) {
/* 105 */     buffer.writeInt(map.size());
/* 106 */     for (Map.Entry<String, String> entry : map.entrySet()) {
/* 107 */       buffer.m_130083_((Component)Component.m_237113_(entry.getKey()));
/* 108 */       buffer.m_130083_((Component)Component.m_237113_(entry.getValue()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static HashMap<String, String> readTextState(FriendlyByteBuf buffer) {
/* 113 */     int size = buffer.readInt();
/* 114 */     HashMap<String, String> map = new HashMap<>();
/* 115 */     for (int i = 0; i < size; i++) {
/* 116 */       String key = buffer.m_130238_().getString();
/* 117 */       String value = buffer.m_130238_().getString();
/* 118 */       map.put(key, value);
/*     */     } 
/* 120 */     return map;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\SelectTechnique2ButtonMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */