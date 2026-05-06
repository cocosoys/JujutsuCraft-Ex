/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CursedTechniqueDhruvProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double level = 0.0D;
/* 20 */     double skill = 0.0D;
/* 21 */     double NUM_SUM = 0.0D;
/* 22 */     double NUM_SUM_TRUE = 0.0D;
/* 23 */     double NUM1 = 0.0D;
/* 24 */     boolean old_sneak = false;
/* 25 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 3700.0D);
/* 26 */     if (skill == 5.0D)
/* 27 */     { SkillDhruv1Procedure.execute(world, entity); }
/* 28 */     else if (skill == 6.0D)
/* 29 */     { SkillDhruv2Procedure.execute(world, entity); }
/* 30 */     else if (skill == 10.0D)
/* 31 */     { old_sneak = entity.m_6144_();
/* 32 */       entity.m_20260_(true);
/*    */       
/* 34 */       Vec3 _center = new Vec3(x, y, z);
/* 35 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(128.0D), e -> true);
/* 36 */       for (Entity entityiterator : _entfound) {
/* 37 */         if (entity != entityiterator && (
/* 38 */           entityiterator instanceof net.mcreator.jujutsucraft.entity.ShikigamiHeterocephalusGlaberEntity || entityiterator instanceof net.mcreator.jujutsucraft.entity.ShikigamiPterosaurEntity) && 
/* 39 */           entity.m_20149_().equals(entityiterator.getPersistentData().m_128461_("OWNER_UUID"))) {
/* 40 */           ShikigamiRightClickedOnEntityProcedure.execute(world, entityiterator, entity);
/*    */         }
/*    */       } 
/*    */ 
/*    */ 
/*    */       
/* 46 */       entity.m_20260_(old_sneak);
/* 47 */       entity.getPersistentData().m_128347_("skill", 0.0D); }
/* 48 */     else if (skill == 20.0D)
/* 49 */     { OtherDomainExpansionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 51 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 52 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueDhruvProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */