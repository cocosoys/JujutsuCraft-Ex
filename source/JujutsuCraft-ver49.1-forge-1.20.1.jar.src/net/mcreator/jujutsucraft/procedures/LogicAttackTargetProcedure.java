/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.nbt.CompoundTag;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ 
/*    */ public class LogicAttackTargetProcedure {
/*    */   public static boolean execute(Entity entity) {
/*  9 */     if (entity == null)
/* 10 */       return false; 
/* 11 */     boolean target_reset = false;
/* 12 */     Entity target = null;
/* 13 */     double friend_num = 0.0D;
/* 14 */     if (entity instanceof Mob) {
/* 15 */       Mob mob; if (entity instanceof Mob) { mob = (Mob)entity; }
/* 16 */       else { return false; }
/*    */       
/* 18 */       LivingEntity livingEntity = mob.m_5448_();
/* 19 */       CompoundTag data = mob.getPersistentData();
/* 20 */       if (data.m_128459_("skill") <= -999.0D) {
/* 21 */         return false;
/*    */       }
/* 23 */       if (data.m_128459_("cnt_target") <= 6.0D) {
/* 24 */         return false;
/*    */       }
/* 26 */       if (livingEntity instanceof LivingEntity) {
/* 27 */         friend_num = data.m_128459_("friend_num");
/* 28 */         if (friend_num != 0.0D && 
/* 29 */           friend_num == livingEntity.getPersistentData().m_128459_("friend_num")) {
/* 30 */           target_reset = true;
/*    */         }
/*    */         
/* 33 */         if (mob.m_7307_((Entity)livingEntity)) {
/* 34 */           target_reset = true;
/*    */         }
/* 36 */         if (target_reset) {
/* 37 */           data.m_128359_("TARGET_UUID", "");
/* 38 */           data.m_128347_("cnt_target", 0.0D);
/* 39 */           mob.m_6710_(null);
/* 40 */           return false;
/*    */         } 
/*    */       } 
/*    */     } 
/* 44 */     return true;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicAttackTargetProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */