/*     */ package net.mcreator.jujutsucraft.network;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.core.Direction;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.nbt.Tag;
/*     */ import net.minecraft.network.FriendlyByteBuf;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.ServerLevelAccessor;
/*     */ import net.minecraft.world.level.saveddata.SavedData;
/*     */ import net.minecraftforge.common.capabilities.Capability;
/*     */ import net.minecraftforge.common.capabilities.CapabilityManager;
/*     */ import net.minecraftforge.common.capabilities.CapabilityToken;
/*     */ import net.minecraftforge.common.capabilities.ICapabilityProvider;
/*     */ import net.minecraftforge.common.capabilities.ICapabilitySerializable;
/*     */ import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
/*     */ import net.minecraftforge.common.util.LazyOptional;
/*     */ import net.minecraftforge.event.AttachCapabilitiesEvent;
/*     */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*     */ import net.minecraftforge.network.NetworkEvent;
/*     */ import net.minecraftforge.network.PacketDistributor;
/*     */ 
/*     */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*     */ public class JujutsucraftModVariables
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void init(FMLCommonSetupEvent event) {
/*  43 */     JujutsucraftMod.addNetworkMessage(SavedDataSyncMessage.class, SavedDataSyncMessage::buffer, SavedDataSyncMessage::new, SavedDataSyncMessage::handler);
/*  44 */     JujutsucraftMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void init(RegisterCapabilitiesEvent event) {
/*  49 */     event.register(PlayerVariables.class);
/*     */   }
/*     */   
/*     */   @EventBusSubscriber
/*     */   public static class EventBusVariableHandlers {
/*     */     @SubscribeEvent
/*     */     public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
/*  56 */       if (!event.getEntity().m_9236_().m_5776_()) {
/*  57 */         for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/*  58 */           ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */         }
/*     */       }
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
/*  65 */       if (!event.getEntity().m_9236_().m_5776_()) {
/*  66 */         for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/*  67 */           ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */         }
/*     */       }
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
/*  74 */       if (!event.getEntity().m_9236_().m_5776_()) {
/*  75 */         for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/*  76 */           ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */         }
/*     */       }
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void clonePlayer(PlayerEvent.Clone event) {
/*  83 */       event.getOriginal().revive();
/*  84 */       JujutsucraftModVariables.PlayerVariables original = (JujutsucraftModVariables.PlayerVariables)event.getOriginal().getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*  85 */       JujutsucraftModVariables.PlayerVariables clone = (JujutsucraftModVariables.PlayerVariables)event.getEntity().getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*  86 */       clone.flag_sukuna = original.flag_sukuna;
/*  87 */       clone.FlagSixEyes = original.FlagSixEyes;
/*  88 */       clone.noChangeTechnique = original.noChangeTechnique;
/*  89 */       clone.PlayerFlag_A = original.PlayerFlag_A;
/*  90 */       clone.friend_num_keep = original.friend_num_keep;
/*  91 */       clone.PlayerCursePower = original.PlayerCursePower;
/*  92 */       clone.PlayerCursePowerFormer = original.PlayerCursePowerFormer;
/*  93 */       clone.PlayerCursePowerMAX = original.PlayerCursePowerMAX;
/*  94 */       clone.PlayerCurseTechnique = original.PlayerCurseTechnique;
/*  95 */       clone.PlayerCurseTechnique2 = original.PlayerCurseTechnique2;
/*  96 */       clone.PlayerExperience = original.PlayerExperience;
/*  97 */       clone.PlayerFame = original.PlayerFame;
/*  98 */       clone.PlayerLevel = original.PlayerLevel;
/*  99 */       clone.PlayerProfession = original.PlayerProfession;
/* 100 */       clone.PlayerSelectCurseTechnique = original.PlayerSelectCurseTechnique;
/* 101 */       clone.PlayerSelectCurseTechniqueCost = original.PlayerSelectCurseTechniqueCost;
/* 102 */       clone.PlayerSelectCurseTechniqueCostOrgin = original.PlayerSelectCurseTechniqueCostOrgin;
/* 103 */       clone.PlayerTechniqueUsedNumber = original.PlayerTechniqueUsedNumber;
/* 104 */       clone.OverlayCost = original.OverlayCost;
/* 105 */       clone.OverlayCursePower = original.OverlayCursePower;
/* 106 */       clone.PlayerSelectCurseTechniqueName = original.PlayerSelectCurseTechniqueName;
/* 107 */       clone.BodyItem = original.BodyItem;
/* 108 */       if (!event.isWasDeath()) {
/* 109 */         clone.flag_shift = original.flag_shift;
/* 110 */         clone.PassiveTechnique = original.PassiveTechnique;
/* 111 */         clone.PhysicalAttack = original.PhysicalAttack;
/* 112 */         clone.PlayerFlag_B = original.PlayerFlag_B;
/* 113 */         clone.SecondTechnique = original.SecondTechnique;
/* 114 */         clone.cnt_curse1 = original.cnt_curse1;
/* 115 */         clone.PlayerCharge = original.PlayerCharge;
/* 116 */         clone.PlayerCursePowerChange = original.PlayerCursePowerChange;
/* 117 */         clone.OVERLAY1 = original.OVERLAY1;
/* 118 */         clone.OVERLAY2 = original.OVERLAY2;
/* 119 */         clone.use_mainSkill = original.use_mainSkill;
/*     */       } 
/* 121 */       if (!event.getEntity().m_9236_().m_5776_()) {
/* 122 */         for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
/* 123 */           ((JujutsucraftModVariables.PlayerVariables)entityiterator.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).syncPlayerVariables(entityiterator);
/*     */         }
/*     */       }
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
/* 130 */       if (!event.getEntity().m_9236_().m_5776_()) {
/* 131 */         SavedData mapdata = JujutsucraftModVariables.MapVariables.get((LevelAccessor)event.getEntity().m_9236_());
/* 132 */         SavedData worlddata = JujutsucraftModVariables.WorldVariables.get((LevelAccessor)event.getEntity().m_9236_());
/* 133 */         if (mapdata != null)
/* 134 */           JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new JujutsucraftModVariables.SavedDataSyncMessage(0, mapdata)); 
/* 135 */         if (worlddata != null)
/* 136 */           JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new JujutsucraftModVariables.SavedDataSyncMessage(1, worlddata)); 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
/* 142 */       if (!event.getEntity().m_9236_().m_5776_()) {
/* 143 */         SavedData worlddata = JujutsucraftModVariables.WorldVariables.get((LevelAccessor)event.getEntity().m_9236_());
/* 144 */         if (worlddata != null)
/* 145 */           JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new JujutsucraftModVariables.SavedDataSyncMessage(1, worlddata)); 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static class WorldVariables extends SavedData {
/*     */     public static final String DATA_NAME = "jujutsucraft_worldvars";
/*     */     
/*     */     public static WorldVariables load(CompoundTag tag) {
/* 154 */       WorldVariables data = new WorldVariables();
/* 155 */       data.read(tag);
/* 156 */       return data;
/*     */     }
/*     */ 
/*     */     
/*     */     public void read(CompoundTag nbt) {}
/*     */ 
/*     */     
/*     */     public CompoundTag m_7176_(CompoundTag nbt) {
/* 164 */       return nbt;
/*     */     }
/*     */     
/*     */     public void syncData(LevelAccessor world) {
/* 168 */       m_77762_();
/* 169 */       if (world instanceof Level) { Level level = (Level)world; if (!level.m_5776_()) {
/* 170 */           Objects.requireNonNull(level); JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(level::m_46472_), new JujutsucraftModVariables.SavedDataSyncMessage(1, this));
/*     */         }  }
/*     */     
/* 173 */     } static WorldVariables clientSide = new WorldVariables();
/*     */     
/*     */     public static WorldVariables get(LevelAccessor world) {
/* 176 */       if (world instanceof ServerLevel) { ServerLevel level = (ServerLevel)world;
/* 177 */         return (WorldVariables)level.m_8895_().m_164861_(e -> load(e), WorldVariables::new, "jujutsucraft_worldvars"); }
/*     */       
/* 179 */       return clientSide;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class MapVariables
/*     */     extends SavedData {
/*     */     public static final String DATA_NAME = "jujutsucraft_mapvars";
/*     */     public boolean BlastGame = false;
/* 187 */     public double DomainExpansionRadius = 22.0D;
/* 188 */     public double STRONGEST_PLAYER = 0.0D;
/* 189 */     public double BlastGameDistance = 0.0D;
/* 190 */     public double BlastGameXCenter = 0.0D;
/* 191 */     public double BlastGameYCenter = 0.0D;
/* 192 */     public double BlastGameZCenter = 0.0D;
/*     */     public boolean config_doVanillaMobSpawning = false;
/*     */     
/*     */     public static MapVariables load(CompoundTag tag) {
/* 196 */       MapVariables data = new MapVariables();
/* 197 */       data.read(tag);
/* 198 */       return data;
/*     */     }
/*     */     
/*     */     public void read(CompoundTag nbt) {
/* 202 */       if (nbt == null) {
/* 203 */         nbt = m_7176_(new CompoundTag());
/*     */       }
/* 205 */       this.BlastGame = nbt.m_128471_("BlastGame");
/* 206 */       this.DomainExpansionRadius = nbt.m_128459_("DomainExpansionRadius");
/* 207 */       this.STRONGEST_PLAYER = nbt.m_128459_("STRONGEST_PLAYER");
/* 208 */       this.BlastGameDistance = nbt.m_128459_("BlastGameDistance");
/* 209 */       this.BlastGameXCenter = nbt.m_128459_("BlastGameXCenter");
/* 210 */       this.BlastGameYCenter = nbt.m_128459_("BlastGameYCenter");
/* 211 */       this.BlastGameZCenter = nbt.m_128459_("BlastGameZCenter");
/* 212 */       this.config_doVanillaMobSpawning = nbt.m_128471_("config_doVanillaMobSpawning");
/*     */     }
/*     */ 
/*     */     
/*     */     public CompoundTag m_7176_(CompoundTag nbt) {
/* 217 */       nbt.m_128379_("BlastGame", this.BlastGame);
/* 218 */       nbt.m_128347_("DomainExpansionRadius", this.DomainExpansionRadius);
/* 219 */       nbt.m_128347_("STRONGEST_PLAYER", this.STRONGEST_PLAYER);
/* 220 */       nbt.m_128347_("BlastGameDistance", this.BlastGameDistance);
/* 221 */       nbt.m_128347_("BlastGameXCenter", this.BlastGameXCenter);
/* 222 */       nbt.m_128347_("BlastGameYCenter", this.BlastGameYCenter);
/* 223 */       nbt.m_128347_("BlastGameZCenter", this.BlastGameZCenter);
/* 224 */       nbt.m_128379_("config_doVanillaMobSpawning", this.config_doVanillaMobSpawning);
/* 225 */       return nbt;
/*     */     }
/*     */     
/*     */     public void syncData(LevelAccessor world) {
/* 229 */       m_77762_();
/* 230 */       if (world instanceof Level && !world.m_5776_())
/* 231 */         JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new JujutsucraftModVariables.SavedDataSyncMessage(0, this)); 
/*     */     }
/*     */     
/* 234 */     static MapVariables clientSide = new MapVariables();
/*     */     
/*     */     public static MapVariables get(LevelAccessor world) {
/* 237 */       if (world instanceof ServerLevelAccessor) { ServerLevelAccessor serverLevelAcc = (ServerLevelAccessor)world;
/* 238 */         return (MapVariables)serverLevelAcc.m_6018_().m_7654_().m_129880_(Level.f_46428_).m_8895_().m_164861_(e -> load(e), MapVariables::new, "jujutsucraft_mapvars"); }
/*     */       
/* 240 */       return clientSide;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SavedDataSyncMessage
/*     */   {
/*     */     private final int type;
/*     */     private SavedData data;
/*     */     
/*     */     public SavedDataSyncMessage(FriendlyByteBuf buffer) {
/* 250 */       this.type = buffer.readInt();
/* 251 */       CompoundTag nbt = buffer.m_130260_();
/* 252 */       if (nbt != null) {
/* 253 */         this.data = (this.type == 0) ? new JujutsucraftModVariables.MapVariables() : new JujutsucraftModVariables.WorldVariables();
/* 254 */         SavedData savedData = this.data; if (savedData instanceof JujutsucraftModVariables.MapVariables) { JujutsucraftModVariables.MapVariables mapVariables = (JujutsucraftModVariables.MapVariables)savedData;
/* 255 */           mapVariables.read(nbt); }
/* 256 */         else { savedData = this.data; if (savedData instanceof JujutsucraftModVariables.WorldVariables) { JujutsucraftModVariables.WorldVariables worldVariables = (JujutsucraftModVariables.WorldVariables)savedData;
/* 257 */             worldVariables.read(nbt); }
/*     */            }
/*     */       
/*     */       } 
/*     */     } public SavedDataSyncMessage(int type, SavedData data) {
/* 262 */       this.type = type;
/* 263 */       this.data = data;
/*     */     }
/*     */     
/*     */     public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
/* 267 */       buffer.writeInt(message.type);
/* 268 */       if (message.data != null)
/* 269 */         buffer.m_130079_(message.data.m_7176_(new CompoundTag())); 
/*     */     }
/*     */     
/*     */     public static void handler(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 273 */       NetworkEvent.Context context = contextSupplier.get();
/* 274 */       context.enqueueWork(() -> {
/*     */             if (!context.getDirection().getReceptionSide().isServer() && message.data != null)
/*     */               if (message.type == 0) {
/*     */                 JujutsucraftModVariables.MapVariables.clientSide = (JujutsucraftModVariables.MapVariables)message.data;
/*     */               } else {
/*     */                 JujutsucraftModVariables.WorldVariables.clientSide = (JujutsucraftModVariables.WorldVariables)message.data;
/*     */               }  
/*     */           });
/* 282 */       context.setPacketHandled(true);
/*     */     }
/*     */   }
/*     */   
/* 286 */   public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get(new CapabilityToken<PlayerVariables>() {  }
/*     */     );
/*     */   
/*     */   @EventBusSubscriber
/*     */   private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
/*     */     @SubscribeEvent
/*     */     public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
/* 293 */       if (event.getObject() instanceof net.minecraft.world.entity.player.Player && !(event.getObject() instanceof net.minecraftforge.common.util.FakePlayer))
/* 294 */         event.addCapability(new ResourceLocation("jujutsucraft", "player_variables"), (ICapabilityProvider)new PlayerVariablesProvider()); 
/*     */     }
/*     */     
/* 297 */     private final JujutsucraftModVariables.PlayerVariables playerVariables = new JujutsucraftModVariables.PlayerVariables();
/* 298 */     private final LazyOptional<JujutsucraftModVariables.PlayerVariables> instance = LazyOptional.of(() -> this.playerVariables);
/*     */ 
/*     */     
/*     */     public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
/* 302 */       return (cap == JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY) ? this.instance.cast() : LazyOptional.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     public Tag serializeNBT() {
/* 307 */       return this.playerVariables.writeNBT();
/*     */     }
/*     */ 
/*     */     
/*     */     public void deserializeNBT(Tag nbt) {
/* 312 */       this.playerVariables.readNBT(nbt);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class PlayerVariables {
/*     */     public boolean flag_shift = false;
/*     */     public boolean flag_sukuna = false;
/*     */     public boolean FlagSixEyes = false;
/*     */     public boolean noChangeTechnique = false;
/*     */     public boolean PassiveTechnique = false;
/*     */     public boolean PhysicalAttack = false;
/*     */     public boolean PlayerFlag_A = false;
/*     */     public boolean PlayerFlag_B = false;
/*     */     public boolean SecondTechnique = false;
/* 326 */     public double cnt_curse1 = 0.0D;
/* 327 */     public double friend_num_keep = 0.0D;
/* 328 */     public double PlayerCharge = 0.0D;
/* 329 */     public double PlayerCursePower = 10.0D;
/* 330 */     public double PlayerCursePowerChange = 0.0D;
/* 331 */     public double PlayerCursePowerFormer = 10.0D;
/* 332 */     public double PlayerCursePowerMAX = 10.0D;
/* 333 */     public double PlayerCurseTechnique = 0.0D;
/* 334 */     public double PlayerCurseTechnique2 = 0.0D;
/* 335 */     public double PlayerExperience = 0.0D;
/* 336 */     public double PlayerFame = 0.0D;
/* 337 */     public double PlayerLevel = 1.0D;
/* 338 */     public double PlayerProfession = 0.0D;
/* 339 */     public double PlayerSelectCurseTechnique = 0.0D;
/* 340 */     public double PlayerSelectCurseTechniqueCost = 0.0D;
/* 341 */     public double PlayerSelectCurseTechniqueCostOrgin = 0.0D;
/* 342 */     public double PlayerTechniqueUsedNumber = 0.0D;
/* 343 */     public String OVERLAY1 = "";
/* 344 */     public String OVERLAY2 = "";
/* 345 */     public String OverlayCost = "Cost";
/* 346 */     public String OverlayCursePower = "Cursed Energy";
/* 347 */     public String PlayerSelectCurseTechniqueName = "";
/* 348 */     public ItemStack BodyItem = ItemStack.f_41583_;
/*     */     public boolean use_mainSkill = false;
/*     */     
/*     */     public void syncPlayerVariables(Entity entity) {
/* 352 */       if (entity instanceof ServerPlayer) { ServerPlayer serverPlayer = (ServerPlayer)entity;
/* 353 */         Objects.requireNonNull(entity.m_9236_()); JujutsucraftMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(entity.m_9236_()::m_46472_), new JujutsucraftModVariables.PlayerVariablesSyncMessage(this, entity.m_19879_())); }
/*     */     
/*     */     }
/*     */     public Tag writeNBT() {
/* 357 */       CompoundTag nbt = new CompoundTag();
/* 358 */       nbt.m_128379_("flag_shift", this.flag_shift);
/* 359 */       nbt.m_128379_("flag_sukuna", this.flag_sukuna);
/* 360 */       nbt.m_128379_("FlagSixEyes", this.FlagSixEyes);
/* 361 */       nbt.m_128379_("noChangeTechnique", this.noChangeTechnique);
/* 362 */       nbt.m_128379_("PassiveTechnique", this.PassiveTechnique);
/* 363 */       nbt.m_128379_("PhysicalAttack", this.PhysicalAttack);
/* 364 */       nbt.m_128379_("PlayerFlag_A", this.PlayerFlag_A);
/* 365 */       nbt.m_128379_("PlayerFlag_B", this.PlayerFlag_B);
/* 366 */       nbt.m_128379_("SecondTechnique", this.SecondTechnique);
/* 367 */       nbt.m_128347_("cnt_curse1", this.cnt_curse1);
/* 368 */       nbt.m_128347_("friend_num_keep", this.friend_num_keep);
/* 369 */       nbt.m_128347_("PlayerCharge", this.PlayerCharge);
/* 370 */       nbt.m_128347_("PlayerCursePower", this.PlayerCursePower);
/* 371 */       nbt.m_128347_("PlayerCursePowerChange", this.PlayerCursePowerChange);
/* 372 */       nbt.m_128347_("PlayerCursePowerFormer", this.PlayerCursePowerFormer);
/* 373 */       nbt.m_128347_("PlayerCursePowerMAX", this.PlayerCursePowerMAX);
/* 374 */       nbt.m_128347_("PlayerCurseTechnique", this.PlayerCurseTechnique);
/* 375 */       nbt.m_128347_("PlayerCurseTechnique2", this.PlayerCurseTechnique2);
/* 376 */       nbt.m_128347_("PlayerExperience", this.PlayerExperience);
/* 377 */       nbt.m_128347_("PlayerFame", this.PlayerFame);
/* 378 */       nbt.m_128347_("PlayerLevel", this.PlayerLevel);
/* 379 */       nbt.m_128347_("PlayerProfession", this.PlayerProfession);
/* 380 */       nbt.m_128347_("PlayerSelectCurseTechnique", this.PlayerSelectCurseTechnique);
/* 381 */       nbt.m_128347_("PlayerSelectCurseTechniqueCost", this.PlayerSelectCurseTechniqueCost);
/* 382 */       nbt.m_128347_("PlayerSelectCurseTechniqueCostOrgin", this.PlayerSelectCurseTechniqueCostOrgin);
/* 383 */       nbt.m_128347_("PlayerTechniqueUsedNumber", this.PlayerTechniqueUsedNumber);
/* 384 */       nbt.m_128359_("OVERLAY1", this.OVERLAY1);
/* 385 */       nbt.m_128359_("OVERLAY2", this.OVERLAY2);
/* 386 */       nbt.m_128359_("OverlayCost", this.OverlayCost);
/* 387 */       nbt.m_128359_("OverlayCursePower", this.OverlayCursePower);
/* 388 */       nbt.m_128359_("PlayerSelectCurseTechniqueName", this.PlayerSelectCurseTechniqueName);
/* 389 */       nbt.m_128365_("BodyItem", (Tag)this.BodyItem.m_41739_(new CompoundTag()));
/* 390 */       nbt.m_128379_("use_mainSkill", this.use_mainSkill);
/* 391 */       return (Tag)nbt;
/*     */     }
/*     */     
/*     */     public void readNBT(Tag tag) {
/* 395 */       if (tag == null) {
/* 396 */         tag = writeNBT();
/*     */       }
/* 398 */       CompoundTag nbt = (CompoundTag)tag;
/* 399 */       if (nbt == null) {
/* 400 */         nbt = (CompoundTag)writeNBT();
/*     */       }
/* 402 */       this.flag_shift = nbt.m_128471_("flag_shift");
/* 403 */       this.flag_sukuna = nbt.m_128471_("flag_sukuna");
/* 404 */       this.FlagSixEyes = nbt.m_128471_("FlagSixEyes");
/* 405 */       this.noChangeTechnique = nbt.m_128471_("noChangeTechnique");
/* 406 */       this.PassiveTechnique = nbt.m_128471_("PassiveTechnique");
/* 407 */       this.PhysicalAttack = nbt.m_128471_("PhysicalAttack");
/* 408 */       this.PlayerFlag_A = nbt.m_128471_("PlayerFlag_A");
/* 409 */       this.PlayerFlag_B = nbt.m_128471_("PlayerFlag_B");
/* 410 */       this.SecondTechnique = nbt.m_128471_("SecondTechnique");
/* 411 */       this.cnt_curse1 = nbt.m_128459_("cnt_curse1");
/* 412 */       this.friend_num_keep = nbt.m_128459_("friend_num_keep");
/* 413 */       this.PlayerCharge = nbt.m_128459_("PlayerCharge");
/* 414 */       this.PlayerCursePower = nbt.m_128459_("PlayerCursePower");
/* 415 */       this.PlayerCursePowerChange = nbt.m_128459_("PlayerCursePowerChange");
/* 416 */       this.PlayerCursePowerFormer = nbt.m_128459_("PlayerCursePowerFormer");
/* 417 */       this.PlayerCursePowerMAX = nbt.m_128459_("PlayerCursePowerMAX");
/* 418 */       this.PlayerCurseTechnique = nbt.m_128459_("PlayerCurseTechnique");
/* 419 */       this.PlayerCurseTechnique2 = nbt.m_128459_("PlayerCurseTechnique2");
/* 420 */       this.PlayerExperience = nbt.m_128459_("PlayerExperience");
/* 421 */       this.PlayerFame = nbt.m_128459_("PlayerFame");
/* 422 */       this.PlayerLevel = nbt.m_128459_("PlayerLevel");
/* 423 */       this.PlayerProfession = nbt.m_128459_("PlayerProfession");
/* 424 */       this.PlayerSelectCurseTechnique = nbt.m_128459_("PlayerSelectCurseTechnique");
/* 425 */       this.PlayerSelectCurseTechniqueCost = nbt.m_128459_("PlayerSelectCurseTechniqueCost");
/* 426 */       this.PlayerSelectCurseTechniqueCostOrgin = nbt.m_128459_("PlayerSelectCurseTechniqueCostOrgin");
/* 427 */       this.PlayerTechniqueUsedNumber = nbt.m_128459_("PlayerTechniqueUsedNumber");
/* 428 */       this.OVERLAY1 = nbt.m_128461_("OVERLAY1");
/* 429 */       this.OVERLAY2 = nbt.m_128461_("OVERLAY2");
/* 430 */       this.OverlayCost = nbt.m_128461_("OverlayCost");
/* 431 */       this.OverlayCursePower = nbt.m_128461_("OverlayCursePower");
/* 432 */       this.PlayerSelectCurseTechniqueName = nbt.m_128461_("PlayerSelectCurseTechniqueName");
/* 433 */       this.BodyItem = ItemStack.m_41712_(nbt.m_128469_("BodyItem"));
/* 434 */       this.use_mainSkill = nbt.m_128471_("use_mainSkill");
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void registerMessage(FMLCommonSetupEvent event) {
/* 440 */     JujutsucraftMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
/*     */   }
/*     */   
/*     */   public static class PlayerVariablesSyncMessage {
/*     */     private final int target;
/*     */     private final JujutsucraftModVariables.PlayerVariables data;
/*     */     
/*     */     public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
/* 448 */       this.data = new JujutsucraftModVariables.PlayerVariables();
/* 449 */       this.data.readNBT((Tag)buffer.m_130260_());
/* 450 */       this.target = buffer.readInt();
/*     */     }
/*     */     
/*     */     public PlayerVariablesSyncMessage(JujutsucraftModVariables.PlayerVariables data, int entityid) {
/* 454 */       this.data = data;
/* 455 */       this.target = entityid;
/*     */     }
/*     */     
/*     */     public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
/* 459 */       buffer.m_130079_((CompoundTag)message.data.writeNBT());
/* 460 */       buffer.writeInt(message.target);
/*     */     }
/*     */     
/*     */     public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 464 */       NetworkEvent.Context context = contextSupplier.get();
/* 465 */       context.enqueueWork(() -> {
/*     */             if (!context.getDirection().getReceptionSide().isServer()) {
/*     */               JujutsucraftModVariables.PlayerVariables variables = (JujutsucraftModVariables.PlayerVariables)(Minecraft.m_91087_()).f_91074_.m_9236_().m_6815_(message.target).getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/*     */               variables.flag_shift = message.data.flag_shift;
/*     */               variables.flag_sukuna = message.data.flag_sukuna;
/*     */               variables.FlagSixEyes = message.data.FlagSixEyes;
/*     */               variables.noChangeTechnique = message.data.noChangeTechnique;
/*     */               variables.PassiveTechnique = message.data.PassiveTechnique;
/*     */               variables.PhysicalAttack = message.data.PhysicalAttack;
/*     */               variables.PlayerFlag_A = message.data.PlayerFlag_A;
/*     */               variables.PlayerFlag_B = message.data.PlayerFlag_B;
/*     */               variables.SecondTechnique = message.data.SecondTechnique;
/*     */               variables.cnt_curse1 = message.data.cnt_curse1;
/*     */               variables.friend_num_keep = message.data.friend_num_keep;
/*     */               variables.PlayerCharge = message.data.PlayerCharge;
/*     */               variables.PlayerCursePower = message.data.PlayerCursePower;
/*     */               variables.PlayerCursePowerChange = message.data.PlayerCursePowerChange;
/*     */               variables.PlayerCursePowerFormer = message.data.PlayerCursePowerFormer;
/*     */               variables.PlayerCursePowerMAX = message.data.PlayerCursePowerMAX;
/*     */               variables.PlayerCurseTechnique = message.data.PlayerCurseTechnique;
/*     */               variables.PlayerCurseTechnique2 = message.data.PlayerCurseTechnique2;
/*     */               variables.PlayerExperience = message.data.PlayerExperience;
/*     */               variables.PlayerFame = message.data.PlayerFame;
/*     */               variables.PlayerLevel = message.data.PlayerLevel;
/*     */               variables.PlayerProfession = message.data.PlayerProfession;
/*     */               variables.PlayerSelectCurseTechnique = message.data.PlayerSelectCurseTechnique;
/*     */               variables.PlayerSelectCurseTechniqueCost = message.data.PlayerSelectCurseTechniqueCost;
/*     */               variables.PlayerSelectCurseTechniqueCostOrgin = message.data.PlayerSelectCurseTechniqueCostOrgin;
/*     */               variables.PlayerTechniqueUsedNumber = message.data.PlayerTechniqueUsedNumber;
/*     */               variables.OVERLAY1 = message.data.OVERLAY1;
/*     */               variables.OVERLAY2 = message.data.OVERLAY2;
/*     */               variables.OverlayCost = message.data.OverlayCost;
/*     */               variables.OverlayCursePower = message.data.OverlayCursePower;
/*     */               variables.PlayerSelectCurseTechniqueName = message.data.PlayerSelectCurseTechniqueName;
/*     */               variables.BodyItem = message.data.BodyItem;
/*     */               variables.use_mainSkill = message.data.use_mainSkill;
/*     */             } 
/*     */           });
/* 503 */       context.setPacketHandled(true);
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\JujutsucraftModVariables.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */