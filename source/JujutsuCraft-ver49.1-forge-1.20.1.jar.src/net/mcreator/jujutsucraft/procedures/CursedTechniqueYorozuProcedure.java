/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueYorozuProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double level = 0.0D;
/* 16 */     double skill = 0.0D;
/* 17 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 3900.0D);
/* 18 */     if (skill == 5.0D)
/* 19 */     { AttackOverheadProcedure.execute(world, x, y, z, entity); }
/* 20 */     else if (skill == 6.0D)
/* 21 */     { AttackSpeedProcedure.execute(world, x, y, z, entity); }
/* 22 */     else if (skill == 7.0D)
/* 23 */     { AttackJumpProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 25 */     else if (skill == 8.0D)
/* 26 */     { TechniqueLiquidArrowProcedure.execute(world, entity); }
/* 27 */     else if (skill == 9.0D)
/* 28 */     { TechniqueNeedleProcedure.execute(world, entity); }
/* 29 */     else if (skill == 12.0D)
/* 30 */     { TechniqueLiquidMetalProcedure.execute(world, entity); }
/* 31 */     else if (skill == 14.0D)
/* 32 */     { TechniqueInsectArmorProcedure.execute(world, x, y, z, entity); }
/* 33 */     else if (skill == 15.0D)
/* 34 */     { TechniqueTrueSphereProcedure.execute(world, entity); }
/* 35 */     else if (skill == 20.0D)
/* 36 */     { ThreefoldAfflictionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 38 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 39 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */ 
/*    */     
/* 42 */     if (entity.getPersistentData().m_128459_("skill") == 0.0D && 
/* 43 */       entity instanceof net.minecraft.world.entity.player.Player) {
/*    */       
/* 45 */       boolean _setval = true;
/* 46 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 51 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueYorozuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */