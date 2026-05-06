/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DieRikaProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 23 */     if (entity == null)
/*    */       return; 
/* 25 */     Entity entity_a = null;
/* 26 */     double timer = 0.0D;
/* 27 */     double dis = 0.0D;
/* 28 */     double old_cool = 0.0D;
/* 29 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D && 
/* 30 */       LogicOwnerExistProcedure.execute(world, entity)) {
/* 31 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 32 */       if (entity.getPersistentData().m_128459_("friend_num") == entity_a.getPersistentData().m_128459_("friend_num")) {
/* 33 */         if (entity instanceof net.mcreator.jujutsucraft.entity.MoonDregsEntity) {
/* 34 */           timer = 600.0D;
/* 35 */         } else if (entity instanceof net.mcreator.jujutsucraft.entity.ShikigamiHeterocephalusGlaberEntity) {
/* 36 */           timer = 600.0D;
/* 37 */         } else if (entity instanceof net.mcreator.jujutsucraft.entity.ShikigamiPterosaurEntity) {
/* 38 */           timer = 400.0D;
/*    */         }
/* 40 */         else if (entity instanceof net.mcreator.jujutsucraft.entity.GarudaEntity || entity instanceof net.mcreator.jujutsucraft.entity.GarudaBallEntity) {
/* 41 */           timer = (entity.getPersistentData().m_128459_("despawn_flag") == 2.0D) ? 200.0D : 400.0D;
/*    */         } else {
/* 43 */           timer = (entity.getPersistentData().m_128459_("despawn_flag") == 2.0D) ? Math.max(200.0D, Math.min(entity.getPersistentData().m_128459_("cnt_connect") * 1.0D, 3600.0D)) : 3600.0D;
/*    */         } 
/*    */         
/* 46 */         if (entity_a instanceof Player) { Player _plr = (Player)entity_a; if ((_plr.m_150110_()).f_35937_)
/* 47 */             timer = 20.0D;  }
/*    */         
/* 49 */         old_cool = entity_a.getPersistentData().m_128459_("COOLDOWN_TICKS");
/* 50 */         if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 51 */             _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), (int)Math.round(timer), 0, false, false));  }
/* 52 */          entity_a.getPersistentData().m_128347_("COOLDOWN_TICKS", old_cool);
/* 53 */         if (entity instanceof net.mcreator.jujutsucraft.entity.RikaEntity && 
/* 54 */           entity.getPersistentData().m_128459_("despawn_flag") == 1.0D && 
/* 55 */           entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 56 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_curseis_lifted"));
/* 57 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 58 */           if (!_ap.m_8193_())
/* 59 */             for (String criteria : _ap.m_8219_())
/* 60 */               _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */       
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DieRikaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */