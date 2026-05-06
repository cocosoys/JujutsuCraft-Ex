/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAIProcedure;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 120 */     m_7021_(EnumSet.of(Goal.Flag.MOVE));
/*     */   }
/*     */   
/*     */   public boolean m_8036_() {
/* 124 */     if (CrowEntity.this.m_5448_() != null && !CrowEntity.this.m_21566_().m_24995_()) {
/* 125 */       double x = CrowEntity.this.m_20185_();
/* 126 */       double y = CrowEntity.this.m_20186_();
/* 127 */       double z = CrowEntity.this.m_20189_();
/* 128 */       CrowEntity crowEntity = CrowEntity.this;
/* 129 */       Level world = CrowEntity.this.m_9236_();
/* 130 */       return LogicAIProcedure.execute((Entity)crowEntity);
/*     */     } 
/* 132 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 138 */     double x = CrowEntity.this.m_20185_();
/* 139 */     double y = CrowEntity.this.m_20186_();
/* 140 */     double z = CrowEntity.this.m_20189_();
/* 141 */     CrowEntity crowEntity = CrowEntity.this;
/* 142 */     Level world = CrowEntity.this.m_9236_();
/* 143 */     return (LogicAIProcedure.execute((Entity)crowEntity) && CrowEntity.this.m_21566_().m_24995_() && CrowEntity.this.m_5448_() != null && CrowEntity.this.m_5448_().m_6084_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8056_() {
/* 148 */     LivingEntity livingentity = CrowEntity.this.m_5448_();
/* 149 */     Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 150 */     CrowEntity.access$000(CrowEntity.this).m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8037_() {
/* 155 */     LivingEntity livingentity = CrowEntity.this.m_5448_();
/* 156 */     if (CrowEntity.this.m_20191_().m_82381_(livingentity.m_20191_())) {
/* 157 */       CrowEntity.this.m_7327_((Entity)livingentity);
/*     */     } else {
/* 159 */       double d0 = CrowEntity.this.m_20280_((Entity)livingentity);
/* 160 */       if (d0 < 16.0D) {
/* 161 */         Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 162 */         CrowEntity.access$100(CrowEntity.this).m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 1.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CrowEntity$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */