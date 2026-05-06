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
/*    */ 
/*    */ public class EffectCursedSpeech1Procedure
/*    */ {
/*    */   public static void execute(Entity entity, Entity entityiterator) {
/* 16 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 18 */     String message = "";
/* 19 */     double x_pos = 0.0D;
/* 20 */     double y_pos = 0.0D;
/* 21 */     double z_pos = 0.0D;
/* 22 */     double effect = 0.0D;
/* 23 */     x_pos = entityiterator.m_20185_();
/* 24 */     y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 25 */     z_pos = entityiterator.m_20189_();
/*    */     
/* 27 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/* 28 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/* 29 */      entity.getPersistentData().m_128379_("attack", false);
/* 30 */     entityiterator.getPersistentData().m_128347_("Damage", 0.0D);
/* 31 */     entityiterator.getPersistentData().m_128347_("skill", -1000.0D);
/* 32 */     if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 33 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get(), 20, 0, false, false));  }
/* 34 */      entityiterator.getPersistentData().m_128347_("skill", -1000.0D);
/*    */ 
/*    */     
/* 37 */     Entity _ent = entityiterator;
/* 38 */     if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 39 */       _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 40 */             .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound jujutsucraft:tinnitus master @s");
/*    */     }
/*    */     
/* 43 */     if (entityiterator instanceof net.minecraft.world.entity.player.Player) {
/* 44 */       message = "NULL";
/* 45 */       effect = entity.getPersistentData().m_128459_("effect");
/* 46 */       if (effect == 305.0D) {
/* 47 */         message = Component.m_237115_("jujutsu.technique.explode").getString();
/* 48 */       } else if (effect == 306.0D) {
/* 49 */         message = Component.m_237115_("jujutsu.technique.get_crushed").getString();
/* 50 */       } else if (effect == 307.0D) {
/* 51 */         message = Component.m_237115_("jujutsu.technique.crumble_away").getString();
/* 52 */       } else if (effect == 308.0D) {
/* 53 */         message = Component.m_237115_("jujutsu.technique.dont_move").getString();
/* 54 */       } else if (effect == 309.0D) {
/* 55 */         message = Component.m_237115_("jujutsu.technique.blast_away").getString();
/*    */       } 
/* 57 */       if (!message.equals("NULL")) {
/*    */         
/* 59 */         _ent = entity;
/* 60 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 61 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 62 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "tell " + entityiterator.m_5446_().getString() + " " + message); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeech1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */