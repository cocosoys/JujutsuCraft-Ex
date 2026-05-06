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
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ 
/*    */ 
/*    */ public class AIBroomProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 18 */     if (entity == null)
/*    */       return; 
/* 20 */     Entity owner_uuid = null;
/* 21 */     double y_power = 0.0D;
/* 22 */     double z_power = 0.0D;
/* 23 */     double NUM2 = 0.0D;
/* 24 */     double x_power = 0.0D;
/* 25 */     double speed = 0.0D;
/* 26 */     double NUM1 = 0.0D;
/* 27 */     owner_uuid = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 28 */     if (owner_uuid instanceof Player) {
/* 29 */       if (!owner_uuid.m_6084_()) {
/* 30 */         if (owner_uuid instanceof Player) { Player _player = (Player)owner_uuid;
/* 31 */           ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.BROOM.get())).m_41777_();
/* 32 */           _setstack.m_41764_(1);
/* 33 */           ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */         
/* 35 */         if (!entity.m_9236_().m_5776_())
/* 36 */           entity.m_146870_(); 
/* 37 */       } else if (owner_uuid.m_20202_() != entity) {
/* 38 */         LivingEntity _livEnt = (LivingEntity)owner_uuid; if (((owner_uuid instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == ItemStack.f_41583_.m_41720_())
/* 39 */         { if (owner_uuid instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)owner_uuid;
/* 40 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.BROOM.get())).m_41777_();
/* 41 */             _setstack.m_41764_(1);
/* 42 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 43 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 44 */               _player.m_150109_().m_6596_(); }
/*    */              }
/*    */            }
/* 47 */         else if (owner_uuid instanceof Player) { Player _player = (Player)owner_uuid;
/* 48 */           ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.BROOM.get())).m_41777_();
/* 49 */           _setstack.m_41764_(1);
/* 50 */           ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */ 
/*    */         
/* 53 */         if (!entity.m_9236_().m_5776_())
/* 54 */           entity.m_146870_(); 
/*    */       } 
/* 56 */     } else if (owner_uuid instanceof LivingEntity) {
/* 57 */       entity.getPersistentData().m_128379_("flag_pet", true);
/*    */     }
/* 59 */     else if (entity.getPersistentData().m_128471_("flag_pet") && 
/* 60 */       !entity.m_9236_().m_5776_()) {
/* 61 */       entity.m_146870_();
/*    */     } 
/*    */     
/* 64 */     if (owner_uuid instanceof LivingEntity && (
/* 65 */       owner_uuid instanceof net.mcreator.jujutsucraft.entity.NishimiyaMomoEntity || ((JujutsucraftModVariables.PlayerVariables)owner_uuid.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 36.0D || ((JujutsucraftModVariables.PlayerVariables)owner_uuid
/* 66 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 36.0D))
/* 67 */       AIRideableControlProcedure.execute(entity); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBroomProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */