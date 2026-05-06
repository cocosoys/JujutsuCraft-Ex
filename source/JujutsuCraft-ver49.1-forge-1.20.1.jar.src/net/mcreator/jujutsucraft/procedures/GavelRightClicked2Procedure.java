/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GavelRightClicked2Procedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 15 */     if (entity == null)
/*    */       return; 
/* 17 */     ItemStack ITEM_A = ItemStack.f_41583_;
/* 18 */     ItemStack ITEM_REPLACE = ItemStack.f_41583_;
/* 19 */     boolean RIGHT_HAND = false;
/* 20 */     boolean success = false;
/* 21 */     LivingEntity _livEnt = (LivingEntity)entity; ITEM_A = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 22 */     RIGHT_HAND = true;
/* 23 */     for (int index0 = 0; index0 < 2; index0++) {
/* 24 */       success = true;
/* 25 */       if (ITEM_A.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/* 26 */         ITEM_REPLACE = (new ItemStack((ItemLike)JujutsucraftModItems.GAVEL_LONG.get())).m_41777_();
/* 27 */       } else if (ITEM_A.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get()) {
/* 28 */         ITEM_REPLACE = (new ItemStack((ItemLike)JujutsucraftModItems.GAVEL_BIG.get())).m_41777_();
/* 29 */       } else if (ITEM_A.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get() || ITEM_A.m_41720_() == JujutsucraftModItems.EXECUTIONERS_SWORD.get()) {
/* 30 */         ITEM_REPLACE = (new ItemStack((ItemLike)JujutsucraftModItems.GAVEL.get())).m_41777_();
/*    */       } else {
/* 32 */         success = false;
/* 33 */         LivingEntity livingEntity = (LivingEntity)entity; ITEM_A = ((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41777_();
/* 34 */         RIGHT_HAND = false;
/*    */       } 
/* 36 */       if (success) {
/* 37 */         SetAttributeMainhandProcedure.execute(ITEM_REPLACE);
/* 38 */         if (RIGHT_HAND)
/* 39 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 40 */             ItemStack _setstack = ITEM_REPLACE.m_41777_();
/* 41 */             _setstack.m_41764_(1);
/* 42 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 43 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 44 */               _player.m_150109_().m_6596_(); }
/*    */              }
/*    */            }
/* 47 */         else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 48 */           ItemStack _setstack = ITEM_REPLACE.m_41777_();
/* 49 */           _setstack.m_41764_(1);
/* 50 */           _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 51 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 52 */             _player.m_150109_().m_6596_(); }
/*    */            }
/*    */         
/* 55 */         if (entity instanceof Player) { Player _player = (Player)entity;
/* 56 */           _player.m_36335_().m_41524_(ITEM_A.m_41720_(), 10); }
/* 57 */          if (entity instanceof Player) { Player _player = (Player)entity;
/* 58 */           _player.m_36335_().m_41524_(ITEM_REPLACE.m_41720_(), 10); }
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 63 */     boolean _setval = true;
/* 64 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.noChangeTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 69 */     KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GavelRightClicked2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */