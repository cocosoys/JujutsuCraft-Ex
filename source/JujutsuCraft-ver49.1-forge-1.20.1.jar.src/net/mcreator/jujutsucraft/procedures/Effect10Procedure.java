/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class Effect10Procedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
/* 14 */     if (entity == null || entityiterator == null)
/*    */       return; 
/* 16 */     double x_pos = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     Entity entity_a = null;
/* 20 */     entity_a = entityiterator;
/* 21 */     x_pos = entity_a.m_20185_();
/* 22 */     y_pos = entity_a.m_20186_() + entity_a.m_20206_() * 0.5D;
/* 23 */     z_pos = entity_a.m_20189_();
/* 24 */     entity_a.m_20254_(1);
/* 25 */     if (world instanceof Level) { Level _level = (Level)world;
/* 26 */       if (!_level.m_5776_()) {
/* 27 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 0.2F, 1.0F);
/*    */       } else {
/* 29 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 0.2F, 1.0F, false);
/*    */       }  }
/*    */     
/* 32 */     Effect7Procedure.execute(world, x_pos, y_pos, z_pos, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect10Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */