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
/*    */ class null
/*    */   extends MeleeAttackGoal
/*    */ {
/*    */   null(PathfinderMob arg0, double arg1, boolean arg2) {
/* 64 */     super(arg0, arg1, arg2);
/*    */   }
/*    */   protected double m_6639_(LivingEntity entity) {
/* 67 */     return 0.0D;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8036_() {
/* 72 */     double x = CursedSpiritGrade312Entity.this.m_20185_();
/* 73 */     double y = CursedSpiritGrade312Entity.this.m_20186_();
/* 74 */     double z = CursedSpiritGrade312Entity.this.m_20189_();
/* 75 */     CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/* 76 */     Level world = CursedSpiritGrade312Entity.this.m_9236_();
/* 77 */     return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade312Entity));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade312Entity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */