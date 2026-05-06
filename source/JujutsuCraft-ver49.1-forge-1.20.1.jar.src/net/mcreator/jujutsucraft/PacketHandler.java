/*    */ package net.mcreator.jujutsucraft;
/*    */ 
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*    */ import net.minecraftforge.network.NetworkRegistry;
/*    */ import net.minecraftforge.network.simple.SimpleChannel;
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class PacketHandler {
/* 13 */   public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(new ResourceLocation("jujutsucraft", "main"), () -> "1", "1"::equals, "1"::equals);
/*    */ 
/*    */   
/*    */   private static final String PROTOCOL_VERSION = "1";
/*    */ 
/*    */ 
/*    */   
/*    */   public static void registerMessages() {
/* 21 */     int id = 0;
/* 22 */     INSTANCE.registerMessage(id++, PlayerVelocityPacket.class, PlayerVelocityPacket::encode, PlayerVelocityPacket::decode, PlayerVelocityPacket::handle);
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void onCommonSetup(FMLCommonSetupEvent event) {
/* 27 */     registerMessages();
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\PacketHandler.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */