/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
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
/*    */ @EventBusSubscriber
/*    */ public class PlayerAttributesSync
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void playerClone(PlayerEvent.Clone event) {
/* 42 */     Player oldPlayer = event.getOriginal();
/* 43 */     Player newPlayer = event.getEntity();
/* 44 */     newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22115_());
/* 45 */     newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.PROFESSION.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.PROFESSION.get()).m_22115_());
/* 46 */     newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22115_());
/* 47 */     newPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(oldPlayer.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22115_());
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModAttributes$PlayerAttributesSync.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */