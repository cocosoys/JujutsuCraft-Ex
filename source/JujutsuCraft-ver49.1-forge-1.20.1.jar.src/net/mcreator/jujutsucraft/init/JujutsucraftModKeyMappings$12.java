/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.network.KeyAMessage;
/*     */ import net.minecraft.client.KeyMapping;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends KeyMapping
/*     */ {
/*     */   private boolean isDownOld;
/*     */   
/*     */   null(String arg0, int arg1, String arg2) {
/* 213 */     super(arg0, arg1, arg2);
/* 214 */     this.isDownOld = false;
/*     */   }
/*     */   
/*     */   public void m_7249_(boolean isDown) {
/* 218 */     super.m_7249_(isDown);
/* 219 */     if (this.isDownOld != isDown && isDown) {
/* 220 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyAMessage(0, 0));
/* 221 */       KeyAMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 222 */       JujutsucraftModKeyMappings.KEY_A_LASTPRESS = System.currentTimeMillis();
/* 223 */     } else if (this.isDownOld != isDown && !isDown) {
/* 224 */       int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_A_LASTPRESS);
/* 225 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyAMessage(1, dt));
/* 226 */       KeyAMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */     } 
/* 228 */     this.isDownOld = isDown;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$12.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */