/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.ItadoriYujiShibuyaEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModBlocks;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReturnInsideItemProcedure
/*    */ {
/*    */   public static ItemStack execute(Entity entity) {
/* 22 */     if (entity == null)
/* 23 */       return ItemStack.f_41583_; 
/* 24 */     ItemStack item_a = ItemStack.f_41583_;
/* 25 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/* 26 */       item_a = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).BodyItem.m_41777_();
/*    */     } else {
/* 28 */       if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShinjukuEntity) {
/* 29 */         item_a = (new ItemStack((ItemLike)JujutsucraftModItems.DEATH_PAINTING.get())).m_41777_();
/* 30 */         item_a.m_41764_(6);
/* 31 */       } else if (entity instanceof ItadoriYujiShibuyaEntity) {
/* 32 */         if (entity instanceof ItadoriYujiShibuyaEntity) { ItadoriYujiShibuyaEntity _datEntL4 = (ItadoriYujiShibuyaEntity)entity; if (((Boolean)_datEntL4.m_20088_().m_135370_(ItadoriYujiShibuyaEntity.DATA_sukuna)).booleanValue())
/* 33 */           { item_a = (new ItemStack((ItemLike)JujutsucraftModItems.SUKUNA_FINGER.get())).m_41777_();
/* 34 */             item_a.m_41764_(16); }  }
/*    */       
/* 36 */       } else if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiEntity) {
/* 37 */         item_a = (new ItemStack((ItemLike)JujutsucraftModItems.SUKUNA_FINGER.get())).m_41777_();
/* 38 */         item_a.m_41764_(3);
/*    */       } 
/* 40 */       if (entity instanceof net.mcreator.jujutsucraft.entity.ChosoEntity || entity instanceof net.mcreator.jujutsucraft.entity.EsoEntity || entity instanceof net.mcreator.jujutsucraft.entity.KechizuEntity) {
/* 41 */         item_a = (new ItemStack((ItemLike)JujutsucraftModItems.DEATH_PAINTING.get())).m_41777_();
/* 42 */         item_a.m_41764_(1);
/*    */       } 
/* 44 */       if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity) {
/* 45 */         item_a = (new ItemStack((ItemLike)JujutsucraftModItems.SUKUNA_FINGER.get())).m_41777_();
/* 46 */         item_a.m_41764_(20);
/* 47 */       } else if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity) {
/* 48 */         item_a = (new ItemStack((ItemLike)JujutsucraftModItems.SUKUNA_FINGER.get())).m_41777_();
/* 49 */         item_a.m_41764_(16);
/*    */       } 
/*    */     } 
/* 52 */     if (entity.getPersistentData().m_128471_("CursedSpirit")) {
/* 53 */       item_a = (new ItemStack((ItemLike)JujutsucraftModBlocks.IN_BARRIER.get())).m_41777_();
/*    */     }
/* 55 */     return item_a;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReturnInsideItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */