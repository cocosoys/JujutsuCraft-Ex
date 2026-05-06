/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SelectGetoProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 19 */     if (entity == null)
/*    */       return; 
/* 21 */     double x_pos = 0.0D;
/* 22 */     double z_pos = 0.0D;
/* 23 */     if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 24 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_geto"));
/* 25 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 26 */       if (!_ap.m_8193_()) {
/* 27 */         for (String criteria : _ap.m_8219_()) {
/* 28 */           _player.m_8960_().m_135988_(_adv, criteria);
/*    */         }
/*    */       } }
/*    */     
/* 32 */     double _setval = 18.0D;
/* 33 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerCurseTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 38 */     SelectedProcedure.execute(world, x, y, z, entity);
/* 39 */     SelectedArmorEquipProcedure.execute(entity, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_GETO_CHESTPLATE.get()), new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_GETO_BOOTS.get()), new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_GETO_HELMET.get()), new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_GETO_LEGGINGS
/* 40 */           .get()), ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_, ItemStack.f_41583_);
/* 41 */     x_pos = 0.0D;
/* 42 */     z_pos = 0.0D;
/*    */     
/* 44 */     Entity _ent = entity;
/* 45 */     if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 46 */       _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/* 47 */             .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent
/* 48 */             .m_9236_().m_7654_(), _ent), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run forceload add " + 
/* 49 */           Math.round(x_pos) + " " + Math.round(z_pos) + " " + Math.round(x_pos) + " " + Math.round(z_pos)); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SelectGetoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */