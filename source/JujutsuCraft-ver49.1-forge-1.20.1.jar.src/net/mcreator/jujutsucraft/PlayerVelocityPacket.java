/*    */ package net.mcreator.jujutsucraft;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.player.LocalPlayer;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.network.NetworkEvent;
/*    */ 
/*    */ public class PlayerVelocityPacket
/*    */ {
/*    */   private final double vx;
/*    */   
/*    */   public PlayerVelocityPacket(double vx, double vy, double vz) {
/* 15 */     this.vx = vx;
/* 16 */     this.vy = vy;
/* 17 */     this.vz = vz;
/*    */   }
/*    */   private final double vy; private final double vz;
/*    */   public PlayerVelocityPacket(FriendlyByteBuf buf) {
/* 21 */     this.vx = buf.readDouble();
/* 22 */     this.vy = buf.readDouble();
/* 23 */     this.vz = buf.readDouble();
/*    */   }
/*    */   
/*    */   public static void encode(PlayerVelocityPacket message, FriendlyByteBuf buf) {
/* 27 */     buf.writeDouble(message.vx);
/* 28 */     buf.writeDouble(message.vy);
/* 29 */     buf.writeDouble(message.vz);
/*    */   }
/*    */   
/*    */   public static PlayerVelocityPacket decode(FriendlyByteBuf buf) {
/* 33 */     return new PlayerVelocityPacket(buf);
/*    */   }
/*    */   
/*    */   public static void handle(PlayerVelocityPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 37 */     ((NetworkEvent.Context)ctx.get()).enqueueWork(() -> {
/*    */           Minecraft mc = Minecraft.m_91087_();
/*    */           
/*    */           LocalPlayer player = mc.f_91074_;
/*    */           
/*    */           if (player != null) {
/*    */             player.m_20256_(new Vec3(message.vx, message.vy, message.vz));
/*    */           }
/*    */         });
/* 46 */     ((NetworkEvent.Context)ctx.get()).setPacketHandled(true);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\PlayerVelocityPacket.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */