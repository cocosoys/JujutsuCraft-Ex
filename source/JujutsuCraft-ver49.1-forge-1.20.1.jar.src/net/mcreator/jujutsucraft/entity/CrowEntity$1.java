/*     */ package net.mcreator.jujutsucraft.entity;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.procedures.LogicAIProcedure;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.TamableAnimal;
/*     */ import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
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
/*     */ class null
/*     */   extends FollowOwnerGoal
/*     */ {
/*     */   null(TamableAnimal arg0, double arg1, float arg2, float arg3, boolean arg4) {
/*  97 */     super(arg0, arg1, arg2, arg3, arg4);
/*     */   }
/*     */   public boolean m_8036_() {
/* 100 */     double x = CrowEntity.this.m_20185_();
/* 101 */     double y = CrowEntity.this.m_20186_();
/* 102 */     double z = CrowEntity.this.m_20189_();
/* 103 */     CrowEntity crowEntity = CrowEntity.this;
/* 104 */     Level world = CrowEntity.this.m_9236_();
/* 105 */     return (super.m_8036_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8045_() {
/* 110 */     double x = CrowEntity.this.m_20185_();
/* 111 */     double y = CrowEntity.this.m_20186_();
/* 112 */     double z = CrowEntity.this.m_20189_();
/* 113 */     CrowEntity crowEntity = CrowEntity.this;
/* 114 */     Level world = CrowEntity.this.m_9236_();
/* 115 */     return (super.m_8045_() && LogicAIProcedure.execute((Entity)crowEntity));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\CrowEntity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */