/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.ClipContext;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class WeaponNanamiRightClickedInAirProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 20 */     if (entity == null)
/*    */       return; 
/* 22 */     boolean success = false;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 27 */     Vec3 _center = new Vec3(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(6.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(6.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(6.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
/* 28 */     List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(6.0D), e -> true);
/* 29 */     for (Entity entityiterator : _entfound) {
/* 30 */       if (entity != entityiterator && 
/* 31 */         LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 32 */         success = true;
/* 33 */         if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 34 */             _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.SPECIAL.get(), 60, 0, false, false));  }
/*    */         
/* 36 */         Entity _ent = entity;
/* 37 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 38 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/* 39 */                 .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent
/* 40 */                 .m_5446_(), _ent.m_9236_().m_7654_(), _ent), "particle jujutsucraft:particle_nanami_1 " + entityiterator
/* 41 */               .m_20185_() + " " + entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D + " " + entityiterator.m_20189_() + " " + entityiterator
/* 42 */               .m_20205_() * 0.5D + " " + entityiterator.m_20206_() * 0.5D + " " + entityiterator.m_20205_() * 0.5D + " 0 " + 
/* 43 */               Math.round(Math.sqrt((entityiterator.m_20205_() + entityiterator.m_20206_()))) + " force @s");
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 50 */     if (success && 
/* 51 */       entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 52 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.SPECIAL.get(), 60, 1, false, false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WeaponNanamiRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */