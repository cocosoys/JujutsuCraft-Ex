/*     */ package net.mcreator.jujutsucraft.init;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.network.KeyReverseCursedTechniqueMessage;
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
/*     */ class null
/*     */   extends KeyMapping
/*     */ {
/*     */   private boolean isDownOld;
/*     */   
/*     */   null(String arg0, int arg1, String arg2) {
/*  97 */     super(arg0, arg1, arg2);
/*  98 */     this.isDownOld = false;
/*     */   }
/*     */   
/*     */   public void m_7249_(boolean isDown) {
/* 102 */     super.m_7249_(isDown);
/* 103 */     if (this.isDownOld != isDown && isDown) {
/* 104 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyReverseCursedTechniqueMessage(0, 0));
/* 105 */       KeyReverseCursedTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 0, 0);
/* 106 */       JujutsucraftModKeyMappings.KEY_REVERSE_CURSED_TECHNIQUE_LASTPRESS = System.currentTimeMillis();
/* 107 */     } else if (this.isDownOld != isDown && !isDown) {
/* 108 */       int dt = (int)(System.currentTimeMillis() - JujutsucraftModKeyMappings.KEY_REVERSE_CURSED_TECHNIQUE_LASTPRESS);
/* 109 */       JujutsucraftMod.PACKET_HANDLER.sendToServer(new KeyReverseCursedTechniqueMessage(1, dt));
/* 110 */       KeyReverseCursedTechniqueMessage.pressAction((Player)(Minecraft.m_91087_()).f_91074_, 1, dt);
/*     */     } 
/* 112 */     this.isDownOld = isDown;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModKeyMappings$5.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */