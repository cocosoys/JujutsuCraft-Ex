/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TechniqueRika2Procedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     boolean logic_a = false;
/* 17 */     boolean pitch = false;
/* 18 */     Entity entity_rika = null;
/* 19 */     String STR1 = "";
/* 20 */     double dis = 0.0D;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     double yaw = 0.0D;
/* 25 */     double picth = 0.0D;
/* 26 */     double yaw2 = 0.0D;
/* 27 */     double pitch2 = 0.0D;
/* 28 */     double HP = 0.0D;
/* 29 */     double power = 0.0D;
/* 30 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 31 */     if (!(entity instanceof Player)) {
/* 32 */       entity.getPersistentData().m_128379_("PRESS_Z", true);
/*    */     }
/* 34 */     if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 35 */       power = Math.round((20.0D - entity.getPersistentData().m_128459_("cnt1")) * 0.25D);
/* 36 */       STR1 = Component.m_237115_("jujutsu.message.long_press").getString();
/* 37 */       for (int index0 = 0; index0 < (int)power; index0++) {
/* 38 */         STR1 = "■" + STR1 + "■";
/*    */       }
/* 40 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 41 */           _player.m_5661_((Component)Component.m_237113_(STR1), true);  }
/* 42 */        if (entity.getPersistentData().m_128459_("cnt1") >= 20.0D) {
/* 43 */         if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 44 */             _player.m_5661_((Component)Component.m_237113_(""), true);  }
/* 45 */          entity_rika = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("RIKA_UUID"));
/* 46 */         if ((entity_rika instanceof net.mcreator.jujutsucraft.entity.RikaEntity || entity_rika instanceof net.mcreator.jujutsucraft.entity.Rika2Entity) && 
/* 47 */           entity.getPersistentData().m_128459_("friend_num") == entity_rika.getPersistentData().m_128459_("friend_num")) {
/* 48 */           entity_rika.getPersistentData().m_128347_("despawn_flag", 2.0D);
/*    */         }
/*    */ 
/*    */         
/* 52 */         boolean _setval = true;
/* 53 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */               capability.noChangeTechnique = _setval;
/*    */               
/*    */               capability.syncPlayerVariables(entity);
/*    */             });
/* 58 */         KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/* 59 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */       } 
/*    */     } else {
/* 62 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 63 */           _player.m_5661_((Component)Component.m_237113_(""), true);  }
/* 64 */        entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueRika2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */