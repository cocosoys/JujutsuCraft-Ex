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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends NearestAttackableTargetGoal
/*     */ {
/*     */   null(Mob arg0, Class arg1, boolean arg2, boolean arg3) {
/* 158 */     super(arg0, arg1, arg2, arg3);
/*     */   }
/*     */   public boolean m_8036_() {
/* 161 */     double x = GetoSuguruCurseUserEntity.this.m_20185_();
/* 162 */     double y = GetoSuguruCurseUserEntity.this.m_20186_();
/* 163 */     double z = GetoSuguruCurseUserEntity.this.m_20189_();
/* 164 */     GetoSuguruCurseUserEntity getoSuguruCurseUserEntity = GetoSuguruCurseUserEntity.this;
/* 165 */     Level world = GetoSuguruCurseUserEntity.this.m_9236_();
/* 166 */     return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)getoSuguruCurseUserEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 171 */     double x = GetoSuguruCurseUserEntity.this.m_20185_();
/* 172 */     double y = GetoSuguruCurseUserEntity.this.m_20186_();
/* 173 */     double z = GetoSuguruCurseUserEntity.this.m_20189_();
/* 174 */     GetoSuguruCurseUserEntity getoSuguruCurseUserEntity = GetoSuguruCurseUserEntity.this;
/* 175 */     Level world = GetoSuguruCurseUserEntity.this.m_9236_();
/* 176 */     return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)getoSuguruCurseUserEntity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\GetoSuguruCurseUserEntity$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */