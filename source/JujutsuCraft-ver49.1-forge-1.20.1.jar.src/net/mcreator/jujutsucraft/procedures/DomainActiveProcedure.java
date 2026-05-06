/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class DomainActiveProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  8 */     if (entity == null)
/*    */       return; 
/* 10 */     double skill_domain = 0.0D;
/* 11 */     skill_domain = entity.getPersistentData().m_128459_("skill_domain");
/* 12 */     if (skill_domain <= 10.0D) {
/* 13 */       if (skill_domain == 1.0D) {
/* 14 */         MalevolentShrineActiveProcedure.execute(world, entity);
/* 15 */       } else if (skill_domain == 2.0D) {
/* 16 */         UnlimitedVoidActiveProcedure.execute(world, entity);
/* 17 */       } else if (skill_domain == 4.0D) {
/* 18 */         CoffinoftheIronMountainActiveProcedure.execute(world, entity);
/* 19 */       } else if (skill_domain == 5.0D) {
/* 20 */         AuthenticMutualLoveActiveProcedure.execute(world, x, y, z, entity);
/* 21 */       } else if (skill_domain == 6.0D) {
/* 22 */         ChimeraShadowGardenActiveProcedure.execute(world, x, y, z, entity);
/* 23 */       } else if (skill_domain == 7.0D) {
/* 24 */         KashimoDomainActiveProcedure.execute(world, entity);
/* 25 */       } else if (skill_domain == 8.0D) {
/* 26 */         HorizonOfTheCaptivatingSkandhaActiveProcedure.execute(world, entity);
/* 27 */       } else if (skill_domain == 9.0D) {
/* 28 */         TsukumoDomainExpansionActiveProcedure.execute(world, entity);
/* 29 */       } else if (skill_domain == 10.0D) {
/* 30 */         ChosoDomainActiveProcedure.execute(world, entity);
/*    */       } 
/* 32 */     } else if (skill_domain <= 20.0D) {
/* 33 */       if (skill_domain == 11.0D) {
/* 34 */         MeimeiDomainActiveProcedure.execute(world, entity);
/* 35 */       } else if (skill_domain == 13.0D) {
/* 36 */         NanamiDomainExpansionActiveProcedure.execute(world, entity);
/* 37 */       } else if (skill_domain == 14.0D) {
/* 38 */         CeremonialSeaofLightActiveProcedure.execute(world, x, y, z, entity);
/* 39 */       } else if (skill_domain == 15.0D) {
/* 40 */         SelfEmbodimentOfPerfectionActiveProcedure.execute(world, entity);
/* 41 */       } else if (skill_domain == 18.0D) {
/* 42 */         WombProfusionActiveProcedure.execute(world, entity);
/* 43 */       } else if (skill_domain == 19.0D) {
/* 44 */         TimeCellMoonPalaceActiveProcedure.execute(world, entity);
/* 45 */       } else if (skill_domain == 20.0D) {
/* 46 */         DomainExpansionTodoActiveProcedure.execute(world, entity);
/*    */       } 
/* 48 */     } else if (skill_domain <= 30.0D) {
/* 49 */       if (skill_domain == 21.0D) {
/* 50 */         ItadoriDomainActiveProcedure.execute(world, entity);
/* 51 */       } else if (skill_domain == 23.0D) {
/* 52 */         KurourushiDomainExpansionActiveProcedure.execute(world, entity);
/* 53 */       } else if (skill_domain == 24.0D) {
/* 54 */         UraumeDomainActiveProcedure.execute(world, entity);
/* 55 */       } else if (skill_domain == 25.0D) {
/* 56 */         GraveyardDomainActiveProcedure.execute(world, entity);
/* 57 */       } else if (skill_domain == 26.0D) {
/* 58 */         OgiDomainActiveProcedure.execute(world, x, y, z, entity);
/* 59 */       } else if (skill_domain == 27.0D) {
/* 60 */         DeadlySentencingActiveProcedure.execute(world, x, y, z, entity);
/* 61 */       } else if (skill_domain == 29.0D) {
/* 62 */         IdleDeathGambleActiveProcedure.execute(world, entity);
/*    */       } 
/* 64 */     } else if (skill_domain <= 40.0D) {
/* 65 */       if (skill_domain == 35.0D) {
/* 66 */         JunpeiDomainExpansionActiveProcedure.execute(world, entity);
/* 67 */       } else if (skill_domain == 36.0D) {
/* 68 */         NishimiyaDomainExpansionActiveProcedure.execute(world, entity);
/* 69 */       } else if (skill_domain == 40.0D) {
/* 70 */         TakumaInoDomainExpansionActiveProcedure.execute(world, entity);
/*    */       } 
/* 72 */     } else if (skill_domain <= 50.0D && 
/* 73 */       skill_domain == 43.0D) {
/* 74 */       RozetsuDomainExpansionActiveProcedure.execute(world, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */