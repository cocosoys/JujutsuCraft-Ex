/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetProcedure;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   extends Goal
/*     */ {
/*     */   null() {
/*  83 */     m_7021_(EnumSet.of(Goal.Flag.MOVE));
/*     */   }
/*     */   
/*     */   public boolean m_8036_() {
/*  87 */     if (CursedSpiritGrade311Entity.this.m_5448_() != null && !CursedSpiritGrade311Entity.this.m_21566_().m_24995_()) {
/*  88 */       double x = CursedSpiritGrade311Entity.this.m_20185_();
/*  89 */       double y = CursedSpiritGrade311Entity.this.m_20186_();
/*  90 */       double z = CursedSpiritGrade311Entity.this.m_20189_();
/*  91 */       CursedSpiritGrade311Entity cursedSpiritGrade311Entity = CursedSpiritGrade311Entity.this;
/*  92 */       Level world = CursedSpiritGrade311Entity.this.m_9236_();
/*  93 */       return LogicAttackTargetProcedure.execute((Entity)cursedSpiritGrade311Entity);
/*     */     } 
/*  95 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 101 */     return (CursedSpiritGrade311Entity.this.m_21566_().m_24995_() && CursedSpiritGrade311Entity.this.m_5448_() != null && CursedSpiritGrade311Entity.this.m_5448_().m_6084_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8056_() {
/* 106 */     LivingEntity livingentity = CursedSpiritGrade311Entity.this.m_5448_();
/* 107 */     Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 108 */     CursedSpiritGrade311Entity.access$000(CursedSpiritGrade311Entity.this).m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8037_() {
/* 113 */     LivingEntity livingentity = CursedSpiritGrade311Entity.this.m_5448_();
/* 114 */     if (CursedSpiritGrade311Entity.this.m_20191_().m_82381_(livingentity.m_20191_())) {
/* 115 */       CursedSpiritGrade311Entity.this.m_7327_((Entity)livingentity);
/*     */     } else {
/* 117 */       double d0 = CursedSpiritGrade311Entity.this.m_20280_((Entity)livingentity);
/* 118 */       if (d0 < 32.0D) {
/* 119 */         Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 120 */         CursedSpiritGrade311Entity.access$100(CursedSpiritGrade311Entity.this).m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CursedSpiritGrade311Entity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */