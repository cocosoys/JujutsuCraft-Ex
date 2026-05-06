/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueHigurumaProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double level = 0.0D;
/* 16 */     double skill = 0.0D;
/* 17 */     boolean have_gavel = false;
/* 18 */     ItemStack item_mainHand = ItemStack.f_41583_;
/* 19 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 2700.0D);
/* 20 */     LivingEntity _livEnt = (LivingEntity)entity; item_mainHand = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 21 */     have_gavel = (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL.get() || item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get() || item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get());
/* 22 */     if (skill == 5.0D)
/* 23 */     { GetGavelProcedure.execute(world, x, y, z, entity);
/* 24 */       entity.getPersistentData().m_128347_("skill", 0.0D); }
/* 25 */     else if (skill == 6.0D || skill == 7.0D)
/* 26 */     { if (skill == 6.0D) {
/* 27 */         AttackJumpProcedure.execute(world, x, y, z, entity);
/*    */       } else {
/* 29 */         if (entity.getPersistentData().m_128459_("cnt1") == 0.0D) {
/* 30 */           if (!have_gavel) {
/* 31 */             GetGavelProcedure.execute(world, x, y, z, entity);
/*    */           }
/* 33 */           for (int index0 = 0; index0 < 5; index0++) {
/* 34 */             LivingEntity livingEntity = (LivingEntity)entity; item_mainHand = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 35 */             if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/*    */               break;
/*    */             }
/* 38 */             GavelRightClicked2Procedure.execute(world, x, y, z, entity);
/*    */           } 
/*    */         } 
/* 41 */         GavelThrowingProcedure.execute(world, entity);
/*    */       }  }
/* 43 */     else if (skill == 8.0D || skill == 9.0D)
/* 44 */     { if (!have_gavel) {
/* 45 */         GetGavelProcedure.execute(world, x, y, z, entity);
/*    */       }
/* 47 */       for (int index1 = 0; index1 < 5; index1++) {
/* 48 */         LivingEntity livingEntity = (LivingEntity)entity; item_mainHand = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 49 */         if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get()) {
/*    */           break;
/*    */         }
/* 52 */         GavelRightClicked2Procedure.execute(world, x, y, z, entity);
/*    */       } 
/* 54 */       if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get()) {
/* 55 */         LivingEntity livingEntity = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41784_().m_128347_("Reach", 0.75D + entity.getPersistentData().m_128459_("cnt1") * 0.2D);
/* 56 */         if (skill == 8.0D) {
/* 57 */           AttackContinueHigurumaProcedure.execute(world, entity);
/*    */         } else {
/* 59 */           AttackContinueHigurumaProcedure.execute(world, entity);
/*    */         } 
/* 61 */         livingEntity = (LivingEntity)entity; SetAttributeMainhandProcedure.execute((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_);
/*    */       } else {
/* 63 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */       }  }
/* 65 */     else if (skill == 10.0D || skill == 11.0D)
/* 66 */     { if (!have_gavel) {
/* 67 */         GetGavelProcedure.execute(world, x, y, z, entity);
/*    */       }
/* 69 */       for (int index2 = 0; index2 < 5; index2++) {
/* 70 */         LivingEntity livingEntity = (LivingEntity)entity; item_mainHand = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 71 */         if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get()) {
/*    */           break;
/*    */         }
/* 74 */         GavelRightClicked2Procedure.execute(world, x, y, z, entity);
/*    */       } 
/* 76 */       if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get()) {
/* 77 */         if (skill == 10.0D) {
/* 78 */           AttackStrongMahitoProcedure.execute(world, x, y, z, entity);
/*    */         } else {
/* 80 */           AttackOverheadHigurumaProcedure.execute(world, x, y, z, entity);
/*    */         } 
/*    */       } else {
/* 83 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */       }  }
/* 85 */     else if (skill == 19.0D)
/* 86 */     { SkillJudgementProcedure.execute(world, x, y, z, entity); }
/* 87 */     else if (skill == 20.0D)
/* 88 */     { DeadlySentencingProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 90 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 91 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueHigurumaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */