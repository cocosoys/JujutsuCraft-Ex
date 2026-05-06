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
/*    */ public class AdvancementGojoProcedure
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
/* 33 */     if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 2.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 34 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 2.0D) {
/* 35 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 36 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_gojo"));
/* 37 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 38 */         if (!_ap.m_8193_())
/* 39 */           for (String criteria : _ap.m_8219_()) {
/* 40 */             _player.m_8960_().m_135988_(_adv, criteria);
/*    */           }  }
/*    */       
/* 43 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)entity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1.m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_gojo"))).m_8193_()) {
/* 44 */           if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 45 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_cursed_technique_lapse_blue"));
/* 46 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 47 */             if (!_ap.m_8193_())
/* 48 */               for (String criteria : _ap.m_8219_()) {
/* 49 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*    */               }  }
/*    */           
/* 52 */           if (entity instanceof ServerPlayer) { ServerPlayer _plr3 = (ServerPlayer)entity; if (_plr3.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr3
/* 53 */               .m_8960_().m_135996_(_plr3.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1"))).m_8193_()) {
/* 54 */               if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 55 */                 Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_strike_strengthening"));
/* 56 */                 AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 57 */                 if (!_ap.m_8193_())
/* 58 */                   for (String criteria : _ap.m_8219_()) {
/* 59 */                     _player.m_8960_().m_135988_(_adv, criteria);
/*    */                   }  }
/*    */               
/* 62 */               if (entity instanceof ServerPlayer) { ServerPlayer _plr5 = (ServerPlayer)entity; if (_plr5.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr5
/* 63 */                   .m_8960_().m_135996_(_plr5.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:reverse_cursed_technique_1"))).m_8193_() && 
/* 64 */                   entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 65 */                   Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_cursed_technique_reversal_red"));
/* 66 */                   AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 67 */                   if (!_ap.m_8193_())
/* 68 */                     for (String criteria : _ap.m_8219_()) {
/* 69 */                       _player.m_8960_().m_135988_(_adv, criteria);
/*    */                     }  }
/*    */                  }
/*    */               
/* 73 */               if (entity instanceof ServerPlayer) { ServerPlayer _plr7 = (ServerPlayer)entity; if (_plr7.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr7
/* 74 */                   .m_8960_().m_135996_(_plr7.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_cursed_technique_reversal_red"))).m_8193_() && entity instanceof ServerPlayer) { ServerPlayer _plr8 = (ServerPlayer)entity; if (_plr8
/* 75 */                     .m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr8.m_8960_().m_135996_(_plr8.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_cursed_technique_lapse_blue"))).m_8193_() && 
/* 76 */                     entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 77 */                     Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_hollow_technique_purple"));
/* 78 */                     AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 79 */                     if (!_ap.m_8193_())
/* 80 */                       for (String criteria : _ap.m_8219_())
/* 81 */                         _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */                    }
/*    */                  }
/*    */             
/*    */             }  }
/* 86 */            if (entity instanceof ServerPlayer) { ServerPlayer _plr10 = (ServerPlayer)entity; if (_plr10.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr10
/* 87 */               .m_8960_().m_135996_(_plr10.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_() && 
/* 88 */               entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 89 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_high_speed"));
/* 90 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 91 */               if (!_ap.m_8193_())
/* 92 */                 for (String criteria : _ap.m_8219_())
/* 93 */                   _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */              }
/*    */         
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AdvancementGojoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */