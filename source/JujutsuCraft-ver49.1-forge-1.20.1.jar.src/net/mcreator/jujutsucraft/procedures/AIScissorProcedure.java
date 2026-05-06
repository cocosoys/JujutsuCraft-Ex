/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class AIScissorProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     double pitch = 0.0D;
/* 20 */     double yaw = 0.0D;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double x_power = 0.0D;
/* 25 */     double y_power = 0.0D;
/* 26 */     double z_power = 0.0D;
/* 27 */     Entity entity_a = null;
/* 28 */     if (entity.m_6084_()) {
/* 29 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 30 */       if (entity.getPersistentData().m_128459_("cnt1") < 40.0D) {
/* 31 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("TARGET"));
/* 32 */         if (entity_a instanceof LivingEntity) {
/*    */           
/* 34 */           Entity _ent = entity;
/* 35 */           _ent.m_6021_(entity_a.m_20185_() + entity.getPersistentData().m_128459_("x_pos"), entity_a.m_20186_() + entity.getPersistentData().m_128459_("y_pos"), entity_a.m_20189_() + entity.getPersistentData().m_128459_("z_pos"));
/* 36 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 37 */             _serverPlayer.f_8906_.m_9774_(entity_a.m_20185_() + entity.getPersistentData().m_128459_("x_pos"), entity_a.m_20186_() + entity.getPersistentData().m_128459_("y_pos"), entity_a
/* 38 */                 .m_20189_() + entity.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent.m_146909_()); }
/*    */         
/*    */         } 
/*    */       } 
/* 42 */       if (entity.getPersistentData().m_128459_("cnt1") == 40.0D) {
/* 43 */         entity.getPersistentData().m_128347_("cnt_bullet_hit", 10.0D);
/* 44 */         BulletDomainHit2Procedure.execute(world, entity);
/* 45 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 46 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 47 */          x_pos = entity.m_20185_();
/* 48 */         y_pos = entity.m_20186_();
/* 49 */         z_pos = entity.m_20189_();
/* 50 */         x_power = (entity.m_20154_()).f_82479_;
/* 51 */         y_power = (entity.m_20154_()).f_82480_;
/* 52 */         z_power = (entity.m_20154_()).f_82481_;
/* 53 */         for (int index0 = 0; index0 < (int)(1.0F + entity.m_20205_()); index0++) {
/* 54 */           if (world instanceof Level) { Level _level = (Level)world;
/* 55 */             if (!_level.m_5776_()) {
/* 56 */               _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, 0.25F, 1.5F);
/*    */             } else {
/* 58 */               _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, 0.25F, 1.5F, false);
/*    */             }  }
/*    */           
/* 61 */           entity.getPersistentData().m_128347_("Damage", 18.0D);
/* 62 */           entity.getPersistentData().m_128347_("Range", 3.0D);
/* 63 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/* 64 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 65 */           entity.getPersistentData().m_128347_("BlockDamage", 1.0D);
/* 66 */           entity.getPersistentData().m_128347_("BlockRange", 2.0D);
/* 67 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 68 */           x_pos += x_power;
/* 69 */           y_pos += y_power;
/* 70 */           z_pos += z_power;
/*    */         } 
/* 72 */       } else if (entity.getPersistentData().m_128459_("cnt1") > 60.0D && 
/* 73 */         !entity.m_9236_().m_5776_()) {
/* 74 */         entity.m_146870_();
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIScissorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */