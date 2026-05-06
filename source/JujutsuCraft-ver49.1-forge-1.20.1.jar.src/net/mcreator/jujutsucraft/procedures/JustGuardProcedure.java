/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ 
/*    */ public class JustGuardProcedure {
/*    */   public static void execute(Entity guard_entity) {
/* 16 */     if (guard_entity == null) {
/*    */       return;
/*    */     }
/* 19 */     Entity _ent = guard_entity;
/* 20 */     if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 21 */       _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 22 */             .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound jujutsucraft:guard_just master @s");
/*    */     }
/*    */     
/* 25 */     if (guard_entity instanceof Player) { Player _player = (Player)guard_entity; if (!_player.m_9236_().m_5776_())
/* 26 */         _player.m_5661_((Component)Component.m_237113_("§6§l" + Component.m_237115_("jujutsu.message.guard").getString()), true);  }
/* 27 */      if (guard_entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)guard_entity; if (!_entity.m_9236_().m_5776_())
/* 28 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.GUARD.get(), 15, 1, true, true));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JustGuardProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */