/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ public class TodoAoiEntityDiesProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 14 */     if (entity == null) {
/*    */       return;
/*    */     }
/* 17 */     Vec3 _center = new Vec3(x, y, z);
/* 18 */     List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(64.0D), e -> true);
/* 19 */     for (Entity entityiterator : _entfound) {
/* 20 */       entityiterator.getPersistentData().m_128379_("flag_pendant", false);
/*    */     }
/*    */     
/* 23 */     Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/* 24 */       Mob mob = (Mob)entity; ((entity instanceof Mob) ? mob.m_5448_() : null).getPersistentData().m_128379_("flag_pendant", false);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TodoAoiEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */