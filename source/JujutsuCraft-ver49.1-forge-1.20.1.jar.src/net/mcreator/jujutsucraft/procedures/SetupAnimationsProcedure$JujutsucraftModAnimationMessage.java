/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.network.NetworkEvent;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JujutsucraftModAnimationMessage
/*    */ {
/*    */   String animation;
/*    */   int target;
/*    */   boolean override;
/*    */   
/*    */   public JujutsucraftModAnimationMessage(String animation, int target, boolean override) {
/* 57 */     this.animation = animation;
/* 58 */     this.target = target;
/* 59 */     this.override = override;
/*    */   }
/*    */   
/*    */   public JujutsucraftModAnimationMessage(FriendlyByteBuf buffer) {
/* 63 */     this.animation = buffer.m_130277_();
/* 64 */     this.target = buffer.readInt();
/* 65 */     this.override = buffer.readBoolean();
/*    */   }
/*    */   
/*    */   public static void buffer(JujutsucraftModAnimationMessage message, FriendlyByteBuf buffer) {
/* 69 */     buffer.m_130070_(message.animation);
/* 70 */     buffer.writeInt(message.target);
/* 71 */     buffer.writeBoolean(message.override);
/*    */   }
/*    */   
/*    */   public static void handler(JujutsucraftModAnimationMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
/* 75 */     NetworkEvent.Context context = contextSupplier.get();
/* 76 */     context.enqueueWork(() -> {
/*    */           if (context.getDirection().getReceptionSide().isClient()) {
/*    */             handleClientSide(message);
/*    */           }
/*    */         });
/* 81 */     context.setPacketHandled(true);
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   private static void handleClientSide(JujutsucraftModAnimationMessage message) {
/* 86 */     Minecraft mc = Minecraft.m_91087_();
/* 87 */     if (mc.f_91074_ != null && mc.f_91073_ != null) {
/* 88 */       Player player = (Player)mc.f_91073_.m_6815_(message.target);
/* 89 */       if (player instanceof net.minecraft.client.player.AbstractClientPlayer)
/* 90 */         SetupAnimationsProcedure.setAnimationClientside(player, message.animation, message.override); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetupAnimationsProcedure$JujutsucraftModAnimationMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */