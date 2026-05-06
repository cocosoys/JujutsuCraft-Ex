/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.saveddata.SavedData;
/*     */ import net.minecraftforge.network.PacketDistributor;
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
/*     */ public class WorldVariables
/*     */   extends SavedData
/*     */ {
/*     */   public static final String DATA_NAME = "jujutsucraft_worldvars";
/*     */   
/*     */   public static WorldVariables load(CompoundTag tag) {
/* 154 */     WorldVariables data = new WorldVariables();
/* 155 */     data.read(tag);
/* 156 */     return data;
/*     */   }
/*     */ 
/*     */   
/*     */   public void read(CompoundTag nbt) {}
/*     */ 
/*     */   
/*     */   public CompoundTag m_7176_(CompoundTag nbt) {
/* 164 */     return nbt;
/*     */   }
/*     */   
/*     */   public void syncData(LevelAccessor world) {
/* 168 */     m_77762_();
/* 169 */     if (world instanceof Level) { Level level = (Level)world; if (!level.m_5776_()) {
/* 170 */         Objects.requireNonNull(level); JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(level::m_46472_), new JujutsucraftModVariables.SavedDataSyncMessage(1, this));
/*     */       }  }
/*     */   
/* 173 */   } static WorldVariables clientSide = new WorldVariables();
/*     */   
/*     */   public static WorldVariables get(LevelAccessor world) {
/* 176 */     if (world instanceof ServerLevel) { ServerLevel level = (ServerLevel)world;
/* 177 */       return (WorldVariables)level.m_8895_().m_164861_(e -> load(e), WorldVariables::new, "jujutsucraft_worldvars"); }
/*     */     
/* 179 */     return clientSide;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables$WorldVariables.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */