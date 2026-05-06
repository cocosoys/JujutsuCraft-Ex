/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.EntityItemEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class EntityItemOnEntityTickUpdateProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null)
/*    */       return; 
/* 15 */     boolean logic_a = false;
/* 16 */     if (entity instanceof EntityItemEntity) { EntityItemEntity _datEntL0 = (EntityItemEntity)entity; if (((Boolean)_datEntL0.m_20088_().m_135370_(EntityItemEntity.DATA_domain_decoration)).booleanValue())
/* 17 */         AIGravestoneProcedure.execute(world, x, y, z, entity);  }
/*    */     
/* 19 */     logic_a = true;
/* 20 */     if (logic_a) {
/* 21 */       LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 22 */         logic_a = false;
/*    */       }
/*    */     } 
/* 25 */     if (logic_a) {
/* 26 */       LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21206_() : ItemStack.f_41583_).m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 27 */         logic_a = false;
/*    */       }
/*    */     } 
/* 30 */     if (logic_a) {
/* 31 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 32 */         logic_a = false;
/*    */       }
/*    */     } 
/* 35 */     if (logic_a) {
/* 36 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 37 */         logic_a = false;
/*    */       }
/*    */     } 
/* 40 */     if (logic_a) {
/* 41 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.LEGS) : ItemStack.f_41583_).m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 42 */         logic_a = false;
/*    */       }
/*    */     } 
/* 45 */     if (logic_a) {
/* 46 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.FEET) : ItemStack.f_41583_).m_41720_() != ItemStack.f_41583_.m_41720_()) {
/* 47 */         logic_a = false;
/*    */       }
/*    */     } 
/* 50 */     if (logic_a && 
/* 51 */       !entity.m_9236_().m_5776_())
/* 52 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityItemOnEntityTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */