/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueYagaProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     double level = 0.0D;
/* 14 */     double skill = 0.0D;
/* 15 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 3300.0D);
/* 16 */     if (skill == 6.0D)
/* 17 */     { DollTackleProcedure.execute(world, entity); }
/* 18 */     else if (skill == 10.0D)
/* 19 */     { SummonDollsRainProcedure.execute(world, entity); }
/* 20 */     else if (skill == 15.0D)
/* 21 */     { SummonDollRainGiantProcedure.execute(world, x, y, z, entity); }
/* 22 */     else if (skill == 20.0D)
/* 23 */     { OtherDomainExpansionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 25 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 26 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueYagaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */