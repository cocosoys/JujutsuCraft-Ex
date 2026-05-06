/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueOnPotionActivetick2Procedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     double skill = 0.0D;
/* 14 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 1000.0D);
/* 15 */     if (skill >= 500.0D)
/* 16 */     { if (skill >= 1000.0D)
/* 17 */       { CursedTechniqueOnPotionActiveTick3Procedure.execute(world, x, y, z, entity); }
/* 18 */       else if (skill >= 900.0D)
/* 19 */       { CursedTechniqueNaoyaProcedure.execute(world, x, y, z, entity); }
/* 20 */       else if (skill >= 800.0D)
/* 21 */       { CursedTechniqueGetoProcedure.execute(world, x, y, z, entity); }
/* 22 */       else if (skill >= 700.0D)
/* 23 */       { CursedTechniqueTakabaProcedure.execute(world, x, y, z, entity); }
/* 24 */       else if (skill >= 600.0D)
/* 25 */       { CursedTechniqueMahoragaProcedure.execute(world, x, y, z, entity); }
/* 26 */       else if (skill >= 500.0D)
/* 27 */       { CursedTechniqueMahitoProcedure.execute(world, x, y, z, entity); }
/*    */       
/* 29 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 30 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */       
/*    */        }
/* 33 */     else if (skill >= 400.0D)
/* 34 */     { CursedTechniqueHanamiProcedure.execute(world, x, y, z, entity); }
/* 35 */     else if (skill >= 300.0D)
/* 36 */     { CursedTechniqueNanamiProcedure.execute(world, x, y, z, entity); }
/* 37 */     else if (skill >= 200.0D)
/* 38 */     { CursedTechniqueIshigoriProcedure.execute(world, x, y, z, entity); }
/* 39 */     else if (skill >= 100.0D)
/* 40 */     { CursedTehcniqueMeiMeiProcedure.execute(world, x, y, z, entity); }
/* 41 */     else if (skill >= 0.0D)
/* 42 */     { CursedTechniqueChosoProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 44 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 45 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueOnPotionActivetick2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */