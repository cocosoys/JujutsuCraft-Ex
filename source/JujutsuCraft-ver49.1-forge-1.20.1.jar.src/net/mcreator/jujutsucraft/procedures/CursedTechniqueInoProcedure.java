/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.nbt.CompoundTag;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class CursedTechniqueInoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     double level = 0.0D;
/* 19 */     double skill = 0.0D;
/* 20 */     ItemStack item_a = ItemStack.f_41583_;
/* 21 */     skill = Math.round(entity.getPersistentData().m_128459_("skill") - 4000.0D);
/* 22 */     if (skill == 5.0D)
/* 23 */     { SkillKaichiProcedure.execute(world, entity); }
/* 24 */     else if (skill == 6.0D)
/* 25 */     { SkillReikiProcedure.execute(world, x, y, z, entity); }
/* 26 */     else if (skill == 7.0D)
/* 27 */     { SkillKirinProcedure.execute(world, x, y, z, entity); }
/* 28 */     else if (skill == 8.0D)
/* 29 */     { SkillRyuProcedure.execute(world, x, y, z, entity); }
/* 30 */     else if (skill == 20.0D)
/* 31 */     { OtherDomainExpansionProcedure.execute(world, x, y, z, entity); }
/*    */     
/* 33 */     else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 34 */       _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/* 36 */     LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.CLOTHES_INO_TAKUMA_1_HELMET.get()) {
/* 37 */       item_a = (new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_INO_TAKUMA_2_HELMET.get())).m_41777_();
/*    */       
/* 39 */       LivingEntity livingEntity = (LivingEntity)entity; CompoundTag _nbtTag = ((entity instanceof LivingEntity) ? livingEntity.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41783_();
/* 40 */       if (_nbtTag != null) {
/* 41 */         item_a.m_41751_(_nbtTag.m_6426_());
/*    */       }
/*    */       
/* 44 */       Entity _entity = entity;
/* 45 */       if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 46 */         (_player.m_150109_()).f_35975_.set(3, item_a);
/* 47 */         _player.m_150109_().m_6596_(); }
/* 48 */       else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 49 */         _living.m_8061_(EquipmentSlot.HEAD, item_a); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueInoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */