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
/*    */ import net.minecraftforge.event.entity.living.LivingDeathEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenEntityDieBySourceProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityDeath(LivingDeathEvent event) {
/* 37 */     if (event != null && event.getEntity() != null) {
/* 38 */       execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), (Entity)event.getEntity(), event.getSource().m_7639_());
/*    */     }
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
/* 43 */     execute(null, world, entity, sourceentity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
/* 47 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 49 */     String pattern = "";
/* 50 */     String yyyy = "";
/* 51 */     String dd = "";
/* 52 */     String MM = "";
/* 53 */     JujutsucraftModVariables.PlayerVariables playerVars = (JujutsucraftModVariables.PlayerVariables)sourceentity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables());
/* 54 */     if (sourceentity instanceof net.minecraft.world.entity.player.Player && (
/* 55 */       playerVars.PlayerCurseTechnique == 15.0D || playerVars.PlayerCurseTechnique2 == 15.0D)) {
/* 56 */       MahitoThisEntityKillsAnotherOneProcedure.execute(world, entity, sourceentity);
/*    */     }
/*    */     
/* 59 */     if (entity instanceof net.minecraft.world.entity.LivingEntity) {
/* 60 */       if (entity instanceof net.minecraft.world.entity.animal.WaterAnimal || entity instanceof net.minecraft.world.entity.monster.Guardian || entity instanceof net.minecraft.world.entity.animal.axolotl.Axolotl || entity instanceof net.minecraft.world.entity.animal.Turtle || (!(entity instanceof net.minecraft.world.entity.animal.AbstractGolem) && (entity instanceof net.minecraft.world.entity.animal.Animal || entity instanceof net.minecraft.world.entity.ambient.Bat || entity instanceof net.minecraft.world.entity.animal.axolotl.Axolotl)) || entity instanceof net.minecraft.world.entity.monster.Spider || entity instanceof net.minecraft.world.entity.TamableAnimal) {
/*    */         return;
/*    */       }
/*    */       
/* 64 */       if (entity instanceof net.minecraft.world.entity.ambient.AmbientCreature || entity instanceof net.minecraft.world.entity.animal.Animal) {
/*    */         return;
/*    */       }
/* 67 */       if (entity.getPersistentData().m_128471_("CursedSpirit")) {
/*    */         return;
/*    */       }
/* 70 */       if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo"))) || entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:not_living")))) {
/*    */         return;
/*    */       }
/* 73 */       if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:transfigured_human"))) || entity
/* 74 */         .m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:ten_shadows_technique")))) {
/*    */         return;
/*    */       }
/* 77 */       if (GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID")) instanceof net.minecraft.world.entity.LivingEntity) {
/*    */         return;
/*    */       }
/* 80 */       yyyy = (new SimpleDateFormat("yyyy")).format(Calendar.getInstance().getTime());
/* 81 */       MM = (new SimpleDateFormat("MM")).format(Calendar.getInstance().getTime());
/* 82 */       dd = (new SimpleDateFormat("dd")).format(Calendar.getInstance().getTime());
/* 83 */       pattern = Component.m_237115_("jujutsu.message.higuruma_date").getString();
/* 84 */       pattern = pattern.replace("yyyy", yyyy).replace("MM", GetMonthProcedure.execute(MM)).replace("dd", dd);
/* 85 */       sourceentity.getPersistentData().m_128347_("kill_count", sourceentity.getPersistentData().m_128459_("kill_count") + 1.0D);
/* 86 */       if (sourceentity.getPersistentData().m_128459_("kill_count") >= 3.0D) {
/* 87 */         sourceentity.getPersistentData().m_128359_("crime1", 
/* 88 */             Component.m_237115_("jujutsu.message.higuruma10").getString().replace("[guilt]", Component.m_237115_("jujutsu.message.higuruma15").getString()).replace("[date]", pattern));
/*    */       } else {
/* 90 */         sourceentity.getPersistentData().m_128359_("crime1", 
/* 91 */             Component.m_237115_("jujutsu.message.higuruma10").getString().replace("[guilt]", Component.m_237115_("jujutsu.message.higuruma14").getString().replace("[entity]", entity.m_5446_().getString()))
/* 92 */             .replace("[date]", pattern));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntityDieBySourceProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */