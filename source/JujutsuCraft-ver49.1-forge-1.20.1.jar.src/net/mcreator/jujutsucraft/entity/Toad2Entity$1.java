/*    */ package net.mcreator.jujutsucraft.entity;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.LogicAttackTargetStartProcedure;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends NearestAttackableTargetGoal
/*    */ {
/*    */   null(Mob arg0, Class arg1, boolean arg2, boolean arg3) {
/* 66 */     super(arg0, arg1, arg2, arg3);
/*    */   }
/*    */   public boolean m_8036_() {
/* 69 */     double x = Toad2Entity.this.m_20185_();
/* 70 */     double y = Toad2Entity.this.m_20186_();
/* 71 */     double z = Toad2Entity.this.m_20189_();
/* 72 */     Toad2Entity toad2Entity = Toad2Entity.this;
/* 73 */     Level world = Toad2Entity.this.m_9236_();
/* 74 */     return (super.m_8036_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)toad2Entity));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8045_() {
/* 79 */     double x = Toad2Entity.this.m_20185_();
/* 80 */     double y = Toad2Entity.this.m_20186_();
/* 81 */     double z = Toad2Entity.this.m_20189_();
/* 82 */     Toad2Entity toad2Entity = Toad2Entity.this;
/* 83 */     Level world = Toad2Entity.this.m_9236_();
/* 84 */     return (super.m_8045_() && LogicAttackTargetStartProcedure.execute((LevelAccessor)world, (Entity)toad2Entity));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\entity\Toad2Entity$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */