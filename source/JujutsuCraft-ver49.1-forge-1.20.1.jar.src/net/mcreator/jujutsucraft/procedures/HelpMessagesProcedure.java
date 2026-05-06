/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.player.AdvancementEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.ModList;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class HelpMessagesProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onAdvancement(AdvancementEvent event) {
/* 23 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getAdvancement(), (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Advancement advancement, Entity entity) {
/* 27 */     execute(null, world, advancement, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Advancement advancement, Entity entity) {
/* 31 */     if (advancement == null || entity == null)
/*    */       return; 
/* 33 */     if (entity.m_9236_().m_5776_()) {
/* 34 */       if (world instanceof Level) { Level _lvl0 = (Level)world; if (_lvl0.m_7654_() != null && _lvl0.m_7654_().m_129889_().m_136041_(new ResourceLocation("jujutsucraft:advancement_select_technique")).equals(advancement) && 
/* 35 */           !ModList.get().isLoaded("minepiece")) {
/* 36 */           if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 37 */               _player.m_5661_((Component)Component.m_237113_("§3§n" + OverlayKeyRProcedure.execute(entity) + ": " + Component.m_237115_("minepiece.message.help.change_skill").getString()), false);  }
/* 38 */            if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 39 */               _player.m_5661_((Component)Component.m_237113_("§3§n" + OverlayKeyZProcedure.execute(entity) + ": " + Component.m_237115_("minepiece.message.help.use_skill").getString()), false);  }
/* 40 */            if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 41 */               _player.m_5661_((Component)Component.m_237113_("§3§n" + Component.m_237115_("minepiece.message.help.guard").getString()), false);  }
/*    */         
/*    */         }  }
/* 44 */        if (world instanceof Level) { Level _lvl8 = (Level)world; if (_lvl8.m_7654_() != null && _lvl8.m_7654_().m_129889_().m_136041_(new ResourceLocation("jujutsucraft:reverse_cursed_technique_1")).equals(advancement) && 
/* 45 */           entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 46 */             _player.m_5661_((Component)Component.m_237113_("§3§n" + OverlayKeyMProcedure.execute(entity) + Component.m_237115_("jujutsucraft.message.help.use_reverse_cursed_technique").getString()), false);  }
/*    */          }
/* 48 */        if (world instanceof Level) { Level _lvl11 = (Level)world; if (_lvl11.m_7654_() != null && _lvl11.m_7654_().m_129889_().m_136041_(new ResourceLocation("jujutsucraft:mastery_domain_amplification")).equals(advancement) && 
/* 49 */           entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 50 */             _player.m_5661_((Component)Component.m_237113_("§3§n" + OverlayKeyNProcedure.execute(entity) + Component.m_237115_("jujutsucraft.message.help.use_domain_amplification").getString()), false);  }
/*    */          }
/* 52 */        if (world instanceof Level) { Level _lvl14 = (Level)world; if (_lvl14.m_7654_() != null && _lvl14.m_7654_().m_129889_().m_136041_(new ResourceLocation("jujutsucraft:mastery_simple_domain")).equals(advancement) && 
/* 53 */           entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 54 */             _player.m_5661_((Component)Component.m_237113_("§3§n" + OverlayKeyGProcedure.execute(entity) + Component.m_237115_("jujutsucraft.message.help.use_simple_domain").getString()), false);  }
/*    */          }
/* 56 */        if (world instanceof Level) { Level _lvl17 = (Level)world; if (_lvl17.m_7654_() != null && _lvl17.m_7654_().m_129889_().m_136041_(new ResourceLocation("jujutsucraft:mastery_falling_blossom_emotion")).equals(advancement) && 
/* 57 */           entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 58 */             _player.m_5661_((Component)Component.m_237113_("§3§n" + Component.m_237115_("jujutsucraft.message.help.use_falling_blossom_emotion").getString()), false);  }
/*    */          }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HelpMessagesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */