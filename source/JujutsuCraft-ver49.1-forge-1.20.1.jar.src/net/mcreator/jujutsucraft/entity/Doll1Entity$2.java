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
/*     */ class null
/*     */   extends NearestAttackableTargetGoal
/*     */ {
/*     */   null(Mob arg0, Class arg1, boolean arg2, boolean arg3) {
/* 132 */     super(arg0, arg1, arg2, arg3);
/*     */   }
/*     */   public boolean m_8036_() {
/* 135 */     double x = Doll1Entity.this.m_20185_();
/* 136 */     double y = Doll1Entity.this.m_20186_();
/* 137 */     double z = Doll1Entity.this.m_20189_();
/* 138 */     Doll1Entity doll1Entity = Doll1Entity.this;
/* 139 */     Level world = Doll1Entity.this.m_9236_();
/* 140 */     return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)doll1Entity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 145 */     double x = Doll1Entity.this.m_20185_();
/* 146 */     double y = Doll1Entity.this.m_20186_();
/* 147 */     double z = Doll1Entity.this.m_20189_();
/* 148 */     Doll1Entity doll1Entity = Doll1Entity.this;
/* 149 */     Level world = Doll1Entity.this.m_9236_();
/* 150 */     return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)doll1Entity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Doll1Entity$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */