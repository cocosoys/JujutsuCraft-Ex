/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.Blocks;
/*    */ 
/*    */ 
/*    */ public class Effect12Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entityiterator) {
/* 19 */     if (entityiterator == null)
/*    */       return; 
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     Entity entity_a = null;
/* 25 */     entity_a = entityiterator;
/* 26 */     x_pos = entity_a.m_20185_();
/* 27 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 28 */     z_pos = entity_a.m_20189_();
/* 29 */     if (!entity_a.m_6084_()) {
/* 30 */       if (!entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) {
/* 31 */         if (entity_a.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("minecraft:skeletons"))))
/* 32 */         { world.m_46796_(2001, BlockPos.m_274561_(x_pos, y_pos, z_pos), Block.m_49956_(Blocks.f_50453_.m_49966_())); }
/*    */         
/* 34 */         else if (entity_a.getPersistentData().m_128471_("CursedSpirit"))
/* 35 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 36 */             _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_PURPLE.get(), x_pos, y_pos, z_pos, 30, 0.2D, 0.2D, 0.2D, 2.0D); }
/*    */            }
/* 38 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 39 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x_pos, y_pos, z_pos, 30, 0.2D, 0.2D, 0.2D, 2.0D); }
/*    */       
/*    */       }
/*    */       
/* 43 */       if (!(entity_a instanceof net.minecraft.world.entity.player.Player) && 
/* 44 */         !entity_a.m_9236_().m_5776_())
/* 45 */         entity_a.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect12Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */