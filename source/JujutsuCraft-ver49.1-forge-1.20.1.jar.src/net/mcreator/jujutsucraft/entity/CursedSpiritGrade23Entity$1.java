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
/*    */ class null
/*    */   extends MeleeAttackGoal
/*    */ {
/*    */   null(PathfinderMob arg0, double arg1, boolean arg2) {
/* 66 */     super(arg0, arg1, arg2);
/*    */   }
/*    */   protected double m_6639_(LivingEntity entity) {
/* 69 */     return 0.0D;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8036_() {
/* 74 */     double x = CursedSpiritGrade23Entity.this.m_20185_();
/* 75 */     double y = CursedSpiritGrade23Entity.this.m_20186_();
/* 76 */     double z = CursedSpiritGrade23Entity.this.m_20189_();
/* 77 */     CursedSpiritGrade23Entity cursedSpiritGrade23Entity = CursedSpiritGrade23Entity.this;
/* 78 */     Level world = CursedSpiritGrade23Entity.this.m_9236_();
/* 79 */     return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade23Entity));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade23Entity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */