/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GarudaItemRightClickedInAirProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
/* 15 */     if (entity == null)
/*    */       return; 
/* 17 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_()) {
/* 18 */       LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.GARUDA_ITEM.get())
/* 19 */       { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 20 */           ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.GARUDA_ITEM_BALL.get())).m_41777_();
/* 21 */           _setstack.m_41764_(1);
/* 22 */           _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 23 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 24 */             _player.m_150109_().m_6596_(); }  }
/*    */          }
/* 26 */       else { LivingEntity livingEntity1 = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity1.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.GARUDA_ITEM_BALL.get() && 
/* 27 */           entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 28 */           ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.GARUDA_ITEM.get())).m_41777_();
/* 29 */           _setstack.m_41764_(1);
/* 30 */           _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 31 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 32 */             _player.m_150109_().m_6596_(); }
/*    */            }
/*    */          }
/* 35 */        if (entity instanceof Player) { Player _player = (Player)entity;
/* 36 */         _player.m_36335_().m_41524_((Item)JujutsucraftModItems.GARUDA_ITEM_BALL.get(), 20); }
/* 37 */        if (entity instanceof Player) { Player _player = (Player)entity;
/* 38 */         _player.m_36335_().m_41524_((Item)JujutsucraftModItems.GARUDA_ITEM.get(), 20); }
/*    */       
/* 40 */       boolean _setval = true;
/* 41 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 46 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GarudaItemRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */