/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class AIMahitoHand3Procedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 18 */     if (entity == null)
/*    */       return; 
/* 20 */     boolean logic_a = false;
/* 21 */     boolean dis = false;
/* 22 */     Entity entity_a = null;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double y_pos = 0.0D;
/* 25 */     double x_pos = 0.0D;
/* 26 */     double loop_num = 0.0D;
/* 27 */     double x_power = 0.0D;
/* 28 */     double y_power = 0.0D;
/* 29 */     double z_power = 0.0D;
/* 30 */     double speed = 0.0D;
/* 31 */     double entity_size = 0.0D;
/* 32 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 33 */     entity_size = ReturnEntitySizeProcedure.execute(entity);
/* 34 */     logic_a = false;
/* 35 */     if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/* 36 */       LogicOwnerExistProcedure.execute(world, entity)) {
/* 37 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 38 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/* 39 */         logic_a = true;
/* 40 */         if (entity_a.getPersistentData().m_128459_("skill") <= 0.0D) {
/* 41 */           logic_a = false;
/*    */         }
/* 43 */         if (!entity.m_6084_()) {
/* 44 */           entity_a.getPersistentData().m_128347_("skill", 0.0D);
/*    */         }
/*    */       } 
/* 47 */       if (!entity_a.m_6084_()) {
/*    */         
/* 49 */         Entity _ent = entity;
/* 50 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 51 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 52 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 58 */     entity.getPersistentData().m_128347_("Damage", 11.0D);
/* 59 */     entity.getPersistentData().m_128347_("Range", 6.5D * entity_size);
/* 60 */     entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 61 */     entity.getPersistentData().m_128379_("attack", true);
/* 62 */     RangeAttackProcedure.execute(world, x, entity.m_20186_() + entity.m_20206_() * 0.5D, z, entity);
/* 63 */     entity.getPersistentData().m_128347_("BlockRange", 1.5D * entity_size);
/* 64 */     entity.getPersistentData().m_128347_("BlockDamage", 4.0D);
/* 65 */     BlockDestroyAllDirectionProcedure.execute(world, x + (Math.random() - 0.5D) * entity_size * 2.0D, y + 1.0D * entity_size, z + (Math.random() - 0.5D) * entity_size * 2.0D, entity);
/* 66 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 67 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, (int)(3.0D * entity_size), entity_size, 0.5D, entity_size, 0.25D); }
/* 68 */      if (world instanceof Level) { Level _level = (Level)world;
/* 69 */       if (!_level.m_5776_()) {
/* 70 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(0.5D * entity_size), 0.7F);
/*    */       } else {
/* 72 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.attack.sweep")), SoundSource.NEUTRAL, (float)(0.5D * entity_size), 0.7F, false);
/*    */       }  }
/*    */     
/* 75 */     if (!logic_a && 
/* 76 */       !entity.m_9236_().m_5776_())
/* 77 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMahitoHand3Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */