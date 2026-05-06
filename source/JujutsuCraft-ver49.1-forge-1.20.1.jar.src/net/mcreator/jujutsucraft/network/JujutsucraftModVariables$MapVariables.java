/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MapVariables
/*     */   extends SavedData
/*     */ {
/*     */   public static final String DATA_NAME = "jujutsucraft_mapvars";
/*     */   public boolean BlastGame = false;
/* 187 */   public double DomainExpansionRadius = 22.0D;
/* 188 */   public double STRONGEST_PLAYER = 0.0D;
/* 189 */   public double BlastGameDistance = 0.0D;
/* 190 */   public double BlastGameXCenter = 0.0D;
/* 191 */   public double BlastGameYCenter = 0.0D;
/* 192 */   public double BlastGameZCenter = 0.0D;
/*     */   public boolean config_doVanillaMobSpawning = false;
/*     */   
/*     */   public static MapVariables load(CompoundTag tag) {
/* 196 */     MapVariables data = new MapVariables();
/* 197 */     data.read(tag);
/* 198 */     return data;
/*     */   }
/*     */   
/*     */   public void read(CompoundTag nbt) {
/* 202 */     if (nbt == null) {
/* 203 */       nbt = m_7176_(new CompoundTag());
/*     */     }
/* 205 */     this.BlastGame = nbt.m_128471_("BlastGame");
/* 206 */     this.DomainExpansionRadius = nbt.m_128459_("DomainExpansionRadius");
/* 207 */     this.STRONGEST_PLAYER = nbt.m_128459_("STRONGEST_PLAYER");
/* 208 */     this.BlastGameDistance = nbt.m_128459_("BlastGameDistance");
/* 209 */     this.BlastGameXCenter = nbt.m_128459_("BlastGameXCenter");
/* 210 */     this.BlastGameYCenter = nbt.m_128459_("BlastGameYCenter");
/* 211 */     this.BlastGameZCenter = nbt.m_128459_("BlastGameZCenter");
/* 212 */     this.config_doVanillaMobSpawning = nbt.m_128471_("config_doVanillaMobSpawning");
/*     */   }
/*     */ 
/*     */   
/*     */   public CompoundTag m_7176_(CompoundTag nbt) {
/* 217 */     nbt.m_128379_("BlastGame", this.BlastGame);
/* 218 */     nbt.m_128347_("DomainExpansionRadius", this.DomainExpansionRadius);
/* 219 */     nbt.m_128347_("STRONGEST_PLAYER", this.STRONGEST_PLAYER);
/* 220 */     nbt.m_128347_("BlastGameDistance", this.BlastGameDistance);
/* 221 */     nbt.m_128347_("BlastGameXCenter", this.BlastGameXCenter);
/* 222 */     nbt.m_128347_("BlastGameYCenter", this.BlastGameYCenter);
/* 223 */     nbt.m_128347_("BlastGameZCenter", this.BlastGameZCenter);
/* 224 */     nbt.m_128379_("config_doVanillaMobSpawning", this.config_doVanillaMobSpawning);
/* 225 */     return nbt;
/*     */   }
/*     */   
/*     */   public void syncData(LevelAccessor world) {
/* 229 */     m_77762_();
/* 230 */     if (world instanceof Level && !world.m_5776_())
/* 231 */       JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new JujutsucraftModVariables.SavedDataSyncMessage(0, this)); 
/*     */   }
/*     */   
/* 234 */   static MapVariables clientSide = new MapVariables();
/*     */   
/*     */   public static MapVariables get(LevelAccessor world) {
/* 237 */     if (world instanceof ServerLevelAccessor) { ServerLevelAccessor serverLevelAcc = (ServerLevelAccessor)world;
/* 238 */       return (MapVariables)serverLevelAcc.m_6018_().m_7654_().m_129880_(Level.f_46428_).m_8895_().m_164861_(e -> load(e), MapVariables::new, "jujutsucraft_mapvars"); }
/*     */     
/* 240 */     return clientSide;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables$MapVariables.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */