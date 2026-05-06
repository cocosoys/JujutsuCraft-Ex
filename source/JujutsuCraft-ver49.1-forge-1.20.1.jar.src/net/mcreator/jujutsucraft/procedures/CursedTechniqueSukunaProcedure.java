/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueSukunaProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 11 */     if (entity == null)
/*    */       return; 
/* 13 */     double skill = 0.0D;
/* 14 */     skill = entity.getPersistentData().m_128459_("skill");
/* 15 */     if (skill <= 120.0D)
/* 16 */     { if (skill == 105.0D)
/* 17 */       { DismantleProcedure.execute(world, x, y, z, entity); }
/* 18 */       else if (skill == 106.0D)
/* 19 */       { CleaveProcedure.execute(world, entity); }
/* 20 */       else if (skill == 107.0D)
/* 21 */       { OpenProcedure.execute(world, entity); }
/* 22 */       else if (skill == 111.0D)
/* 23 */       { SkillSukunaCombo1Procedure.execute(world, x, y, z, entity); }
/* 24 */       else if (skill == 112.0D)
/* 25 */       { SkillSukunaCombo2Procedure.execute(world, x, y, z, entity); }
/* 26 */       else if (skill == 113.0D)
/* 27 */       { SkillSukunaCombo3Procedure.execute(world, x, y, z, entity); }
/* 28 */       else if (skill == 120.0D)
/* 29 */       { MalevolentShrineProcedure.execute(world, x, y, z, entity); }
/*    */       
/* 31 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 32 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */        }
/* 34 */     else if (skill >= 150.0D && skill < 200.0D)
/* 35 */     { if (skill < 160.0D)
/* 36 */       { if (skill == 150.0D)
/* 37 */         { ZonbaProcedure.execute(world, x, y, z, entity); }
/* 38 */         else if (skill == 151.0D)
/* 39 */         { TechniqueSkeleton1Procedure.execute(world, x, y, z, entity); }
/* 40 */         else if (skill == 152.0D)
/* 41 */         { TechniqueSkullProcedure.execute(world, x, y, z, entity); }
/* 42 */         else if (skill == 153.0D)
/* 43 */         { TechniqueScissorsProcedure.execute(world, entity); }
/* 44 */         else if (skill == 154.0D)
/* 45 */         { SkillEnergyWave2Procedure.execute(world, x, y, z, entity); }
/*    */         
/* 47 */         else if (skill == 155.0D)
/* 48 */         { TechniqueTamamonoMae1Procedure.execute(world, x, y, z, entity); }
/* 49 */         else if (skill == 156.0D)
/* 50 */         { TechniqueTamamonomae2Procedure.execute(world, x, y, z, entity); }
/* 51 */         else if (skill == 157.0D)
/* 52 */         { TechniqueFoxFireProcedure.execute(world, x, y, z, entity); }
/* 53 */         else if (skill == 158.0D)
/* 54 */         { AttackPiecingOxProcedure.execute(world, x, y, z, entity); }
/* 55 */         else if (skill == 159.0D)
/* 56 */         { TechniqueMucusProcedure.execute(world, x, y, z, entity); }
/*    */         
/* 58 */         else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 59 */           _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */         
/*    */          }
/* 62 */       else if (skill < 170.0D)
/* 63 */       { if (skill == 160.0D)
/* 64 */         { SkillGaneshaProcedure.execute(world, entity); }
/*    */         
/* 66 */         else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 67 */           _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */         
/*    */          }
/* 70 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 71 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */       
/*    */        }
/* 74 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 75 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueSukunaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */