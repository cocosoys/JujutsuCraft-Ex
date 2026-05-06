/*    */ package net.mcreator.jujutsucraft.entity;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.PathfinderMob;
/*    */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
/*    */ import net.minecraft.world.level.Level;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends MeleeAttackGoal
/*    */ {
/*    */   null(PathfinderMob arg0, double arg1, boolean arg2) {
/* 69 */     super(arg0, arg1, arg2);
/*    */   }
/*    */   protected double m_6639_(LivingEntity entity) {
/* 72 */     return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8036_() {
/* 77 */     double x = CursedSpiritGrade319Entity.this.m_20185_();
/* 78 */     double y = CursedSpiritGrade319Entity.this.m_20186_();
/* 79 */     double z = CursedSpiritGrade319Entity.this.m_20189_();
/* 80 */     CursedSpiritGrade319Entity cursedSpiritGrade319Entity = CursedSpiritGrade319Entity.this;
/* 81 */     Level world = CursedSpiritGrade319Entity.this.m_9236_();
/* 82 */     return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade319Entity));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade319Entity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */