/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.PathfinderMob;
/*     */ import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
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
/*     */ class null
/*     */   extends MeleeAttackGoal
/*     */ {
/*     */   null(PathfinderMob arg0, double arg1, boolean arg2) {
/* 104 */     super(arg0, arg1, arg2);
/*     */   }
/*     */   protected double m_6639_(LivingEntity entity) {
/* 107 */     return 0.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8036_() {
/* 112 */     double x = PolymorphicSoulIsomerEntity.this.m_20185_();
/* 113 */     double y = PolymorphicSoulIsomerEntity.this.m_20186_();
/* 114 */     double z = PolymorphicSoulIsomerEntity.this.m_20189_();
/* 115 */     PolymorphicSoulIsomerEntity polymorphicSoulIsomerEntity = PolymorphicSoulIsomerEntity.this;
/* 116 */     Level world = PolymorphicSoulIsomerEntity.this.m_9236_();
/* 117 */     return (super.m_8036_() && LogicAttackTargetProcedure.execute((Entity)polymorphicSoulIsomerEntity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\PolymorphicSoulIsomerEntity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */