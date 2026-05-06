/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundSource;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class InfinityProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     double timer = 0.0D;
/* 19 */     double strength = 0.0D;
/* 20 */     if (entity.getPersistentData().m_128471_("infinity")) {
/* 21 */       entity.getPersistentData().m_128379_("infinity", false);
/*    */     } else {
/* 23 */       entity.getPersistentData().m_128379_("infinity", true);
/*    */     } 
/* 25 */     if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 26 */         _player.m_5661_((Component)Component.m_237113_(Component.m_237115_("jujutsu.technique.infinity").getString() + ": " + Component.m_237115_("jujutsu.technique.infinity").getString()), false);  }
/* 27 */      if (entity.getPersistentData().m_128471_("infinity"))
/* 28 */     { if (world instanceof Level) { Level _level = (Level)world;
/* 29 */         if (!_level.m_5776_()) {
/* 30 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:frame_set")), SoundSource.NEUTRAL, 0.5F, 1.1F);
/*    */         } else {
/* 32 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:frame_set")), SoundSource.NEUTRAL, 0.5F, 1.1F, false);
/*    */         }
/*    */          }
/*    */        }
/* 36 */     else if (world instanceof Level) { Level _level = (Level)world;
/* 37 */       if (!_level.m_5776_()) {
/* 38 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:frame_set")), SoundSource.NEUTRAL, 0.5F, 0.9F);
/*    */       } else {
/* 40 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:frame_set")), SoundSource.NEUTRAL, 0.5F, 0.9F, false);
/*    */       }  }
/*    */ 
/*    */     
/* 44 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\InfinityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */