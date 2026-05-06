/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class AIDoorsProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     double x_pos = 0.0D;
/* 19 */     double y_pos = 0.0D;
/* 20 */     double z_pos = 0.0D;
/* 21 */     if (entity.m_6084_()) {
/* 22 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 23 */       if (entity.getPersistentData().m_128459_("cnt1") == 3.0D) {
/* 24 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 25 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); } 
/* 26 */       } else if (entity.getPersistentData().m_128459_("cnt1") == 4.0D) {
/* 27 */         x_pos = entity.m_20185_();
/* 28 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 29 */         z_pos = entity.m_20189_();
/* 30 */         if (world instanceof Level) { Level _level = (Level)world;
/* 31 */           if (!_level.m_5776_()) {
/* 32 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.iron_door.close")), SoundSource.NEUTRAL, 1.25F, 1.0F);
/*    */           } else {
/* 34 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.iron_door.close")), SoundSource.NEUTRAL, 1.25F, 1.0F, false);
/*    */           }  }
/*    */         
/* 37 */         if (world instanceof Level) { Level _level = (Level)world;
/* 38 */           if (!_level.m_5776_()) {
/* 39 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.25F, 1.0F);
/*    */           } else {
/* 41 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.25F, 1.0F, false);
/*    */           }  }
/*    */         
/* 44 */         entity.getPersistentData().m_128347_("Damage", 13.0D);
/* 45 */         entity.getPersistentData().m_128347_("Range", (1.0F + entity.m_20205_()));
/* 46 */         entity.getPersistentData().m_128347_("knockback", 0.01D);
/* 47 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 48 */       } else if (entity.getPersistentData().m_128459_("cnt1") > 20.0D && 
/* 49 */         !entity.m_9236_().m_5776_()) {
/* 50 */         entity.m_146870_();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDoorsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */