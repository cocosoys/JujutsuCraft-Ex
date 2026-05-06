/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.item.ItemEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.fluids.FluidType;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.IForgeRegistry;
/*    */ 
/*    */ public class TodoAoiEntityIsHurtProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 19 */     if (entity == null)
/*    */       return; 
/* 21 */     LivingEntity _livEnt = (LivingEntity)entity, livingEntity1 = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21223_() : -1.0F) < ((entity instanceof LivingEntity) ? livingEntity1.m_21233_() : -1.0F) * 0.5D) {
/* 22 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.PENDANT_TODO_AOI.get()) {
/*    */         
/* 24 */         Entity _entity = entity;
/* 25 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 26 */           (_player.m_150109_()).f_35975_.set(3, ItemStack.f_41583_);
/* 27 */           _player.m_150109_().m_6596_(); }
/* 28 */         else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 29 */           _living.m_8061_(EquipmentSlot.HEAD, ItemStack.f_41583_); }
/*    */ 
/*    */         
/* 32 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 41 */           ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y + (new Object() { public double getSubmergedHeight(Entity _entity) { for (FluidType fluidType : ((IForgeRegistry)ForgeRegistries.FLUID_TYPES.get()).getValues()) { if (_entity.m_9236_().m_6425_(_entity.m_20183_()).getFluidType() == fluidType) return _entity.getFluidTypeHeight(fluidType);  }  return 0.0D; } }, ).getSubmergedHeight(entity), z, new ItemStack((ItemLike)JujutsucraftModItems.PENDANT_TODO_AOI.get()));
/* 42 */           entityToSpawn.m_32010_(10);
/* 43 */           _level.m_7967_((Entity)entityToSpawn); }
/*    */         
/* 45 */         PendantTodoAoiItemIsDroppedByPlayerProcedure.execute(world, x, y, z, entity);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TodoAoiEntityIsHurtProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */