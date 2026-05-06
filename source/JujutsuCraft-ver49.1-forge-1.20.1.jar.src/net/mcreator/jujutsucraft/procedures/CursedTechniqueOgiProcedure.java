/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueOgiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     double level = 0.0D;
/* 14 */     double skill = 0.0D;
/* 15 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2600.0D);
/* 16 */     if (skill != 20.0D) {
/* 17 */       LivingEntity livingEntity1 = (LivingEntity)entity, _livEnt = (LivingEntity)entity; entity.getPersistentData().m_128347_("cnt10", 1.5D * (1.0F - ((entity instanceof LivingEntity) ? livingEntity1.m_21223_() : -1.0F) / ((entity instanceof LivingEntity) ? _livEnt.m_21233_() : -1.0F)));
/*    */     } 
/* 19 */     if (skill == 5.0D)
/* 20 */     { TechniqueBlazingCourageProcedure.execute(world, x, y, z, entity); }
/* 21 */     else if (skill == 11.0D)
/* 22 */     { TechniqueOgi1Procedure.execute(world, x, y, z, entity); }
/* 23 */     else if (skill == 12.0D)
/* 24 */     { TechniqueOgi2Procedure.execute(world, x, y, z, entity); }
/* 25 */     else if (skill == 13.0D)
/* 26 */     { TechniqueOgi3Procedure.execute(world, x, y, z, entity); }
/* 27 */     else if (skill == 14.0D)
/* 28 */     { TechniqueOgi4Procedure.execute(world, x, y, z, entity); }
/* 29 */     else if (skill == 15.0D)
/* 30 */     { TechniqueOgi5Procedure.execute(world, x, y, z, entity); }
/* 31 */     else if (skill == 19.0D)
/* 32 */     { TechniqueOgi9Procedure.execute(world, x, y, z, entity); }
/* 33 */     else if (skill == 20.0D)
/* 34 */     { OtherDomainExpansionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 36 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 37 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueOgiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */