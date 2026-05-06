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
/*    */ public class CoffinOfTheIronMountainProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     entity.getPersistentData().m_128347_("select", 4.0D);
/* 17 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/* 18 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D && 
/* 19 */       world instanceof Level) { Level _level = (Level)world;
/* 20 */       if (!_level.m_5776_()) {
/* 21 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 3.0F, 1.0F);
/*    */       } else {
/* 23 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:flame_explode")), SoundSource.NEUTRAL, 3.0F, 1.0F, false);
/*    */       }  }
/*    */ 
/*    */     
/* 27 */     PlayAnimationProcedure.execute(world, entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CoffinOfTheIronMountainProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */