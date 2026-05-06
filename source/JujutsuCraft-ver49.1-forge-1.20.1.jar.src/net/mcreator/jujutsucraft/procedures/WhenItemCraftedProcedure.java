/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenItemCraftedProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
/* 17 */     execute((Event)event, (Entity)event.getEntity(), event.getCrafting());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity, ItemStack itemstack) {
/* 21 */     execute(null, entity, itemstack);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity, ItemStack itemstack) {
/* 25 */     if (entity == null)
/*    */       return; 
/* 27 */     WhenItemPicksUpProcedure.execute(entity, itemstack);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenItemCraftedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */