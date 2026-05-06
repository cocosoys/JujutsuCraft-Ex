/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.ParticleTypes;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ public class AttackBeastProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     boolean rotate = false;
/* 20 */     double x_pos = 0.0D;
/* 21 */     double y_pos = 0.0D;
/* 22 */     double z_pos = 0.0D;
/* 23 */     double HP = 0.0D;
/* 24 */     double yaw = 0.0D;
/* 25 */     double pitch = 0.0D;
/* 26 */     double level_jump = 0.0D;
/* 27 */     double level = 0.0D;
/* 28 */     double level_speed = 0.0D;
/* 29 */     double dis = 0.0D;
/* 30 */     double distance = 0.0D;
/* 31 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 32 */     if (entity.getPersistentData().m_128459_("cnt1") % 20.0D == 5.0D && GetDistanceProcedure.execute(entity) > 6.0D) {
/* 33 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/* 34 */         Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/* 35 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/* 36 */         mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/* 37 */         RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*    */       }
/* 39 */       else if (!(entity instanceof net.minecraft.world.entity.player.Player)) {
/*    */         
/* 41 */         Vec3 _center = new Vec3(x, y, z);
/* 42 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(16.0D), e -> true);
/* 43 */         for (Entity entityiterator : _entfound) {
/* 44 */           if (entity != entityiterator && 
/* 45 */             LogicAttackProcedure.execute(world, entity, entityiterator)) {
/* 46 */             rotate = true;
/* 47 */             x_pos = entityiterator.m_20185_();
/* 48 */             y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/* 49 */             z_pos = entityiterator.m_20189_();
/* 50 */             RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*    */ 
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 58 */       entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/* 59 */       entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/* 60 */       entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/* 61 */       GetPowerFixProcedure.execute(entity);
/* 62 */       entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 0.75D, entity.getPersistentData().m_128459_("y_power") * 0.75D + 0.25D, entity.getPersistentData().m_128459_("z_power") * 0.75D));
/* 63 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 64 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 5, 0.1D, 0.0D, 0.1D, 0.25D); }
/*    */     
/* 66 */     }  entity.getPersistentData().m_128347_("Damage", 9.0D);
/* 67 */     entity.getPersistentData().m_128347_("Range", (2.0F + entity.m_20206_()));
/* 68 */     entity.getPersistentData().m_128347_("knockback", Math.random() * 1.25D);
/* 69 */     entity.getPersistentData().m_128347_("effect", 8.0D);
/* 70 */     entity.getPersistentData().m_128379_("swing", true);
/* 71 */     entity.getPersistentData().m_128379_("attack", true);
/* 72 */     RangeAttackProcedure.execute(world, x, y + entity.m_20206_() * 0.5D, z, entity);
/* 73 */     if (entity.getPersistentData().m_128459_("cnt1") > 40.0D) {
/* 74 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */     }
/* 76 */     entity.getPersistentData().m_128379_("attack", true);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackBeastProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */