/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueUraumeProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     double level = 0.0D;
/* 14 */     double skill = 0.0D;
/* 15 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2400.0D);
/* 16 */     if (skill == 5.0D)
/* 17 */     { IceSpearSkillProcedure.execute(world, entity); }
/* 18 */     else if (skill == 6.0D)
/* 19 */     { UraumeSkill1Procedure.execute(world, entity); }
/* 20 */     else if (skill == 8.0D)
/* 21 */     { FrostCalmProcedure.execute(world, entity); }
/* 22 */     else if (skill == 9.0D)
/* 23 */     { IcefallProcedure.execute(world, entity); }
/* 24 */     else if (skill == 20.0D)
/* 25 */     { OtherDomainExpansionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 27 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 28 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueUraumeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */