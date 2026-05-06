/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueItadoriProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     String STR1 = "";
/* 14 */     double level = 0.0D;
/* 15 */     double x_pos = 0.0D;
/* 16 */     double power = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     double skill = 0.0D;
/* 20 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2100.0D);
/* 21 */     if (skill == 5.0D)
/* 22 */     { DivergentFistProcedure.execute(world, x, y, z, entity); }
/* 23 */     else if (skill == 6.0D)
/* 24 */     { Attack4ConsecutiveAttacksProcedure.execute(world, entity); }
/* 25 */     else if (skill == 8.0D)
/* 26 */     { CleaveProcedure.execute(world, entity); }
/* 27 */     else if (skill == 13.0D)
/* 28 */     { PiercingBloodProcedure.execute(world, x, y, z, entity); }
/* 29 */     else if (skill == 14.0D)
/* 30 */     { SuperNovaItadoriProcedure.execute(world, x, y, z, entity); }
/* 31 */     else if (skill == 18.0D)
/* 32 */     { DeepConcentrationItadoriProcedure.execute(world, x, y, z, entity); }
/* 33 */     else if (skill == 19.0D)
/* 34 */     { TransformToSukunaProcedure.execute(world, x, y, z, entity); }
/* 35 */     else if (skill == 20.0D)
/* 36 */     { ItadoriDomainExpansionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 38 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 39 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueItadoriProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */