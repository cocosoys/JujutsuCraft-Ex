/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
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
/*     */   extends NearestAttackableTargetGoal
/*     */ {
/*     */   null(Mob arg0, Class arg1, boolean arg2, boolean arg3) {
/*  85 */     super(arg0, arg1, arg2, arg3);
/*     */   }
/*     */   public boolean m_8036_() {
/*  88 */     double x = CursedSpiritGrade314Entity.this.m_20185_();
/*  89 */     double y = CursedSpiritGrade314Entity.this.m_20186_();
/*  90 */     double z = CursedSpiritGrade314Entity.this.m_20189_();
/*  91 */     CursedSpiritGrade314Entity cursedSpiritGrade314Entity = CursedSpiritGrade314Entity.this;
/*  92 */     Level world = CursedSpiritGrade314Entity.this.m_9236_();
/*  93 */     return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade314Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/*  98 */     double x = CursedSpiritGrade314Entity.this.m_20185_();
/*  99 */     double y = CursedSpiritGrade314Entity.this.m_20186_();
/* 100 */     double z = CursedSpiritGrade314Entity.this.m_20189_();
/* 101 */     CursedSpiritGrade314Entity cursedSpiritGrade314Entity = CursedSpiritGrade314Entity.this;
/* 102 */     Level world = CursedSpiritGrade314Entity.this.m_9236_();
/* 103 */     return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade314Entity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade314Entity$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */