/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class KenjakuRightClickedOnEntityProcedure
/*    */ {
/*    */   public static void execute(Entity entity, Entity sourceentity) {
/* 12 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 14 */     if (entity.getPersistentData().m_128459_("cnt_target") < 6.0D && 
/* 15 */       sourceentity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)sourceentity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1
/* 16 */         .m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:mastery_domain_expansion"))).m_8193_() && 
/* 17 */         sourceentity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)sourceentity;
/* 18 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:mastery_domain_amplification"));
/* 19 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 20 */         if (!_ap.m_8193_())
/* 21 */           for (String criteria : _ap.m_8219_())
/* 22 */             _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KenjakuRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */