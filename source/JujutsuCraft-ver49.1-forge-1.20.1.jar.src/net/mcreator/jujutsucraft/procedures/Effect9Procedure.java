/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Effect9Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entityiterator) {
/* 22 */     if (entityiterator == null)
/*    */       return; 
/* 24 */     double x_pos = 0.0D;
/* 25 */     double y_pos = 0.0D;
/* 26 */     double z_pos = 0.0D;
/* 27 */     boolean damage = false;
/* 28 */     Entity entity_a = null;
/* 29 */     entity_a = entityiterator;
/* 30 */     x_pos = entity_a.m_20185_();
/* 31 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 32 */     z_pos = entity_a.m_20189_();
/* 33 */     if (world instanceof Level) { Level _level = (Level)world;
/* 34 */       if (!_level.m_5776_()) {
/* 35 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 0.25F, 1.25F);
/*    */       } else {
/* 37 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 0.25F, 1.25F, false);
/*    */       }  }
/*    */     
/* 40 */     if (!(entity_a instanceof net.mcreator.jujutsucraft.entity.KashimoHajimeEntity) && !(entity_a instanceof net.mcreator.jujutsucraft.entity.NueEntity) && !(entity_a instanceof net.mcreator.jujutsucraft.entity.MergedBeastAgitoEntity) && ((JujutsucraftModVariables.PlayerVariables)entity_a
/* 41 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique != 7.0D && ((JujutsucraftModVariables.PlayerVariables)entity_a
/* 42 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 != 7.0D && 
/* 43 */       entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 44 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 12, 4, false, false));  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect9Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */