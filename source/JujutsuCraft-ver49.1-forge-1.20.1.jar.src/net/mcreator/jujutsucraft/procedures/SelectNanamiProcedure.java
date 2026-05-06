/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SelectNanamiProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 19 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_nanami"));
/* 20 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 21 */       if (!_ap.m_8193_()) {
/* 22 */         for (String criteria : _ap.m_8219_()) {
/* 23 */           _player.m_8960_().m_135988_(_adv, criteria);
/*    */         }
/*    */       } }
/*    */     
/* 27 */     double _setval = 13.0D;
/* 28 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerCurseTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 33 */     SelectedProcedure.execute(world, x, y, z, entity);
/* 34 */     SelectedArmorEquipProcedure.execute(entity, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_NANAMI_CHESTPLATE.get()), new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_BOOTS.get()), new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_NANAMI_HELMET.get()), new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_NANAMI_LEGGINGS
/* 35 */           .get()), new ItemStack((ItemLike)JujutsucraftModItems.CURSED_TECHNIQUE_STARTER.get()), ItemStack.f_41583_, new ItemStack((ItemLike)JujutsucraftModItems.WEAPON_NANAMI.get()), ItemStack.f_41583_);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectNanamiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */