/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.event.entity.living.LivingHealEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenEntityHealedProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityHealed(LivingHealEvent event) {
/* 16 */     execute((Event)event, (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 20 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/* 24 */     if (entity == null)
/*    */       return; 
/* 26 */     OgiZeninPassiveSkillProcedure.execute(entity);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenEntityHealedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */