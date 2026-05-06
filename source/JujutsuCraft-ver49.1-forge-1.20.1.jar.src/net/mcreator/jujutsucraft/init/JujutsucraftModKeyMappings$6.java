/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.network.KeyBackstepMessage;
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
/*     */ class null
/*     */   extends KeyMapping
/*     */ {
/*     */   private boolean isDownOld;
/*     */   
/*     */   null(String arg0, int arg1, String arg2) {
/* 115 */     super(arg0, arg1, arg2);
/* 116 */     this.isDownOld = false;
/*     */   }
/*     */   
/*     */   public void m_7249_(boolean isDown) {
/* 120 */     super.m_7249_(isDown);
/* 121 */     if (this.isDownOld != isDown && isDown) {
/* 122 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyBackstepMessage(0, 0));
/* 123 */       KeyBackstepMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 124 */       JujutsucraftModKeyMappings.KEY_BACKSTEP_LASTPRESS = System.currentTimeMillis();
/* 125 */     } else if (this.isDownOld != isDown && !isDown) {
/* 126 */       int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_BACKSTEP_LASTPRESS);
/* 127 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyBackstepMessage(1, dt));
/* 128 */       KeyBackstepMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */     } 
/* 130 */     this.isDownOld = isDown;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$6.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */