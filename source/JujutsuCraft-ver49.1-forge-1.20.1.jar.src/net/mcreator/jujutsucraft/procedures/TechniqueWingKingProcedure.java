/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class TechniqueWingKingProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 24 */     if (entity == null)
/*    */       return; 
/* 26 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 27 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/* 28 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.WING_KING_CHESTPLATE.get()) {
/* 29 */         entity.getPersistentData().m_128347_("cnt5", 1.0D);
/*    */       } else {
/* 31 */         entity.getPersistentData().m_128347_("cnt5", 0.0D);
/* 32 */         if (world instanceof Level) { Level _level = (Level)world;
/* 33 */           if (!_level.m_5776_()) {
/* 34 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */           } else {
/* 36 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */           }  }
/*    */         
/* 39 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 40 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x, y + entity.m_20206_() * 0.5D, z, 40, 0.2D, 0.2D, 0.2D, 1.0D); }
/*    */       
/*    */       } 
/* 43 */     }  if (entity.getPersistentData().m_128459_("cnt5") == 0.0D) {
/* 44 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 45 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x, y + entity.m_20206_() * 0.5D, z, 5, 0.2D, 0.2D, 0.2D, 0.25D); }
/* 46 */        if (entity.getPersistentData().m_128459_("cnt1") > 10.0D) {
/* 47 */         LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() != JujutsucraftModItems.WING_KING_CHESTPLATE.get() && 
/* 48 */           entity instanceof Player) { Player _player = (Player)entity;
/* 49 */           LivingEntity livingEntity = (LivingEntity)entity; ItemStack _setstack = ((entity instanceof LivingEntity) ? livingEntity.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41777_();
/* 50 */           _setstack.m_41764_(1);
/* 51 */           ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */ 
/*    */ 
/*    */         
/* 55 */         Entity _entity = entity;
/* 56 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 57 */           (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.WING_KING_CHESTPLATE.get()));
/* 58 */           _player.m_150109_().m_6596_(); }
/* 59 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 60 */           _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.WING_KING_CHESTPLATE.get())); }
/*    */ 
/*    */         
/* 63 */         entity.getPersistentData().m_128347_("cnt1", 0.0D);
/* 64 */         entity.getPersistentData().m_128347_("cnt5", 1.0D);
/*    */       } 
/*    */     } else {
/* 67 */       WingKingAttackProcedure.execute(world, x, y, z, entity);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueWingKingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */