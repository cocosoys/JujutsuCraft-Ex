/*    */ package net.mcreator.jujutsucraft;
/*    */ 
/*    */ import java.util.AbstractMap;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.concurrent.ConcurrentLinkedQueue;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModBlockEntities;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModBlocks;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMenus;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModSounds;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModTabs;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModVillagerProfessions;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraftforge.common.MinecraftForge;
/*    */ import net.minecraftforge.event.TickEvent;
/*    */ import net.minecraftforge.eventbus.api.IEventBus;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
/*    */ import net.minecraftforge.fml.util.thread.SidedThreadGroups;
/*    */ import net.minecraftforge.network.NetworkEvent;
/*    */ import net.minecraftforge.network.NetworkRegistry;
/*    */ import net.minecraftforge.network.simple.SimpleChannel;
/*    */ import org.apache.logging.log4j.LogManager;
/*    */ import org.apache.logging.log4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Mod("jujutsucraft")
/*    */ public class JujutsucraftMod
/*    */ {
/* 43 */   public static final Logger LOGGER = LogManager.getLogger(JujutsucraftMod.class);
/*    */   
/*    */   public static final String MODID = "jujutsucraft";
/*    */   private static final String PROTOCOL_VERSION = "1";
/*    */   
/*    */   public JujutsucraftMod() {
/* 49 */     MinecraftForge.EVENT_BUS.register(this);
/* 50 */     IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
/* 51 */     JujutsucraftModSounds.REGISTRY.register(bus);
/* 52 */     JujutsucraftModBlocks.REGISTRY.register(bus);
/* 53 */     JujutsucraftModBlockEntities.REGISTRY.register(bus);
/* 54 */     JujutsucraftModItems.REGISTRY.register(bus);
/* 55 */     JujutsucraftModEntities.REGISTRY.register(bus);
/*    */     
/* 57 */     JujutsucraftModTabs.REGISTRY.register(bus);
/*    */     
/* 59 */     JujutsucraftModMobEffects.REGISTRY.register(bus);
/*    */     
/* 61 */     JujutsucraftModParticleTypes.REGISTRY.register(bus);
/* 62 */     JujutsucraftModVillagerProfessions.PROFESSIONS.register(bus);
/* 63 */     JujutsucraftModMenus.REGISTRY.register(bus);
/* 64 */     JujutsucraftModAttributes.REGISTRY.register(bus);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 72 */   public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(new ResourceLocation("jujutsucraft", "jujutsucraft"), () -> "1", "1"::equals, "1"::equals);
/* 73 */   private static int messageID = 0;
/*    */   
/*    */   public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer) {
/* 76 */     PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
/* 77 */     messageID++;
/*    */   }
/*    */   
/* 80 */   private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();
/*    */   
/*    */   public static void queueServerWork(int tick, Runnable action) {
/* 83 */     if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER)
/* 84 */       workQueue.add(new AbstractMap.SimpleEntry<>(action, Integer.valueOf(tick))); 
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public void tick(TickEvent.ServerTickEvent event) {
/* 89 */     if (event.phase == TickEvent.Phase.END) {
/* 90 */       List<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
/* 91 */       workQueue.forEach(work -> {
/*    */             work.setValue(Integer.valueOf(((Integer)work.getValue()).intValue() - 1));
/*    */             if (((Integer)work.getValue()).intValue() == 0)
/*    */               actions.add(work); 
/*    */           });
/* 96 */       actions.forEach(e -> ((Runnable)e.getKey()).run());
/* 97 */       workQueue.removeAll(actions);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\JujutsucraftMod.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */