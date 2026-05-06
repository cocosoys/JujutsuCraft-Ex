/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.event.entity.player.AdvancementEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class AdvancementMahitoProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onAdvancement(AdvancementEvent event) {
/* 23 */     execute((Event)event, (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 27 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/* 31 */     if (entity == null)
/*    */       return; 
/* 33 */     if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 15.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 34 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 15.0D) {
/* 35 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 36 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_mahito"));
/* 37 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 38 */         if (!_ap.m_8193_())
/* 39 */           for (String criteria : _ap.m_8219_()) {
/* 40 */             _player.m_8960_().m_135988_(_adv, criteria);
/*    */           }  }
/*    */       
/* 43 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)entity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1.m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_mahito"))).m_8193_()) {
/* 44 */           if (entity instanceof ServerPlayer) { ServerPlayer _plr2 = (ServerPlayer)entity; if (_plr2.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr2
/* 45 */               .m_8960_().m_135996_(_plr2.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_3"))).m_8193_() && 
/* 46 */               entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 47 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_soul_multiplicity"));
/* 48 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 49 */               if (!_ap.m_8193_())
/* 50 */                 for (String criteria : _ap.m_8219_()) {
/* 51 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*    */                 }  }
/*    */              }
/*    */           
/* 55 */           if (entity instanceof ServerPlayer) { ServerPlayer _plr4 = (ServerPlayer)entity; if (_plr4.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr4
/* 56 */               .m_8960_().m_135996_(_plr4.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_() && 
/* 57 */               entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 58 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_polymorphic_soul_isomer"));
/* 59 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 60 */               if (!_ap.m_8193_())
/* 61 */                 for (String criteria : _ap.m_8219_()) {
/* 62 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*    */                 }  }
/*    */              }
/*    */           
/* 66 */           if (entity instanceof ServerPlayer) { ServerPlayer _plr6 = (ServerPlayer)entity; if (_plr6.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr6
/* 67 */               .m_8960_().m_135996_(_plr6.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:black_flash"))).m_8193_() && 
/* 68 */               entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 69 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_instant_spirit_bodyof_distorted_killing"));
/* 70 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 71 */               if (!_ap.m_8193_())
/* 72 */                 for (String criteria : _ap.m_8219_())
/* 73 */                   _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */              }
/*    */         
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AdvancementMahitoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */