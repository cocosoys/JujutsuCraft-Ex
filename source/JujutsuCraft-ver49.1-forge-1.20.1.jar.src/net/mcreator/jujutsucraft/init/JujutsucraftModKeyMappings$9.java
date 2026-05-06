/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.network.KeyForwardMessage;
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
/*     */ class null
/*     */   extends KeyMapping
/*     */ {
/*     */   private boolean isDownOld;
/*     */   
/*     */   null(String arg0, int arg1, String arg2) {
/* 164 */     super(arg0, arg1, arg2);
/* 165 */     this.isDownOld = false;
/*     */   }
/*     */   
/*     */   public void m_7249_(boolean isDown) {
/* 169 */     super.m_7249_(isDown);
/* 170 */     if (this.isDownOld != isDown && isDown) {
/* 171 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyForwardMessage(0, 0));
/* 172 */       KeyForwardMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 173 */       JujutsucraftModKeyMappings.KEY_FORWARD_LASTPRESS = System.currentTimeMillis();
/* 174 */     } else if (this.isDownOld != isDown && !isDown) {
/* 175 */       int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_FORWARD_LASTPRESS);
/* 176 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyForwardMessage(1, dt));
/* 177 */       KeyForwardMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */     } 
/* 179 */     this.isDownOld = isDown;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$9.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */