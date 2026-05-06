/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.TamableAnimal;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ 
/*    */ public class OrcasanRightClickedOnEntityProcedure {
/*    */   public static void execute(Entity entity, Entity sourceentity) {
/*  9 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 11 */     if (entity instanceof TamableAnimal) { TamableAnimal _toTame = (TamableAnimal)entity; if (sourceentity instanceof Player) { Player _owner = (Player)sourceentity;
/* 12 */         _toTame.m_21828_(_owner); }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OrcasanRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */