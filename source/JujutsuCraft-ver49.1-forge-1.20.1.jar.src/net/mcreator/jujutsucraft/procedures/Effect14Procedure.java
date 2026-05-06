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
/*    */ 
/*    */ public class Effect14Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entityiterator) {
/* 23 */     if (entityiterator == null)
/*    */       return; 
/* 25 */     Entity entity_a = null;
/* 26 */     boolean logic_a = false;
/* 27 */     double x_pos = 0.0D;
/* 28 */     double y_pos = 0.0D;
/* 29 */     double z_pos = 0.0D;
/* 30 */     double speed = 0.0D;
/* 31 */     double CNT6 = 0.0D;
/* 32 */     double picth = 0.0D;
/* 33 */     double num1 = 0.0D;
/* 34 */     double range = 0.0D;
/* 35 */     double yaw = 0.0D;
/* 36 */     entity_a = entityiterator;
/* 37 */     x_pos = entity_a.m_20185_();
/* 38 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 39 */     z_pos = entity_a.m_20189_();
/* 40 */     if ((entity_a instanceof net.minecraft.world.entity.player.Player) ? (((JujutsucraftModVariables.PlayerVariables)entity_a
/* 41 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 24.0D || ((JujutsucraftModVariables.PlayerVariables)entity_a
/* 42 */       .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 24.0D) : (entity_a instanceof net.mcreator.jujutsucraft.entity.UraumeEntity || entity_a instanceof net.mcreator.jujutsucraft.entity.IceSpearEntity || entity_a instanceof net.mcreator.jujutsucraft.entity.IceSpear2Entity)) {
/*    */       
/* 44 */       entity_a.m_146917_(120);
/* 45 */       if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 46 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 5, false, false));  }
/* 47 */        if (entity_a instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_a; if (!_entity.m_9236_().m_5776_())
/* 48 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 80, 1, false, false));  }
/* 49 */        if (world instanceof Level) { Level _level = (Level)world;
/* 50 */         if (!_level.m_5776_()) {
/* 51 */           _level.m_5594_(null, BlockPos.m_274561_(entity_a.m_20185_(), entity_a.m_20186_(), entity_a.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:ice_generate")), SoundSource.NEUTRAL, 0.25F, 1.0F);
/*    */         } else {
/* 53 */           _level.m_7785_(entity_a.m_20185_(), entity_a.m_20186_(), entity_a.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:ice_generate")), SoundSource.NEUTRAL, 0.25F, 1.0F, false);
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect14Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */