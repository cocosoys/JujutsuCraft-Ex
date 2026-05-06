/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Items;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraftforge.common.BasicItemListing;
/*    */ import net.minecraftforge.event.village.VillagerTradesEvent;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
/*    */ public class JujutsucraftModTrades
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void registerTrades(VillagerTradesEvent event) {
/* 19 */     if (event.getType() == JujutsucraftModVillagerProfessions.PROFESSION_JUJUTSU_SORCERER.get())
/* 20 */       ((List<BasicItemListing>)event.getTrades().get(1)).add(new BasicItemListing(new ItemStack((ItemLike)Items.f_42417_, 9), new ItemStack((ItemLike)JujutsucraftModItems.STEVENSON_SCREEN_SPAWN_EGG
/*    */               
/* 22 */               .get()), 10, 5, 0.05F)); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModTrades.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */