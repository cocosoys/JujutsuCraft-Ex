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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 127 */     m_7021_(EnumSet.of(Goal.Flag.MOVE));
/*     */   }
/*     */   
/*     */   public boolean m_8036_() {
/* 131 */     if (NueEntity.this.m_5448_() != null && !NueEntity.this.m_21566_().m_24995_()) {
/* 132 */       double x = NueEntity.this.m_20185_();
/* 133 */       double y = NueEntity.this.m_20186_();
/* 134 */       double z = NueEntity.this.m_20189_();
/* 135 */       NueEntity nueEntity = NueEntity.this;
/* 136 */       Level world = NueEntity.this.m_9236_();
/* 137 */       return LogicAttackTargetProcedure.execute((Entity)nueEntity);
/*     */     } 
/* 139 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 145 */     return (NueEntity.this.m_21566_().m_24995_() && NueEntity.this.m_5448_() != null && NueEntity.this.m_5448_().m_6084_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8056_() {
/* 150 */     LivingEntity livingentity = NueEntity.this.m_5448_();
/* 151 */     Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 152 */     NueEntity.access$000(NueEntity.this).m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_8037_() {
/* 157 */     LivingEntity livingentity = NueEntity.this.m_5448_();
/* 158 */     if (NueEntity.this.m_20191_().m_82381_(livingentity.m_20191_())) {
/* 159 */       NueEntity.this.m_7327_((Entity)livingentity);
/*     */     } else {
/* 161 */       double d0 = NueEntity.this.m_20280_((Entity)livingentity);
/* 162 */       if (d0 < 0.0D) {
/* 163 */         Vec3 vec3d = livingentity.m_20299_(1.0F);
/* 164 */         NueEntity.access$100(NueEntity.this).m_6849_(vec3d.f_82479_, vec3d.f_82480_, vec3d.f_82481_, 2.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\NueEntity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */