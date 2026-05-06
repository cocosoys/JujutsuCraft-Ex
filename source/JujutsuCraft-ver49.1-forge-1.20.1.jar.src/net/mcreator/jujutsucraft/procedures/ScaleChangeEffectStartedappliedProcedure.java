/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class ScaleChangeEffectStartedappliedProcedure {
/*    */   public static void execute(Entity entity) {
/* 10 */     if (entity == null)
/*    */       return; 
/* 12 */     double size = 0.0D;
/* 13 */     if (!entity.getPersistentData().m_128471_("SCALE_NOCHANGE")) {
/* 14 */       entity.getPersistentData().m_128379_("SCALE_NOCHANGE", true);
/*    */       
/* 16 */       Entity _ent = entity;
/* 17 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 18 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 19 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale divide pehkui:height " + 1.0D + (Math.random() - 0.5D) * 0.01D + " @s");
/*    */       }
/*    */ 
/*    */       
/* 23 */       _ent = entity;
/* 24 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 25 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 26 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale divide pehkui:width " + 1.0D + (Math.random() - 0.5D) * 0.01D + " @s");
/*    */       }
/*    */       
/* 29 */       size = Math.max(entity.m_20206_(), entity.m_20205_()) * 0.75D;
/* 30 */       if (size > 0.0D) {
/*    */         
/* 32 */         _ent = entity;
/* 33 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 34 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 35 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale delay set pehkui:height 0 @s");
/*    */         }
/*    */ 
/*    */         
/* 39 */         _ent = entity;
/* 40 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 41 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 42 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale delay set pehkui:width 0 @s");
/*    */         }
/*    */ 
/*    */         
/* 46 */         _ent = entity;
/* 47 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 48 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 49 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale divide pehkui:height " + size + " @s");
/*    */         }
/*    */ 
/*    */         
/* 53 */         _ent = entity;
/* 54 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 55 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 56 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale divide pehkui:width " + size + " @s");
/*    */         }
/*    */ 
/*    */         
/* 60 */         _ent = entity;
/* 61 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 62 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 63 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale divide pehkui:height " + 1.0D + (Math.random() - 0.5D) * 0.01D + " @s");
/*    */         }
/*    */ 
/*    */         
/* 67 */         _ent = entity;
/* 68 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 69 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 70 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale divide pehkui:width " + 1.0D + (Math.random() - 0.5D) * 0.01D + " @s");
/*    */         }
/*    */       } 
/*    */       
/* 74 */       entity.getPersistentData().m_128347_("SCALE_EFFECT_NUM", size);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ScaleChangeEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */