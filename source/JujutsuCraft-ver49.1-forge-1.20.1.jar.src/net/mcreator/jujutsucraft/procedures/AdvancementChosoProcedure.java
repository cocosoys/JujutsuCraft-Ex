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
/*    */ public class AdvancementChosoProcedure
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
/* 33 */     if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 10.0D || ((JujutsucraftModVariables.PlayerVariables)entity
/* 34 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 10.0D) {
/* 35 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 36 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_blood_manipulation"));
/* 37 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 38 */         if (!_ap.m_8193_())
/* 39 */           for (String criteria : _ap.m_8219_()) {
/* 40 */             _player.m_8960_().m_135988_(_adv, criteria);
/*    */           }  }
/*    */       
/* 43 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)entity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1
/* 44 */           .m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_blood_manipulation"))).m_8193_() && 
/* 45 */           entity instanceof ServerPlayer) { ServerPlayer _plr2 = (ServerPlayer)entity; if (_plr2.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr2
/* 46 */             .m_8960_().m_135996_(_plr2.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_3"))).m_8193_()) {
/* 47 */             if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 48 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_flowing_red_scale"));
/* 49 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 50 */               if (!_ap.m_8193_())
/* 51 */                 for (String criteria : _ap.m_8219_()) {
/* 52 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*    */                 }  }
/*    */             
/* 55 */             if (entity instanceof ServerPlayer) { ServerPlayer _plr4 = (ServerPlayer)entity; if (_plr4.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr4
/* 56 */                 .m_8960_().m_135996_(_plr4.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2_semi"))).m_8193_()) {
/* 57 */                 if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 58 */                   Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_convergence"));
/* 59 */                   AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 60 */                   if (!_ap.m_8193_())
/* 61 */                     for (String criteria : _ap.m_8219_()) {
/* 62 */                       _player.m_8960_().m_135988_(_adv, criteria);
/*    */                     }  }
/*    */                 
/* 65 */                 if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 66 */                   Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_piercing_blood"));
/* 67 */                   AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 68 */                   if (!_ap.m_8193_())
/* 69 */                     for (String criteria : _ap.m_8219_()) {
/* 70 */                       _player.m_8960_().m_135988_(_adv, criteria);
/*    */                     }  }
/*    */                 
/* 73 */                 if (entity instanceof ServerPlayer) { ServerPlayer _plr7 = (ServerPlayer)entity; if (_plr7.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr7
/* 74 */                     .m_8960_().m_135996_(_plr7.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1"))).m_8193_()) {
/* 75 */                     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 76 */                       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_supernova"));
/* 77 */                       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 78 */                       if (!_ap.m_8193_())
/* 79 */                         for (String criteria : _ap.m_8219_()) {
/* 80 */                           _player.m_8960_().m_135988_(_adv, criteria);
/*    */                         }  }
/*    */                     
/* 83 */                     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 84 */                       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_blood_wave"));
/* 85 */                       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 86 */                       if (!_ap.m_8193_())
/* 87 */                         for (String criteria : _ap.m_8219_())
/* 88 */                           _player.m_8960_().m_135988_(_adv, criteria);   }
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


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AdvancementChosoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */