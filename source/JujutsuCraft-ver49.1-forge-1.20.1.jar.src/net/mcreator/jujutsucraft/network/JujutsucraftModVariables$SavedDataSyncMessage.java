/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraft.world.level.saveddata.SavedData;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SavedDataSyncMessage
/*     */ {
/*     */   private final int type;
/*     */   private SavedData data;
/*     */   
/*     */   public SavedDataSyncMessage(FriendlyByteBuf buffer) {
/* 250 */     this.type = buffer.readInt();
/* 251 */     CompoundTag nbt = buffer.m_130260_();
/* 252 */     if (nbt != null) {
/* 253 */       this.data = (this.type == 0) ? new JujutsucraftModVariables.MapVariables() : new JujutsucraftModVariables.WorldVariables();
/* 254 */       SavedData savedData = this.data; if (savedData instanceof JujutsucraftModVariables.MapVariables) { JujutsucraftModVariables.MapVariables mapVariables = (JujutsucraftModVariables.MapVariables)savedData;
/* 255 */         mapVariables.read(nbt); }
/* 256 */       else { savedData = this.data; if (savedData instanceof JujutsucraftModVariables.WorldVariables) { JujutsucraftModVariables.WorldVariables worldVariables = (JujutsucraftModVariables.WorldVariables)savedData;
/* 257 */           worldVariables.read(nbt); }
/*     */          }
/*     */     
/*     */     } 
/*     */   } public SavedDataSyncMessage(int type, SavedData data) {
/* 262 */     this.type = type;
/* 263 */     this.data = data;
/*     */   }
/*     */   
/*     */   public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
/* 267 */     buffer.writeInt(message.type);
/* 268 */     if (message.data != null)
/* 269 */       buffer.m_130079_(message.data.m_7176_(new CompoundTag())); 
/*     */   }
/*     */   
/*     */   public static void handler(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 273 */     NetworkEvent.Context context = contextSupplier.get();
/* 274 */     context.enqueueWork(() -> {
/*     */           if (!context.getDirection().getReceptionSide().isServer() && message.data != null)
/*     */             if (message.type == 0) {
/*     */               JujutsucraftModVariables.MapVariables.clientSide = (JujutsucraftModVariables.MapVariables)message.data;
/*     */             } else {
/*     */               JujutsucraftModVariables.WorldVariables.clientSide = (JujutsucraftModVariables.WorldVariables)message.data;
/*     */             }  
/*     */         });
/* 282 */     context.setPacketHandled(true);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables$SavedDataSyncMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */