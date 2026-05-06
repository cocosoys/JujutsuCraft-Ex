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
/*    */ public class AdvancementMegumiProcedure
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
/* 33 */     if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 6.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 34 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 6.0D) {
/* 35 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 36 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_ten_shadows_technique"));
/* 37 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 38 */         if (!_ap.m_8193_())
/* 39 */           for (String criteria : _ap.m_8219_()) {
/* 40 */             _player.m_8960_().m_135988_(_adv, criteria);
/*    */           }  }
/*    */       
/* 43 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)entity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1
/* 44 */           .m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_ten_shadows_technique"))).m_8193_()) {
/* 45 */           if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 46 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_divine_dogs"));
/* 47 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 48 */             if (!_ap.m_8193_())
/* 49 */               for (String criteria : _ap.m_8219_()) {
/* 50 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*    */               }  }
/*    */           
/* 53 */           if (entity instanceof ServerPlayer) { ServerPlayer _plr3 = (ServerPlayer)entity; if (_plr3.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr3
/* 54 */               .m_8960_().m_135996_(_plr3.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2_semi"))).m_8193_()) {
/* 55 */               if (entity instanceof ServerPlayer) { ServerPlayer _plr4 = (ServerPlayer)entity; if (_plr4.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr4
/* 56 */                   .m_8960_().m_135996_(_plr4.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_nue"))).m_8193_() && 
/* 57 */                   entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 58 */                   Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_nue_titan"));
/* 59 */                   AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 60 */                   if (!_ap.m_8193_())
/* 61 */                     for (String criteria : _ap.m_8219_()) {
/* 62 */                       _player.m_8960_().m_135988_(_adv, criteria);
/*    */                     }  }
/*    */                  }
/*    */               
/* 66 */               if (entity instanceof ServerPlayer) { ServerPlayer _plr6 = (ServerPlayer)entity; if (_plr6.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr6
/* 67 */                   .m_8960_().m_135996_(_plr6.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1_semi"))).m_8193_()) {
/* 68 */                   if (entity instanceof ServerPlayer) { ServerPlayer _plr7 = (ServerPlayer)entity; if (_plr7.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr7
/* 69 */                       .m_8960_().m_135996_(_plr7.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_max_elephant"))).m_8193_() && 
/* 70 */                       entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 71 */                       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_max_elephant_piercing_blood"));
/* 72 */                       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 73 */                       if (!_ap.m_8193_())
/* 74 */                         for (String criteria : _ap.m_8219_()) {
/* 75 */                           _player.m_8960_().m_135988_(_adv, criteria);
/*    */                         }  }
/*    */                      }
/*    */                   
/* 79 */                   if (entity instanceof ServerPlayer) { ServerPlayer _plr9 = (ServerPlayer)entity; if (_plr9.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr9
/* 80 */                       .m_8960_().m_135996_(_plr9.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_mahoraga"))).m_8193_() && 
/* 81 */                       entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 82 */                       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_mahoraga_wheel"));
/* 83 */                       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 84 */                       if (!_ap.m_8193_())
/* 85 */                         for (String criteria : _ap.m_8219_())
/* 86 */                           _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */                      }
/*    */                 
/*    */                 }  }
/*    */             
/*    */             }  }
/*    */         
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AdvancementMegumiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */