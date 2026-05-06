/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class SixEyesEffectStartedappliedProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 16 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:advancement_six_eyes"));
/* 17 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 18 */       if (!_ap.m_8193_())
/* 19 */         for (String criteria : _ap.m_8219_()) {
/* 20 */           _player.m_8960_().m_135988_(_adv, criteria);
/*    */         }  }
/*    */     
/* 23 */     if ((((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 2.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 24 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 2.0D) && 
/* 25 */       entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 26 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_infinity"));
/* 27 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 28 */       if (!_ap.m_8193_())
/* 29 */         for (String criteria : _ap.m_8219_())
/* 30 */           _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SixEyesEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */