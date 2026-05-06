/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class WeaponNanamiRightClickedInAir2Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double old_select = 0.0D;
/* 16 */     double old_skill = 0.0D;
/* 17 */     old_skill = entity.getPersistentData().m_128459_("skill");
/* 18 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/* 19 */     if (LogicStartPassiveProcedure.execute(entity) && (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 13.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 20 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 13.0D))
/* 21 */     { if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePower + ((JujutsucraftModVariables.PlayerVariables)entity
/* 22 */         .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerChange >= 25.0D)
/*    */       
/* 24 */       { double _setval = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerChange - 25.0D;
/* 25 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */               capability.PlayerCursePowerChange = _setval;
/*    */               
/*    */               capability.syncPlayerVariables(entity);
/*    */             });
/* 30 */         WeaponNanamiRightClickedInAirProcedure.execute(world, entity);
/* 31 */         if (entity instanceof Player) { Player _player = (Player)entity;
/* 32 */           _player.m_36335_().m_41524_(itemstack.m_41720_(), 20); }
/*    */          }
/* 34 */       else if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_()) {
/* 35 */           _player.m_5661_((Component)Component.m_237113_(Component.m_237115_("jujutsu.message.dont_use").getString()), true);
/*    */         } }
/*    */        }
/* 38 */     else if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 39 */         _player.m_5661_((Component)Component.m_237113_(Component.m_237115_("jujutsu.message.dont_use").getString()), true);  }
/*    */     
/* 41 */     entity.getPersistentData().m_128347_("skill", old_skill);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WeaponNanamiRightClickedInAir2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */