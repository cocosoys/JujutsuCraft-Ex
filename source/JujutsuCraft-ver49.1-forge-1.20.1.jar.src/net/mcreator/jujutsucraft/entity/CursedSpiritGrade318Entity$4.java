/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
/*     */ import net.minecraft.world.level.Level;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends LeapAtTargetGoal
/*     */ {
/*     */   null(Mob arg0, float arg1) {
/* 130 */     super(arg0, arg1);
/*     */   }
/*     */   public boolean m_8036_() {
/* 133 */     double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 134 */     double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 135 */     double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 136 */     CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 137 */     Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 138 */     return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade318Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 143 */     double x = CursedSpiritGrade318Entity.this.m_20185_();
/* 144 */     double y = CursedSpiritGrade318Entity.this.m_20186_();
/* 145 */     double z = CursedSpiritGrade318Entity.this.m_20189_();
/* 146 */     CursedSpiritGrade318Entity cursedSpiritGrade318Entity = CursedSpiritGrade318Entity.this;
/* 147 */     Level world = CursedSpiritGrade318Entity.this.m_9236_();
/* 148 */     return (super.m_8045_() && LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade318Entity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade318Entity$4.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */