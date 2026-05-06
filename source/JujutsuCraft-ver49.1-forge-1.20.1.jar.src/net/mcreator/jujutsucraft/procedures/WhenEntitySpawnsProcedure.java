/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Calendar;
/*    */ import javax.annotation.Nullable;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.EntityJoinLevelEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenEntitySpawnsProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntitySpawned(EntityJoinLevelEvent event) {
/* 25 */     execute((Event)event, (LevelAccessor)event.getLevel(), event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 29 */     execute(null, world, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
/* 33 */     if (entity == null)
/*    */       return; 
/* 35 */     String dd = "";
/* 36 */     String MM = "";
/* 37 */     String pattern = "";
/* 38 */     String yyyy = "";
/* 39 */     if (!(JujutsucraftModVariables.MapVariables.get(world)).config_doVanillaMobSpawning && 
/* 40 */       entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:vanilla_mob")))) {
/* 41 */       if (event != null && event.isCancelable()) {
/* 42 */         event.setCanceled(true);
/*    */       }
/*    */       
/*    */       return;
/*    */     } 
/* 47 */     if (!entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) && !entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living"))) && (
/* 48 */       entity.getPersistentData().m_128461_("crime3").isEmpty() || Math.random() < 0.1D)) {
/* 49 */       pattern = Component.m_237115_("jujutsu.message.higuruma_date").getString();
/* 50 */       yyyy = (new SimpleDateFormat("yyyy")).format(Calendar.getInstance().getTime());
/* 51 */       MM = (new SimpleDateFormat("MM")).format(Calendar.getInstance().getTime());
/* 52 */       dd = (new SimpleDateFormat("dd")).format(Calendar.getInstance().getTime());
/* 53 */       entity.getPersistentData().m_128359_("crime3", Component.m_237115_("jujutsu.message.higuruma10").getString().replace("[guilt]", Component.m_237115_("jujutsu.message.higuruma11").getString()).replace("[date]", pattern
/* 54 */             .replace("yyyy", yyyy).replace("MM", GetMonthProcedure.execute(MM)).replace("dd", dd)));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntitySpawnsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */