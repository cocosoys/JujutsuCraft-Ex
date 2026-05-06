/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.TamableAnimal;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class SummonCrowProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 18 */     if (entity == null)
/*    */       return; 
/* 20 */     Entity entity_a = null;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double loop_num = 0.0D;
/* 25 */     double HP = 0.0D;
/* 26 */     if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/* 27 */       entity.getPersistentData().m_128347_("friend_num", Math.random());
/*    */     }
/* 29 */     loop_num = (3L + Math.round(Math.random() * 3.0D));
/* 30 */     for (int index0 = 0; index0 < (int)loop_num; index0++) {
/* 31 */       for (int index1 = 0; index1 < 64; index1++) {
/* 32 */         x_pos = x + (Math.random() - 0.5D) * 20.0D;
/* 33 */         y_pos = y + 8.0D + Math.random() * 12.0D;
/* 34 */         z_pos = z + (Math.random() - 0.5D) * 20.0D;
/* 35 */         if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 36 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 37 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.CROW.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 38 */             if (entityinstance != null) {
/* 39 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 40 */               if (entityinstance instanceof TamableAnimal) { TamableAnimal _toTame = (TamableAnimal)entityinstance; if (entity instanceof Player) { Player _owner = (Player)entity;
/* 41 */                   _toTame.m_21828_(_owner); }  }
/* 42 */                entityinstance.getPersistentData().m_128347_("friend_num", entity.getPersistentData().m_128459_("friend_num"));
/* 43 */               _serverLevel.m_7967_(entityinstance);
/*    */             }  }
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 50 */     if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 51 */         _player.m_5661_((Component)Component.m_237113_(Component.m_237115_("jujutsu.message.crow1").getString()), false);  }
/*    */     
/* 53 */     Entity _ent = entity;
/* 54 */     if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 55 */       _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 56 */             .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "playsound ui.button.click master @s"); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonCrowProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */