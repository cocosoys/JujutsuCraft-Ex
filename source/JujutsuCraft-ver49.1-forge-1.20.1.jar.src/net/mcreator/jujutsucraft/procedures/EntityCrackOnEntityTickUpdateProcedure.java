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
/*    */ public class EntityCrackOnEntityTickUpdateProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 15 */     if (entity == null)
/*    */       return; 
/* 17 */     Entity entity_a = null;
/* 18 */     if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 19 */       entity.getPersistentData().m_128347_("cnt3", 1.0D);
/* 20 */       if (world instanceof Level) { Level _level = (Level)world;
/* 21 */         if (!_level.m_5776_()) {
/* 22 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*    */         } else {
/* 24 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*    */         }  }
/*    */     
/*    */     } 
/* 28 */     entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 29 */     if (entity_a instanceof net.minecraft.world.entity.LivingEntity) {
/* 30 */       if (entity_a.getPersistentData().m_128459_("skill") <= 0.0D) {
/* 31 */         entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/*    */       }
/*    */     } else {
/* 34 */       entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/*    */     } 
/* 36 */     if (entity.getPersistentData().m_128459_("cnt3") > 20.0D && 
/* 37 */       !entity.m_9236_().m_5776_())
/* 38 */       entity.m_146870_(); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityCrackOnEntityTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */