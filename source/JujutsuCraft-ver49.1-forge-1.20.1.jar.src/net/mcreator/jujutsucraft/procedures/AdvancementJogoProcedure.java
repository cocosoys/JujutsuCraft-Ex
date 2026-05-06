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
/*    */ public class AdvancementJogoProcedure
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
/* 33 */     if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 4.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 34 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 4.0D) {
/* 35 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 36 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_jogo"));
/* 37 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 38 */         if (!_ap.m_8193_())
/* 39 */           for (String criteria : _ap.m_8219_()) {
/* 40 */             _player.m_8960_().m_135988_(_adv, criteria);
/*    */           }  }
/*    */       
/* 43 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)entity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1.m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_jogo"))).m_8193_() && 
/* 44 */           entity instanceof ServerPlayer) { ServerPlayer _plr2 = (ServerPlayer)entity; if (_plr2.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr2
/* 45 */             .m_8960_().m_135996_(_plr2.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2_semi"))).m_8193_()) {
/* 46 */             if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 47 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_disaster_flames"));
/* 48 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 49 */               if (!_ap.m_8193_())
/* 50 */                 for (String criteria : _ap.m_8219_()) {
/* 51 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*    */                 }  }
/*    */             
/* 54 */             if (entity instanceof ServerPlayer) { ServerPlayer _plr4 = (ServerPlayer)entity; if (_plr4.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr4
/* 55 */                 .m_8960_().m_135996_(_plr4.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_()) {
/* 56 */                 if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 57 */                   Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_flame_laser"));
/* 58 */                   AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 59 */                   if (!_ap.m_8193_())
/* 60 */                     for (String criteria : _ap.m_8219_()) {
/* 61 */                       _player.m_8960_().m_135988_(_adv, criteria);
/*    */                     }  }
/*    */                 
/* 64 */                 if (entity instanceof ServerPlayer) { ServerPlayer _plr6 = (ServerPlayer)entity; if (_plr6.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr6
/* 65 */                     .m_8960_().m_135996_(_plr6.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1_semi"))).m_8193_()) {
/* 66 */                     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 67 */                       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_lava_waves"));
/* 68 */                       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 69 */                       if (!_ap.m_8193_())
/* 70 */                         for (String criteria : _ap.m_8219_()) {
/* 71 */                           _player.m_8960_().m_135988_(_adv, criteria);
/*    */                         }  }
/*    */                     
/* 74 */                     if (entity instanceof ServerPlayer) { ServerPlayer _plr8 = (ServerPlayer)entity; if (_plr8.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr8
/* 75 */                         .m_8960_().m_135996_(_plr8.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1"))).m_8193_() && 
/* 76 */                         entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 77 */                         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_maximum_meteor"));
/* 78 */                         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 79 */                         if (!_ap.m_8193_())
/* 80 */                           for (String criteria : _ap.m_8219_())
/* 81 */                             _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */                        }
/*    */                   
/*    */                   }  }
/*    */               
/*    */               }  }
/*    */           
/*    */           }  }
/*    */          }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AdvancementJogoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */