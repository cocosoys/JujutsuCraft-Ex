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
/*    */ public class AIEntitySlashProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     double x_pos = 0.0D;
/* 17 */     double y_pos = 0.0D;
/* 18 */     double z_pos = 0.0D;
/* 19 */     String color3 = "";
/* 20 */     x_pos = entity.m_20185_();
/* 21 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 22 */     z_pos = entity.m_20189_();
/* 23 */     color3 = entity.getPersistentData().m_128461_("color3");
/* 24 */     if (entity.f_19797_ == 0 && 
/* 25 */       color3.equals("flame") && 
/* 26 */       world instanceof Level) { Level _level = (Level)world;
/* 27 */       if (!_level.m_5776_()) {
/* 28 */         _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*    */       } else {
/* 30 */         _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*    */       }  }
/*    */ 
/*    */ 
/*    */     
/* 35 */     if (entity.f_19797_ >= 10 && 
/* 36 */       !entity.m_9236_().m_5776_())
/* 37 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIEntitySlashProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */