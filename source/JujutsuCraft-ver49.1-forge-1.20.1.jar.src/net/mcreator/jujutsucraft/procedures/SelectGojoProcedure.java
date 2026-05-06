/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.util.Mth;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SelectGojoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 18 */     if (entity == null)
/*    */       return; 
/* 20 */     ItemStack item_a = ItemStack.f_41583_;
/* 21 */     double rnd1 = 0.0D;
/* 22 */     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 23 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_gojo"));
/* 24 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 25 */       if (!_ap.m_8193_()) {
/* 26 */         for (String criteria : _ap.m_8219_()) {
/* 27 */           _player.m_8960_().m_135988_(_adv, criteria);
/*    */         }
/*    */       } }
/*    */     
/* 31 */     double _setval = 2.0D;
/* 32 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerCurseTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 37 */     rnd1 = Mth.m_216271_(RandomSource.m_216327_(), 1, 3);
/* 38 */     if (rnd1 == 1.0D) {
/* 39 */       item_a = (new ItemStack((ItemLike)JujutsucraftModItems.SUNGLASSES_HELMET.get())).m_41777_();
/* 40 */     } else if (rnd1 == 2.0D) {
/* 41 */       item_a = (new ItemStack((ItemLike)JujutsucraftModItems.BLINDFOLD_BANDAGE_HELMET.get())).m_41777_();
/* 42 */     } else if (rnd1 == 3.0D) {
/* 43 */       item_a = (new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_HELMET.get())).m_41777_();
/*    */     } 
/* 45 */     SelectedProcedure.execute(world, x, y, z, entity);
/* 46 */     SelectedArmorEquipProcedure.execute(entity, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_CHESTPLATE.get()), new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()), item_a, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_LEGGINGS
/* 47 */           .get()), ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectGojoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */