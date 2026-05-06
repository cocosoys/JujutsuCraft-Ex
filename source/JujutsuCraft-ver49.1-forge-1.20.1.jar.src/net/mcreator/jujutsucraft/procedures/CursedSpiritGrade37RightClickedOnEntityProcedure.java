/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.TamableAnimal;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ 
/*    */ public class CursedSpiritGrade37RightClickedOnEntityProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
/* 17 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 19 */     if (entity instanceof TamableAnimal) { TamableAnimal _toTame = (TamableAnimal)entity; if (sourceentity instanceof Player) { Player _owner = (Player)sourceentity;
/* 20 */         _toTame.m_21828_(_owner); }  }
/* 21 */      LivingEntity _livEnt = (LivingEntity)sourceentity; if (((sourceentity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == ItemStack.f_41583_.m_41720_())
/* 22 */     { if (sourceentity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)sourceentity;
/* 23 */         ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.CURSED_SPIRIT_ARMOURY_CHESTPLATE.get())).m_41777_();
/* 24 */         _setstack.m_41764_(1);
/* 25 */         _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 26 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 27 */           _player.m_150109_().m_6596_(); }
/*    */          }
/*    */        }
/* 30 */     else if (sourceentity instanceof Player) { Player _player = (Player)sourceentity;
/* 31 */       ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.CURSED_SPIRIT_ARMOURY_CHESTPLATE.get())).m_41777_();
/* 32 */       _setstack.m_41764_(1);
/* 33 */       ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */ 
/*    */     
/* 36 */     CursedSpiritGrade37EntityDiesProcedure.execute(world, x, y, z);
/* 37 */     if (!entity.m_9236_().m_5776_())
/* 38 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedSpiritGrade37RightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */