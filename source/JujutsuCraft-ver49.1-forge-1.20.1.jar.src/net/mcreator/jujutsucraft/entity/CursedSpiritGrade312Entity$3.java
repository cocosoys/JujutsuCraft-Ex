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
/* 103 */     super(arg0, arg1, arg2, arg3);
/*     */   }
/*     */   public boolean m_8036_() {
/* 106 */     double x = CursedSpiritGrade312Entity.this.m_20185_();
/* 107 */     double y = CursedSpiritGrade312Entity.this.m_20186_();
/* 108 */     double z = CursedSpiritGrade312Entity.this.m_20189_();
/* 109 */     CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/* 110 */     Level world = CursedSpiritGrade312Entity.this.m_9236_();
/* 111 */     return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade312Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 116 */     double x = CursedSpiritGrade312Entity.this.m_20185_();
/* 117 */     double y = CursedSpiritGrade312Entity.this.m_20186_();
/* 118 */     double z = CursedSpiritGrade312Entity.this.m_20189_();
/* 119 */     CursedSpiritGrade312Entity cursedSpiritGrade312Entity = CursedSpiritGrade312Entity.this;
/* 120 */     Level world = CursedSpiritGrade312Entity.this.m_9236_();
/* 121 */     return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade312Entity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade312Entity$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */