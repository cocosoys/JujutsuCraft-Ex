/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.block.DomainGrassBlock;
/*    */ import net.mcreator.jujutsucraft.block.DomainPodzolBlock;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.client.event.RegisterColorHandlersEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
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
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
/*    */ public class BlocksClientSideHandler
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
/* 80 */     DomainGrassBlock.blockColorLoad(event);
/* 81 */     DomainPodzolBlock.blockColorLoad(event);
/*    */   }
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
/* 86 */     DomainGrassBlock.itemColorLoad(event);
/* 87 */     DomainPodzolBlock.itemColorLoad(event);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModBlocks$BlocksClientSideHandler.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */