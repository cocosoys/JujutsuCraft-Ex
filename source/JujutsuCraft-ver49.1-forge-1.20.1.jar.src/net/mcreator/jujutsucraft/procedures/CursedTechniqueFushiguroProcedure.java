/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ 
/*    */ public class CursedTechniqueFushiguroProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 19 */     if (entity == null)
/*    */       return; 
/* 21 */     double skill = 0.0D;
/* 22 */     skill = entity.getPersistentData().m_128459_("skill");
/* 23 */     if (skill == 604.0D) {
/* 24 */       ReturnShadowProcedure.execute(world, x, y, z, entity);
/*    */     } else {
/* 26 */       if (entity instanceof Player && 
/* 27 */         entity.getPersistentData().m_128459_("cnt10") == 0.0D) {
/* 28 */         entity.getPersistentData().m_128347_("cnt10", Math.max(((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechniqueCost, 1.0D));
/*    */       }
/*    */       
/* 31 */       if (skill == 605.0D || skill == 606.0D)
/* 32 */       { SummonDivineDogProcedure.execute(world, x, y, z, entity); }
/* 33 */       else if (skill == 607.0D)
/* 34 */       { SummonDivineDogTotalityProcedure.execute(world, x, y, z, entity); }
/* 35 */       else if (skill == 608.0D)
/* 36 */       { SummonNueProcedure.execute(world, x, y, z, entity); }
/* 37 */       else if (skill == 609.0D)
/* 38 */       { SummonGreatSerpentProcedure.execute(world, x, y, z, entity); }
/* 39 */       else if (skill == 610.0D)
/* 40 */       { SummonToadProcedure.execute(world, x, y, z, entity); }
/*    */       
/* 42 */       else if (skill == 611.0D)
/* 43 */       { if (((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechniqueName
/* 44 */           .equals(Component.m_237115_("jujutsu.technique.choso3").getString())) {
/* 45 */           entity.getPersistentData().m_128347_("skill", 1007.0D);
/*    */         } else {
/* 47 */           SummonMaxElephantProcedure.execute(world, x, y, z, entity);
/*    */         }  }
/* 49 */       else if (skill == 612.0D)
/* 50 */       { SummonRabbitEscapeProcedure.execute(world, x, y, z, entity); }
/* 51 */       else if (skill == 613.0D)
/* 52 */       { SummonRoundDeerProcedure.execute(world, x, y, z, entity); }
/* 53 */       else if (skill == 614.0D)
/* 54 */       { SummonPiercingOxProcedure.execute(world, x, y, z, entity); }
/* 55 */       else if (skill == 615.0D)
/* 56 */       { SummonTigerFuneralProcedure.execute(world, x, y, z, entity); }
/* 57 */       else if (skill == 617.0D)
/* 58 */       { SummonMergedBeastAgitoProcedure.execute(world, x, y, z, entity); }
/* 59 */       else if (skill == 618.0D)
/* 60 */       { if (entity.getPersistentData().m_128459_("cnt9") == 0.0D) {
/* 61 */           if (entity instanceof Player) {
/* 62 */             entity.getPersistentData().m_128347_("cnt9", (
/* 63 */                 ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerSelectCurseTechniqueName.equals(Component.m_237115_("item.jujutsucraft.mahoraga_wheel_helmet").getString()) ? 2 : true));
/*    */           } else {
/* 65 */             entity.getPersistentData().m_128347_("cnt9", 1.0D);
/*    */           } 
/*    */         }
/* 68 */         if (entity.getPersistentData().m_128459_("cnt9") == 1.0D) {
/* 69 */           SummonMahoragaProcedure.execute(world, x, y, z, entity);
/*    */         } else {
/* 71 */           LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41720_() != JujutsucraftModItems.MAHORAGA_WHEEL_HELMET.get()) {
/* 72 */             if (entity instanceof Player) { Player _player = (Player)entity;
/* 73 */               LivingEntity livingEntity = (LivingEntity)entity; ItemStack _setstack = ((entity instanceof LivingEntity) ? livingEntity.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41777_();
/* 74 */               _setstack.m_41764_(1);
/* 75 */               ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */ 
/*    */             
/* 78 */             Entity _entity = entity;
/* 79 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 80 */               (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.MAHORAGA_WHEEL_HELMET.get()));
/* 81 */               _player.m_150109_().m_6596_(); }
/* 82 */             else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 83 */               _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.MAHORAGA_WHEEL_HELMET.get())); }
/*    */           
/*    */           } 
/*    */           
/* 87 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 88 */             _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */         
/*    */         }  }
/* 91 */       else if (skill == 620.0D)
/* 92 */       { ChimeraShadowGardenProcedure.execute(world, x, y, z, entity); }
/*    */       
/* 94 */       else if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 95 */         _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedTechniqueFushiguroProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */