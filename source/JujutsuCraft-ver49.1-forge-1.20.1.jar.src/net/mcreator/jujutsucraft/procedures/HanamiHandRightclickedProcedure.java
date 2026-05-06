/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class HanamiHandRightclickedProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     boolean old_second = false;
/* 16 */     double old_technique = 0.0D;
/* 17 */     double old_select = 0.0D;
/* 18 */     if (LogicStartProcedure.execute(entity) && (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 14.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 19 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 14.0D))
/* 20 */     { old_second = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).SecondTechnique;
/* 21 */       old_technique = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique;
/* 22 */       old_select = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechnique;
/*    */       
/* 24 */       double d2 = 14.0D;
/* 25 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.PlayerCurseTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/*    */       
/* 31 */       d2 = 15.0D;
/* 32 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.PlayerSelectCurseTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 37 */       StartCursedTechniqueProcedure.execute(world, x, y, z, entity);
/*    */       
/* 39 */       boolean bool1 = old_second;
/* 40 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.SecondTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/*    */       
/* 46 */       double d1 = old_technique;
/* 47 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.PlayerCurseTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/*    */       
/* 53 */       d1 = old_select;
/* 54 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.PlayerSelectCurseTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/*    */       
/* 60 */       boolean _setval = true;
/* 61 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 66 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 67 */       if (entity instanceof Player) { Player _player = (Player)entity;
/* 68 */         _player.m_36335_().m_41524_(itemstack.m_41720_(), 20); }
/*    */        }
/* 70 */     else if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 71 */         _player.m_5661_((Component)Component.m_237113_(Component.m_237115_("jujutsu.message.dont_use").getString()), true);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiHandRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */