/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade37Entity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.item.ItemEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.GameRules;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class FushiguroTojiEntityDiesProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 26 */     if (entity == null)
/*    */       return; 
/* 28 */     double rnd = 0.0D;
/* 29 */     if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46135_)) {
/* 30 */       if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroTojiEntity)
/* 31 */       { rnd = Math.ceil(Math.random() * 3.0D);
/* 32 */         if (rnd == 1.0D)
/* 33 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 34 */             ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)JujutsucraftModItems.SPLIT_SOUL_KATANA.get()));
/* 35 */             entityToSpawn.m_32010_(10);
/* 36 */             _level.m_7967_((Entity)entityToSpawn); }
/*    */            }
/* 38 */         else if (rnd == 2.0D)
/* 39 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 40 */             ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN.get()));
/* 41 */             entityToSpawn.m_32010_(10);
/* 42 */             _level.m_7967_((Entity)entityToSpawn); }
/*    */           
/*    */            }
/* 45 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 46 */           ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)JujutsucraftModItems.PLAYFUL_CLOUD.get()));
/* 47 */           entityToSpawn.m_32010_(10);
/* 48 */           _level.m_7967_((Entity)entityToSpawn); }
/*    */         
/*    */          }
/*    */       
/* 52 */       else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 53 */         ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)JujutsucraftModItems.PLAYFUL_CLOUD.get()));
/* 54 */         entityToSpawn.m_32010_(10);
/* 55 */         _level.m_7967_((Entity)entityToSpawn); }
/*    */     
/*    */     }
/*    */     
/* 59 */     if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroTojiEntity) {
/* 60 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 61 */         Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_37.get()).m_262496_(_level, BlockPos.m_274561_(x, y, z), MobSpawnType.MOB_SUMMONED);
/* 62 */         if (entityToSpawn != null) {
/* 63 */           entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */         } }
/*    */       
/* 66 */       if (!world.m_6443_(CursedSpiritGrade37Entity.class, AABB.m_165882_(new Vec3(x, y, z), 4.0D, 4.0D, 4.0D), e -> true).isEmpty()) {
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 71 */         Entity entity1 = world.m_6443_(CursedSpiritGrade37Entity.class, AABB.m_165882_(new Vec3(x, y, z), 4.0D, 4.0D, 4.0D), e -> true).stream().sorted((new Object() { Comparator<Entity> compareDistOf(double _x, double _y, double _z) { return Comparator.comparingDouble(_entcnd -> _entcnd.m_20275_(_x, _y, _z)); } }).compareDistOf(x, y, z)).findFirst().orElse(null); if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1; if (!_entity.m_9236_().m_5776_())
/* 72 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19606_, 5, 9, false, false));  }
/*    */       
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FushiguroTojiEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */