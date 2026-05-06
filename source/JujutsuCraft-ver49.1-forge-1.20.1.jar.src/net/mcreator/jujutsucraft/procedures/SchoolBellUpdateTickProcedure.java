/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class SchoolBellUpdateTickProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 15 */     if (world instanceof Level) { Level _lvl0 = (Level)world; if (_lvl0.m_46461_()) {
/* 16 */         if (!world.m_5776_()) {
/* 17 */           BlockPos _bp = BlockPos.m_274561_(x, y, z);
/* 18 */           BlockEntity _blockEntity = world.m_7702_(_bp);
/* 19 */           BlockState _bs = world.m_8055_(_bp);
/* 20 */           if (_blockEntity != null)
/* 21 */             _blockEntity.getPersistentData().m_128379_("flag_day", true); 
/* 22 */           if (world instanceof Level) { Level _level = (Level)world;
/* 23 */             _level.m_7260_(_bp, _bs, _bs, 3); } 
/*    */         }  return;
/*    */       }  }
/* 26 */      if ((new Object() {
/*    */         public boolean getValue(LevelAccessor world, BlockPos pos, String tag) {
/* 28 */           BlockEntity blockEntity = world.m_7702_(pos);
/* 29 */           if (blockEntity != null)
/* 30 */             return blockEntity.getPersistentData().m_128471_(tag); 
/* 31 */           return false;
/*    */         }
/* 33 */       }).getValue(world, BlockPos.m_274561_(x, y, z), "flag_day")) {
/* 34 */       if (!world.m_5776_()) {
/* 35 */         BlockPos _bp = BlockPos.m_274561_(x, y, z);
/* 36 */         BlockEntity _blockEntity = world.m_7702_(_bp);
/* 37 */         BlockState _bs = world.m_8055_(_bp);
/* 38 */         if (_blockEntity != null)
/* 39 */           _blockEntity.getPersistentData().m_128379_("flag_day", false); 
/* 40 */         if (world instanceof Level) { Level _level = (Level)world;
/* 41 */           _level.m_7260_(_bp, _bs, _bs, 3); }
/*    */       
/* 43 */       }  if (world instanceof Level) { Level _level = (Level)world;
/* 44 */         if (!_level.m_5776_()) {
/* 45 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:school_bell")), SoundSource.NEUTRAL, 3.0F, 1.0F);
/*    */         } else {
/* 47 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:school_bell")), SoundSource.NEUTRAL, 3.0F, 1.0F, false);
/*    */         }  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SchoolBellUpdateTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */