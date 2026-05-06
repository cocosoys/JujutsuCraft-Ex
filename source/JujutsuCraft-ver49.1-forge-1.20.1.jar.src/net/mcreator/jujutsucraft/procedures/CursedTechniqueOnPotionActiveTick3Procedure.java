/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class CursedTechniqueOnPotionActiveTick3Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  11 */     if (entity == null)
/*     */       return; 
/*  13 */     double skill = 0.0D;
/*  14 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2000.0D);
/*  15 */     if (skill >= 2500.0D)
/*  16 */     { if (skill >= 2900.0D)
/*  17 */       { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  18 */           _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }  }
/*  19 */       else if (skill >= 2800.0D)
/*  20 */       { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  21 */           _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }  }
/*  22 */       else if (skill >= 2700.0D)
/*  23 */       { CursedTechniqueCrystalProcedure.execute(world, x, y, z, entity); }
/*  24 */       else if (skill >= 2600.0D)
/*  25 */       { CursedTechniqueRantaZeninProcedure.execute(world, x, y, z, entity); }
/*  26 */       else if (skill >= 2500.0D)
/*  27 */       { CursedTechniqueHazenokiProcedure.execute(world, x, y, z, entity); }
/*     */       
/*  29 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  30 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*     */        }
/*  32 */     else if (skill >= 2000.0D)
/*  33 */     { if (skill >= 2400.0D)
/*  34 */       { CursedTechniqueReggieStarProcedure.execute(world, x, y, z, entity); }
/*  35 */       else if (skill >= 2300.0D)
/*  36 */       { CursedTechniqueRozetsuProcedure.execute(world, x, y, z, entity); }
/*  37 */       else if (skill >= 2200.0D)
/*  38 */       { CursedTechniqueCombatProcedure.execute(world, x, y, z, entity); }
/*  39 */       else if (skill >= 2100.0D)
/*  40 */       { CursedTechniqueKaoriProcedure.execute(world, entity); }
/*  41 */       else if (skill >= 2000.0D)
/*  42 */       { CursedTechniqueInoProcedure.execute(world, x, y, z, entity); }
/*     */       
/*  44 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  45 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*     */        }
/*  47 */     else if (skill >= 1500.0D)
/*  48 */     { if (skill >= 1900.0D)
/*  49 */       { CursedTechniqueYorozuProcedure.execute(world, x, y, z, entity); }
/*  50 */       else if (skill >= 1800.0D)
/*  51 */       { CursedTechniqueTakakoUroProcedure.execute(world, x, y, z, entity); }
/*  52 */       else if (skill >= 1700.0D)
/*  53 */       { CursedTechniqueDhruvProcedure.execute(world, x, y, z, entity); }
/*  54 */       else if (skill >= 1600.0D)
/*  55 */       { CursedTechniqueNishimiyaProcedure.execute(world, x, y, z, entity); }
/*  56 */       else if (skill >= 1500.0D)
/*  57 */       { CursedTechniqueJunpeProcedure.execute(world, x, y, z, entity); }
/*     */       
/*  59 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  60 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*     */        }
/*  62 */     else if (skill >= 1000.0D)
/*  63 */     { if (skill >= 1400.0D)
/*  64 */       { CursedTechniqueKugisakiProcedure.execute(world, x, y, z, entity); }
/*  65 */       else if (skill >= 1300.0D)
/*  66 */       { CursedTechniqueYagaProcedure.execute(world, x, y, z, entity); }
/*  67 */       else if (skill >= 1200.0D)
/*  68 */       { CursedTechniqueChojuroProcedure.execute(world, x, y, z, entity); }
/*  69 */       else if (skill >= 1100.0D)
/*  70 */       { CursedTechniqueKusakabeProcedure.execute(world, x, y, z, entity); }
/*  71 */       else if (skill >= 1000.0D)
/*  72 */       { CursedTechniqueMiguelProcedure.execute(world, x, y, z, entity); }
/*     */       
/*  74 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  75 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*     */        }
/*  77 */     else if (skill >= 500.0D)
/*  78 */     { if (skill >= 900.0D)
/*  79 */       { CursedTechniqueHakariProcedure.execute(world, x, y, z, entity); }
/*  80 */       else if (skill >= 800.0D)
/*  81 */       { CursedTechniqueAngelProcedure.execute(world, x, y, z, entity); }
/*  82 */       else if (skill >= 700.0D)
/*  83 */       { CursedTechniqueHigurumaProcedure.execute(world, x, y, z, entity); }
/*  84 */       else if (skill >= 600.0D)
/*  85 */       { CursedTechniqueOgiProcedure.execute(world, x, y, z, entity); }
/*  86 */       else if (skill >= 500.0D)
/*  87 */       { CursedTechniqueSmallpoxDeityProcedure.execute(world, x, y, z, entity); }
/*     */       
/*  89 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  90 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*     */       
/*     */        }
/*  93 */     else if (skill >= 400.0D)
/*  94 */     { CursedTechniqueUraumeProcedure.execute(world, x, y, z, entity); }
/*  95 */     else if (skill >= 300.0D)
/*  96 */     { CursedTechniqueKurourushiProcedure.execute(world, x, y, z, entity); }
/*  97 */     else if (skill >= 200.0D)
/*  98 */     { CursedTechniqueJjnichiProcedure.execute(world, x, y, z, entity); }
/*  99 */     else if (skill >= 100.0D)
/* 100 */     { CursedTechniqueItadoriProcedure.execute(world, x, y, z, entity); }
/* 101 */     else if (skill >= 0.0D)
/* 102 */     { CursedTechniqueTodoProcedure.execute(world, x, y, z, entity); }
/*     */     
/* 104 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 105 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueOnPotionActiveTick3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */