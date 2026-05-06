/*     */ package net.mcreator.jujutsucraft.network;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.procedures.PageNextProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectAngelProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectChojuroProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectChosoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectDagonProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectDhruvLakdawallaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectFushiguroProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectGetoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectGojoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectHakariProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectHanamiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectHazenokiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectHigurumaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectInoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectInumakiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectIshigoriProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectItadoriProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectJinichiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectJogoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectJunpeProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectKaoriProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectKashimoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectKugisakiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectKurourushiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectKusakabeProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectMahitoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectMahoragaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectMakiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectMeiMeiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectMiguelProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectNanamiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectNaoyaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectNishimiyaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectNonSorcererProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectOgiProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectOkkotsuProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectRandomProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectRantaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectReggieStarProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectSukunaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectTakabaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectTakakoUroProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectTodoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectTsukumoProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectUraumeProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectYagaProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.SelectYorozuProcedure;
/*     */ import net.mcreator.jujutsucraft.world.inventory.SelectTechniqueMenu;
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
/*     */ public class SelectTechniqueButtonMessage {
/*     */   private final int buttonID;
/*     */   private final int x;
/*     */   
/*     */   public SelectTechniqueButtonMessage(FriendlyByteBuf buffer) {
/*  75 */     this.buttonID = buffer.readInt();
/*  76 */     this.x = buffer.readInt();
/*  77 */     this.y = buffer.readInt();
/*  78 */     this.z = buffer.readInt();
/*  79 */     this.textstate = readTextState(buffer);
/*     */   }
/*     */   private final int y; private final int z; private HashMap<String, String> textstate;
/*     */   public SelectTechniqueButtonMessage(int buttonID, int x, int y, int z, HashMap<String, String> textstate) {
/*  83 */     this.buttonID = buttonID;
/*  84 */     this.x = x;
/*  85 */     this.y = y;
/*  86 */     this.z = z;
/*  87 */     this.textstate = textstate;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void buffer(SelectTechniqueButtonMessage message, FriendlyByteBuf buffer) {
/*  92 */     buffer.writeInt(message.buttonID);
/*  93 */     buffer.writeInt(message.x);
/*  94 */     buffer.writeInt(message.y);
/*  95 */     buffer.writeInt(message.z);
/*  96 */     writeTextState(message.textstate, buffer);
/*     */   }
/*     */   
/*     */   public static void handler(SelectTechniqueButtonMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 100 */     NetworkEvent.Context context = contextSupplier.get();
/* 101 */     context.enqueueWork(() -> {
/*     */           ServerPlayer serverPlayer = context.getSender();
/*     */           int buttonID = message.buttonID;
/*     */           int x = message.x;
/*     */           int y = message.y;
/*     */           int z = message.z;
/*     */           HashMap<String, String> textstate = message.textstate;
/*     */           handleButtonAction((Player)serverPlayer, buttonID, x, y, z, textstate);
/*     */         });
/* 110 */     context.setPacketHandled(true);
/*     */   }
/*     */   
/*     */   public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z, HashMap<String, String> textstate) {
/* 114 */     Level world = entity.m_9236_();
/* 115 */     HashMap<String, String> guistate = SelectTechniqueMenu.guistate;
/* 116 */     for (Map.Entry<String, String> entry : textstate.entrySet()) {
/* 117 */       String key = entry.getKey();
/* 118 */       String value = entry.getValue();
/* 119 */       guistate.put(key, value);
/*     */     } 
/*     */     
/* 122 */     if (!world.m_46805_(new BlockPos(x, y, z)))
/*     */       return; 
/* 124 */     if (buttonID == 0)
/*     */     {
/* 126 */       SelectRandomProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 128 */     if (buttonID == 1)
/*     */     {
/* 130 */       SelectGojoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 132 */     if (buttonID == 2)
/*     */     {
/* 134 */       SelectFushiguroProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 136 */     if (buttonID == 3)
/*     */     {
/* 138 */       SelectMakiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 140 */     if (buttonID == 4)
/*     */     {
/* 142 */       SelectSukunaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 144 */     if (buttonID == 5)
/*     */     {
/* 146 */       SelectInumakiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 148 */     if (buttonID == 6)
/*     */     {
/* 150 */       SelectOkkotsuProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 152 */     if (buttonID == 7)
/*     */     {
/* 154 */       SelectJogoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 156 */     if (buttonID == 8)
/*     */     {
/* 158 */       SelectKashimoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 160 */     if (buttonID == 9)
/*     */     {
/* 162 */       SelectDagonProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 164 */     if (buttonID == 10)
/*     */     {
/* 166 */       SelectTsukumoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 168 */     if (buttonID == 11)
/*     */     {
/* 170 */       SelectChosoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 172 */     if (buttonID == 12)
/*     */     {
/* 174 */       SelectMeiMeiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 176 */     if (buttonID == 13)
/*     */     {
/* 178 */       SelectIshigoriProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 180 */     if (buttonID == 14)
/*     */     {
/* 182 */       SelectNanamiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 184 */     if (buttonID == 15)
/*     */     {
/* 186 */       SelectHanamiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 188 */     if (buttonID == 16)
/*     */     {
/* 190 */       SelectMahitoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 192 */     if (buttonID == 17)
/*     */     {
/* 194 */       SelectMahoragaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 196 */     if (buttonID == 18)
/*     */     {
/* 198 */       SelectNonSorcererProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 200 */     if (buttonID == 19)
/*     */     {
/* 202 */       SelectTakabaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 204 */     if (buttonID == 20)
/*     */     {
/* 206 */       SelectGetoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 208 */     if (buttonID == 21)
/*     */     {
/* 210 */       SelectNaoyaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 212 */     if (buttonID == 22)
/*     */     {
/* 214 */       SelectTodoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 216 */     if (buttonID == 23)
/*     */     {
/* 218 */       SelectItadoriProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 220 */     if (buttonID == 24)
/*     */     {
/* 222 */       SelectJinichiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 224 */     if (buttonID == 25)
/*     */     {
/* 226 */       SelectKurourushiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 228 */     if (buttonID == 26)
/*     */     {
/* 230 */       SelectUraumeProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 232 */     if (buttonID == 27)
/*     */     {
/* 234 */       SelectOgiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 236 */     if (buttonID == 28)
/*     */     {
/* 238 */       SelectHigurumaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 240 */     if (buttonID == 29)
/*     */     {
/* 242 */       SelectAngelProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 244 */     if (buttonID == 30)
/*     */     {
/* 246 */       SelectHakariProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 248 */     if (buttonID == 31)
/*     */     {
/* 250 */       SelectMiguelProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 252 */     if (buttonID == 32)
/*     */     {
/* 254 */       SelectKusakabeProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 256 */     if (buttonID == 33)
/*     */     {
/* 258 */       SelectChojuroProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 260 */     if (buttonID == 34)
/*     */     {
/* 262 */       SelectYagaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 264 */     if (buttonID == 35)
/*     */     {
/* 266 */       SelectKugisakiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 268 */     if (buttonID == 36)
/*     */     {
/* 270 */       SelectJunpeProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 272 */     if (buttonID == 37)
/*     */     {
/* 274 */       SelectNishimiyaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 276 */     if (buttonID == 38)
/*     */     {
/* 278 */       SelectDhruvLakdawallaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 280 */     if (buttonID == 39)
/*     */     {
/* 282 */       SelectYorozuProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 284 */     if (buttonID == 40)
/*     */     {
/* 286 */       SelectTakakoUroProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 288 */     if (buttonID == 41)
/*     */     {
/* 290 */       SelectInoProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 292 */     if (buttonID == 42)
/*     */     {
/* 294 */       SelectKaoriProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 296 */     if (buttonID == 43)
/*     */     {
/* 298 */       SelectReggieStarProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 300 */     if (buttonID == 44)
/*     */     {
/* 302 */       SelectHazenokiProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 304 */     if (buttonID == 45)
/*     */     {
/* 306 */       SelectRantaProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/* 308 */     if (buttonID == 46)
/*     */     {
/* 310 */       PageNextProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*     */     }
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void registerMessage(FMLCommonSetupEvent event) {
/* 316 */     JujutsucraftMod.addNetworkMessage(SelectTechniqueButtonMessage.class, SelectTechniqueButtonMessage::buffer, SelectTechniqueButtonMessage::new, SelectTechniqueButtonMessage::handler);
/*     */   }
/*     */   
/*     */   public static void writeTextState(HashMap<String, String> map, FriendlyByteBuf buffer) {
/* 320 */     buffer.writeInt(map.size());
/* 321 */     for (Map.Entry<String, String> entry : map.entrySet()) {
/* 322 */       buffer.m_130083_((Component)Component.m_237113_(entry.getKey()));
/* 323 */       buffer.m_130083_((Component)Component.m_237113_(entry.getValue()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static HashMap<String, String> readTextState(FriendlyByteBuf buffer) {
/* 328 */     int size = buffer.readInt();
/* 329 */     HashMap<String, String> map = new HashMap<>();
/* 330 */     for (int i = 0; i < size; i++) {
/* 331 */       String key = buffer.m_130238_().getString();
/* 332 */       String value = buffer.m_130238_().getString();
/* 333 */       map.put(key, value);
/*     */     } 
/* 335 */     return map;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\SelectTechniqueButtonMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */