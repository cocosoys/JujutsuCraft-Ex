/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.item.ItemEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class EntityItemEntityDiesProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 16 */       LivingEntity _livEnt = (LivingEntity)entity; ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, (entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_);
/* 17 */       entityToSpawn.m_32010_(10);
/* 18 */       _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/* 20 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 21 */       LivingEntity _livEnt = (LivingEntity)entity; ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, (entity instanceof LivingEntity) ? _livEnt.m_21206_() : ItemStack.f_41583_);
/* 22 */       entityToSpawn.m_32010_(10);
/* 23 */       _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/* 25 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 26 */       LivingEntity _entGetArmor = (LivingEntity)entity; ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_);
/* 27 */       entityToSpawn.m_32010_(10);
/* 28 */       _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/* 30 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 31 */       LivingEntity _entGetArmor = (LivingEntity)entity; ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_);
/* 32 */       entityToSpawn.m_32010_(10);
/* 33 */       _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/* 35 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 36 */       LivingEntity _entGetArmor = (LivingEntity)entity; ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.LEGS) : ItemStack.f_41583_);
/* 37 */       entityToSpawn.m_32010_(10);
/* 38 */       _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/* 40 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 41 */       LivingEntity _entGetArmor = (LivingEntity)entity; ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.FEET) : ItemStack.f_41583_);
/* 42 */       entityToSpawn.m_32010_(10);
/* 43 */       _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/* 45 */     if (!entity.m_9236_().m_5776_())
/* 46 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityItemEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */