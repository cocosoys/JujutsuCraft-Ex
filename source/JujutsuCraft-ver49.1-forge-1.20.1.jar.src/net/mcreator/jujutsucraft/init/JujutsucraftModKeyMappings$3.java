/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.mcreator.jujutsucraft.network.KeySimpleDomainMessage;
/*    */ import net.minecraft.client.KeyMapping;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.world.entity.player.Player;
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
/*    */ class null
/*    */   extends KeyMapping
/*    */ {
/*    */   private boolean isDownOld;
/*    */   
/*    */   null(String arg0, int arg1, String arg2) {
/* 66 */     super(arg0, arg1, arg2);
/* 67 */     this.isDownOld = false;
/*    */   }
/*    */   
/*    */   public void m_7249_(boolean isDown) {
/* 71 */     super.m_7249_(isDown);
/* 72 */     if (this.isDownOld != isDown && isDown) {
/* 73 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySimpleDomainMessage(0, 0));
/* 74 */       KeySimpleDomainMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 75 */       JujutsucraftModKeyMappings.KEY_SIMPLE_DOMAIN_LASTPRESS = System.currentTimeMillis();
/* 76 */     } else if (this.isDownOld != isDown && !isDown) {
/* 77 */       int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_SIMPLE_DOMAIN_LASTPRESS);
/* 78 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeySimpleDomainMessage(1, dt));
/* 79 */       KeySimpleDomainMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*    */     } 
/* 81 */     this.isDownOld = isDown;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */