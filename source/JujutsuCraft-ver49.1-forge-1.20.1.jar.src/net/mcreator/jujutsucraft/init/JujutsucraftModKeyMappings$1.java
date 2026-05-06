/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.mcreator.jujutsucraft.network.KeyChangeTechniqueMessage;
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
/*    */ class null
/*    */   extends KeyMapping
/*    */ {
/*    */   private boolean isDownOld;
/*    */   
/*    */   null(String arg0, int arg1, String arg2) {
/* 35 */     super(arg0, arg1, arg2);
/* 36 */     this.isDownOld = false;
/*    */   }
/*    */   
/*    */   public void m_7249_(boolean isDown) {
/* 40 */     super.m_7249_(isDown);
/* 41 */     if (this.isDownOld != isDown && isDown) {
/* 42 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyChangeTechniqueMessage(0, 0));
/* 43 */       KeyChangeTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/*    */     } 
/* 45 */     this.isDownOld = isDown;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */