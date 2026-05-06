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
/* 154 */     super(arg0, arg1, arg2, arg3);
/*     */   }
/*     */   public boolean m_8036_() {
/* 157 */     double x = CursedSpiritGrade013Entity.this.m_20185_();
/* 158 */     double y = CursedSpiritGrade013Entity.this.m_20186_();
/* 159 */     double z = CursedSpiritGrade013Entity.this.m_20189_();
/* 160 */     CursedSpiritGrade013Entity cursedSpiritGrade013Entity = CursedSpiritGrade013Entity.this;
/* 161 */     Level world = CursedSpiritGrade013Entity.this.m_9236_();
/* 162 */     return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade013Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 167 */     double x = CursedSpiritGrade013Entity.this.m_20185_();
/* 168 */     double y = CursedSpiritGrade013Entity.this.m_20186_();
/* 169 */     double z = CursedSpiritGrade013Entity.this.m_20189_();
/* 170 */     CursedSpiritGrade013Entity cursedSpiritGrade013Entity = CursedSpiritGrade013Entity.this;
/* 171 */     Level world = CursedSpiritGrade013Entity.this.m_9236_();
/* 172 */     return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)cursedSpiritGrade013Entity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade013Entity$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */