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
/*    */ class null
/*    */   extends MeleeAttackGoal
/*    */ {
/*    */   null(PathfinderMob arg0, double arg1, boolean arg2) {
/* 67 */     super(arg0, arg1, arg2);
/*    */   }
/*    */   protected double m_6639_(LivingEntity entity) {
/* 70 */     return (this.f_25540_.m_20205_() * this.f_25540_.m_20205_() + entity.m_20205_());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8036_() {
/* 75 */     double x = CursedSpiritGrade313Entity.this.m_20185_();
/* 76 */     double y = CursedSpiritGrade313Entity.this.m_20186_();
/* 77 */     double z = CursedSpiritGrade313Entity.this.m_20189_();
/* 78 */     CursedSpiritGrade313Entity cursedSpiritGrade313Entity = CursedSpiritGrade313Entity.this;
/* 79 */     Level world = CursedSpiritGrade313Entity.this.m_9236_();
/* 80 */     return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade313Entity));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade313Entity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */