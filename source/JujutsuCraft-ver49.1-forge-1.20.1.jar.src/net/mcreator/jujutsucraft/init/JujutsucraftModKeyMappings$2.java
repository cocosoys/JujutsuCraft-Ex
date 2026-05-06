/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.mcreator.jujutsucraft.network.KeyStartTechniqueMessage;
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
/*    */ class null
/*    */   extends KeyMapping
/*    */ {
/*    */   private boolean isDownOld;
/*    */   
/*    */   null(String arg0, int arg1, String arg2) {
/* 48 */     super(arg0, arg1, arg2);
/* 49 */     this.isDownOld = false;
/*    */   }
/*    */   
/*    */   public void m_7249_(boolean isDown) {
/* 53 */     super.m_7249_(isDown);
/* 54 */     if (this.isDownOld != isDown && isDown) {
/* 55 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyStartTechniqueMessage(0, 0));
/* 56 */       KeyStartTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 57 */       JujutsucraftModKeyMappings.KEY_START_TECHNIQUE_LASTPRESS = System.currentTimeMillis();
/* 58 */     } else if (this.isDownOld != isDown && !isDown) {
/* 59 */       int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_START_TECHNIQUE_LASTPRESS);
/* 60 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyStartTechniqueMessage(1, dt));
/* 61 */       KeyStartTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*    */     } 
/* 63 */     this.isDownOld = isDown;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */