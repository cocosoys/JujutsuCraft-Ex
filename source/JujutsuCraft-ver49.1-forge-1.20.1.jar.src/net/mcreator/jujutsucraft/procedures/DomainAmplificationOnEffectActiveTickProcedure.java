/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ public class DomainAmplificationOnEffectActiveTickProcedure {
/*    */   public static void execute(Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     ItemStack item_a = ItemStack.f_41583_;
/* 19 */     if (entity.f_19797_ % 5 == 0)
/* 20 */     { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 21 */           _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.UNSTABLE.get(), 10, 0, false, false));  }
/* 22 */        if (entity instanceof Player) {
/* 23 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> capability.PlayerCursePowerChange -= 10.0D);
/*    */ 
/*    */         
/* 26 */         if (!ActiveTickConditionProcedure.execute(entity) && 
/* 27 */           entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 28 */           _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION.get()); }
/*    */       
/*    */       } 
/* 31 */       LivingEntity _entGetArmor = (LivingEntity)entity; item_a = ((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41777_();
/* 32 */       if (item_a.m_41720_() == JujutsucraftModItems.MAHORAGA_BODY_HELMET.get() || item_a.m_41720_() == JujutsucraftModItems.MAHORAGA_WHEEL_HELMET.get())
/* 33 */       { if (entity instanceof Player) { Player _plrCldCheck6 = (Player)entity; if (!_plrCldCheck6.m_36335_().m_41519_(item_a.m_41720_()))
/* 34 */           { if (entity instanceof Player) { Player _player = (Player)entity;
/* 35 */               _player.m_36335_().m_41524_(item_a.m_41720_(), 10); }  return; }  return; }  } else { return; }  } else { return; }  if (entity instanceof Player) { Player player = (Player)entity; player.m_36335_().m_41524_(item_a.m_41720_(), 10); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainAmplificationOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */