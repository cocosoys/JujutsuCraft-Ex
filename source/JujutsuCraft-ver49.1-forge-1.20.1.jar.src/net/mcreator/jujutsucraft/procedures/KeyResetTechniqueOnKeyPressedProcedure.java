/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class KeyResetTechniqueOnKeyPressedProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 13 */     if (entity == null) {
/*    */       return;
/*    */     }
/* 16 */     Entity _ent = entity;
/* 17 */     if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 18 */       _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 19 */             .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound ui.button.click master @s");
/*    */     }
/*    */ 
/*    */     
/* 23 */     double d = 0.0D;
/* 24 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.PlayerSelectCurseTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/*    */     
/* 30 */     boolean _setval = true;
/* 31 */     entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */           capability.noChangeTechnique = _setval;
/*    */           
/*    */           capability.syncPlayerVariables(entity);
/*    */         });
/* 36 */     KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\KeyResetTechniqueOnKeyPressedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */