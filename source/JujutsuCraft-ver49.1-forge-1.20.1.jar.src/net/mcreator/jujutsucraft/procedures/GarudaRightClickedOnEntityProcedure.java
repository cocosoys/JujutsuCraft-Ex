/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ 
/*    */ public class GarudaRightClickedOnEntityProcedure {
/*    */   public static void execute(Entity entity, Entity sourceentity) {
/* 15 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 17 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D && sourceentity.getPersistentData().m_128459_("skill") == 0.0D && 
/* 18 */       entity.getPersistentData().m_128459_("friend_num") == sourceentity.getPersistentData().m_128459_("friend_num")) {
/* 19 */       if (sourceentity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)sourceentity;
/* 20 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 21 */        LivingEntity _livEnt = (LivingEntity)sourceentity; if (((sourceentity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == ItemStack.f_41583_.m_41720_())
/* 22 */       { if (sourceentity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)sourceentity;
/* 23 */           ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.GARUDA_ITEM.get())).m_41777_();
/* 24 */           _setstack.m_41764_(1);
/* 25 */           _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 26 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 27 */             _player.m_150109_().m_6596_(); }
/*    */            }
/*    */          }
/* 30 */       else if (sourceentity instanceof Player) { Player _player = (Player)sourceentity;
/* 31 */         ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.GARUDA_ITEM.get())).m_41777_();
/* 32 */         _setstack.m_41764_(1);
/* 33 */         ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */ 
/*    */       
/* 36 */       if (sourceentity instanceof Player) { Player _player = (Player)sourceentity;
/* 37 */         _player.m_36335_().m_41524_((Item)JujutsucraftModItems.GARUDA_ITEM.get(), 20); }
/* 38 */        if (sourceentity instanceof Player) { Player _player = (Player)sourceentity;
/* 39 */         _player.m_36335_().m_41524_((Item)JujutsucraftModItems.GARUDA_ITEM_BALL.get(), 20); }
/* 40 */        if (!entity.m_9236_().m_5776_())
/* 41 */         entity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GarudaRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */