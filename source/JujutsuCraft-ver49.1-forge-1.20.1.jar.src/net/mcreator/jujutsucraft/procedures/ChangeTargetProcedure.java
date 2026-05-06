/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import java.util.function.BiFunction;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.entity.PathfinderMob;
/*    */ import net.minecraft.world.entity.ai.goal.Goal;
/*    */ import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.event.entity.living.LivingDamageEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class ChangeTargetProcedure
/*    */ {
/*    */   private static LivingDamageEvent _event;
/*    */   
/*    */   @SubscribeEvent
/*    */   public static void onLivingDamage(LivingDamageEvent event) {
/* 31 */     _event = event;
/* 32 */     execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), (Entity)event.getEntity(), event.getSource().m_7639_());
/*    */   }
/*    */   
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
/* 36 */     execute(null, world, entity, sourceentity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
/* 40 */     Entity entity_a = null;
/* 41 */     if (event == null || entity == null || sourceentity == null)
/* 42 */       return;  if (entity == sourceentity) {
/*    */       return;
/*    */     }
/* 45 */     if (!sourceentity.getPersistentData().m_128461_("OWNER_UUID").isEmpty())
/*    */     {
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
/* 57 */       entity_a = (new BiFunction<LevelAccessor, String, Entity>() { public Entity apply(LevelAccessor levelAccessor, String uuid) { if (levelAccessor instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)levelAccessor; try { return serverLevel.m_8791_(UUID.fromString(uuid)); } catch (Exception exception) {} }  return null; } }).apply(world, sourceentity.getPersistentData().m_128461_("OWNER_UUID"));
/*    */     }
/*    */     
/* 60 */     if (entity_a instanceof LivingEntity) sourceentity = entity_a; 
/* 61 */     if (!entity.m_6084_() || !sourceentity.m_6084_())
/*    */       return; 
/* 63 */     if (entity instanceof Mob) { Mob _entity = (Mob)entity; if (sourceentity instanceof LivingEntity) { LivingEntity _ent = (LivingEntity)sourceentity;
/* 64 */         _entity.m_6710_(_ent);
/* 65 */         _entity.getPersistentData().m_128359_("TARGET_UUID", ""); }
/*    */        }
/* 67 */      if (entity instanceof PathfinderMob) { PathfinderMob _pathfinderMob = (PathfinderMob)entity; if (sourceentity instanceof LivingEntity) { LivingEntity _ent = (LivingEntity)sourceentity;
/* 68 */         _pathfinderMob.f_21346_.m_25352_(1, (Goal)new HurtByTargetGoal(_pathfinderMob, new Class[0])); }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ChangeTargetProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */