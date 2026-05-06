/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.mcreator.jujutsucraft.entity.JogoHeadEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class JogoEntityDiesProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 21 */     if (entity == null)
/*    */       return; 
/* 23 */     if (!entity.m_6084_() && 
/* 24 */       entity.getPersistentData().m_128459_("skill") == -999.0D) {
/* 25 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 26 */         Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.JOGO_HEAD.get()).m_262496_(_level, BlockPos.m_274561_(x, y, z), MobSpawnType.MOB_SUMMONED);
/* 27 */         if (entityToSpawn != null) {
/* 28 */           entityToSpawn.m_146922_(entity.m_146908_());
/* 29 */           entityToSpawn.m_5618_(entity.m_146908_());
/* 30 */           entityToSpawn.m_5616_(entity.m_146908_());
/* 31 */           entityToSpawn.m_146926_(entity.m_146909_());
/* 32 */           entityToSpawn.m_20334_(entity.m_20184_().m_7096_(), entity.m_20184_().m_7098_(), entity.m_20184_().m_7094_());
/*    */         }  }
/*    */       
/* 35 */       if (!world.m_6443_(JogoHeadEntity.class, AABB.m_165882_(new Vec3(x, y, z), 4.0D, 4.0D, 4.0D), e -> true).isEmpty()) {
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 40 */         Entity entity1 = world.m_6443_(JogoHeadEntity.class, AABB.m_165882_(new Vec3(x, y, z), 4.0D, 4.0D, 4.0D), e -> true).stream().sorted((new Object() { Comparator<Entity> compareDistOf(double _x, double _y, double _z) { return Comparator.comparingDouble(_entcnd -> _entcnd.m_20275_(_x, _y, _z)); } }).compareDistOf(x, y, z)).findFirst().orElse(null); if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1; if (!_entity.m_9236_().m_5776_())
/* 41 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19606_, 30, 10, false, false));  }
/*    */       
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JogoEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */