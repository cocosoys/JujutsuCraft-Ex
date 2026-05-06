/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SetNoAIandInvulnerableProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ThrowingItemEntity) {
/*    */       
/* 17 */       Entity _ent = entity;
/* 18 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 19 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 20 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Invulnerable:1b}");
/*    */       }
/*    */     }
/*    */     else {
/*    */       
/* 25 */       Entity _ent = entity;
/* 26 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 27 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 28 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*    */       }
/*    */     } 
/*    */     
/* 32 */     if (entity instanceof net.mcreator.jujutsucraft.entity.EntityJacobsLadderCircleEntity)
/* 33 */       PlayAnimationEntity2Procedure.execute(entity, "spawned"); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetNoAIandInvulnerableProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */