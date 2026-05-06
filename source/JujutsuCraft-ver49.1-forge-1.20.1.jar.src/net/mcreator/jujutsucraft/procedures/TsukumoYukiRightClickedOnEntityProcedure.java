/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class TsukumoYukiRightClickedOnEntityProcedure {
/*    */   public static void execute(Entity sourceentity) {
/* 11 */     if (sourceentity == null)
/*    */       return; 
/* 13 */     if (sourceentity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)sourceentity;
/* 14 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:mastery_simple_domain"));
/* 15 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 16 */       if (!_ap.m_8193_())
/* 17 */         for (String criteria : _ap.m_8219_())
/* 18 */           _player.m_8960_().m_135988_(_adv, criteria);   }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TsukumoYukiRightClickedOnEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */