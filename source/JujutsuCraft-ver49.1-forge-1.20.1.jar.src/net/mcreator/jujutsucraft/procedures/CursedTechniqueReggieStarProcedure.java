/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueReggieStarProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     double skill = 0.0D;
/* 16 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4400.0D);
/* 17 */     if (skill == 5.0D) {
/* 18 */       ReceiptKitchenKnifeProcedure.execute(world, entity);
/* 19 */     } else if (skill == 10.0D) {
/* 20 */       ReceiptCarProcedure.execute(world, entity);
/* 21 */     } else if (skill == 11.0D) {
/* 22 */       ReceiptTruckProcedure.execute(world, entity);
/* 23 */     } else if (skill == 15.0D) {
/* 24 */       ReceiptHouseProcedure.execute(world, entity);
/* 25 */     } else if (skill == 20.0D) {
/* 26 */       OtherDomainExpansionProcedure.execute(world, x, y, z, entity);
/*    */     }
/* 28 */     else if (skill == 30.0D) {
/* 29 */       BayerKnifeProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 31 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 32 */           _player.m_5661_((Component)Component.m_237113_("WIP Reggie Star"), false);  }
/* 33 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 34 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueReggieStarProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */