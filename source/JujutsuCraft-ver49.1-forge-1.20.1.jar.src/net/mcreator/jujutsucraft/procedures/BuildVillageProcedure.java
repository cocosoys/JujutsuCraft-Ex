/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BuildVillageProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 23 */     boolean boss_flag = false;
/* 24 */     boolean SUCCESS = false;
/* 25 */     double x_pos = 0.0D;
/* 26 */     double y_pos = 0.0D;
/* 27 */     double z_pos = 0.0D;
/* 28 */     double grade = 0.0D;
/* 29 */     double kind = 0.0D;
/* 30 */     double entity_height = 0.0D;
/* 31 */     double entity_width = 0.0D;
/* 32 */     double sx = 0.0D;
/* 33 */     double sy = 0.0D;
/* 34 */     double sz = 0.0D;
/* 35 */     for (int index0 = 0; index0 < 1; index0++) {
/* 36 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 37 */         Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.JUJUTSU_SORCERER.get()).m_262496_(_level, BlockPos.m_274561_(x, y, z), MobSpawnType.MOB_SUMMONED);
/* 38 */         if (entityToSpawn != null) {
/* 39 */           entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */         } }
/*    */     
/*    */     } 
/* 43 */     for (int index1 = 0; index1 < 2; index1++) {
/* 44 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 45 */         Entity entityToSpawn = EntityType.f_20492_.m_262496_(_level, BlockPos.m_274561_(x, y, z), MobSpawnType.MOB_SUMMONED);
/* 46 */         if (entityToSpawn != null) {
/* 47 */           entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */         } }
/*    */     
/*    */     } 
/*    */     
/* 52 */     Vec3 _center = new Vec3(x, y, z);
/* 53 */     List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 54 */     for (Entity entityiterator : _entfound) {
/* 55 */       if (entityiterator instanceof net.mcreator.jujutsucraft.entity.JujutsuSorcererEntity) {
/*    */         
/* 57 */         Entity _ent = entityiterator;
/* 58 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 59 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 60 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 66 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 67 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "spreadplayers ~ ~ 4 24 under " + 
/* 68 */           Math.round(y + 8.0D) + " false @e[type=minecraft:villager,distance=..1]"); }
/* 69 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 70 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "spreadplayers ~ ~ 4 24 under " + 
/* 71 */           Math.round(y + 8.0D) + " false @e[type=jujutsucraft:jujutsu_sorcerer,distance=..1]"); }
/* 72 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 73 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildVillageProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */