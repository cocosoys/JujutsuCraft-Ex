/*    */ package net.mcreator.jujutsucraft.network;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.mcreator.jujutsucraft.procedures.KeyChangeTechniqueOnKeyPressedProcedure;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
/*    */ import net.minecraftforge.network.NetworkEvent;
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
/*    */ public class KeyChangeTechniqueMessage {
/*    */   int type;
/*    */   
/*    */   public KeyChangeTechniqueMessage(int type, int pressedms) {
/* 23 */     this.type = type;
/* 24 */     this.pressedms = pressedms;
/*    */   }
/*    */   int pressedms;
/*    */   public KeyChangeTechniqueMessage(FriendlyByteBuf buffer) {
/* 28 */     this.type = buffer.readInt();
/* 29 */     this.pressedms = buffer.readInt();
/*    */   }
/*    */   
/*    */   public static void buffer(KeyChangeTechniqueMessage message, FriendlyByteBuf buffer) {
/* 33 */     buffer.writeInt(message.type);
/* 34 */     buffer.writeInt(message.pressedms);
/*    */   }
/*    */   
/*    */   public static void handler(KeyChangeTechniqueMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 38 */     NetworkEvent.Context context = contextSupplier.get();
/* 39 */     context.enqueueWork(() -> pressAction((Player)context.getSender(), message.type, message.pressedms));
/*    */ 
/*    */     
/* 42 */     context.setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static void pressAction(Player entity, int type, int pressedms) {
/* 46 */     Level world = entity.m_9236_();
/* 47 */     double x = entity.m_20185_();
/* 48 */     double y = entity.m_20186_();
/* 49 */     double z = entity.m_20189_();
/*    */     
/* 51 */     if (!world.m_46805_(entity.m_20183_()))
/*    */       return; 
/* 53 */     if (type == 0)
/*    */     {
/* 55 */       KeyChangeTechniqueOnKeyPressedProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*    */     }
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void registerMessage(FMLCommonSetupEvent event) {
/* 61 */     JujutsucraftMod.addNetworkMessage(KeyChangeTechniqueMessage.class, KeyChangeTechniqueMessage::buffer, KeyChangeTechniqueMessage::new, KeyChangeTechniqueMessage::handler);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\network\KeyChangeTechniqueMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */