/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade16Entity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class BuildTowerTempleProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z) {
/*  28 */     boolean boss_flag = false;
/*  29 */     boolean SUCCESS = false;
/*  30 */     double x_pos = 0.0D;
/*  31 */     double y_pos = 0.0D;
/*  32 */     double z_pos = 0.0D;
/*  33 */     double grade = 0.0D;
/*  34 */     double kind = 0.0D;
/*  35 */     double entity_height = 0.0D;
/*  36 */     double entity_width = 0.0D;
/*  37 */     double sx = 0.0D;
/*  38 */     double sy = 0.0D;
/*  39 */     double sz = 0.0D;
/*  40 */     if (world.m_6443_(CursedSpiritGrade16Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
/*  41 */       if (world instanceof Level) { Level _level = (Level)world;
/*  42 */         if (!_level.m_5776_()) {
/*  43 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  45 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  48 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  49 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  50 */        boss_flag = false;
/*  51 */       int index0 = 0; if (index0 < 1) {
/*  52 */         SUCCESS = false;
/*  53 */         for (int index1 = 0; index1 < 256; index1++) {
/*  54 */           x_pos = x;
/*  55 */           y_pos = y + 1.0D;
/*  56 */           z_pos = z;
/*  57 */           if (!boss_flag) {
/*  58 */             entity_height = 3.0D;
/*  59 */             entity_width = 2.0D;
/*     */           } else {
/*  61 */             entity_height = 3.0D;
/*  62 */             entity_width = 2.0D;
/*     */           } 
/*  64 */           for (int index2 = 0; index2 < 4; index2++) {
/*  65 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos))) {
/*  66 */               SUCCESS = true;
/*  67 */               sx = x_pos - entity_width * 0.5D;
/*  68 */               for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  69 */                 sz = z_pos - entity_width * 0.5D;
/*  70 */                 for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  71 */                   sy = y_pos;
/*  72 */                   for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  73 */                     if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  74 */                       SUCCESS = false;
/*     */                       break;
/*     */                     } 
/*  77 */                     sy++;
/*     */                   } 
/*  79 */                   if (!SUCCESS) {
/*     */                     break;
/*     */                   }
/*  82 */                   sz++;
/*     */                 } 
/*  84 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  87 */                 sx++;
/*     */               } 
/*  89 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/*     */             } 
/*  93 */             y_pos++;
/*     */           } 
/*  95 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/*  99 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 100 */           Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_16.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 101 */           if (entityToSpawn != null) {
/* 102 */             entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */           } }
/*     */ 
/*     */         
/* 106 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 107 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 108 */         for (Entity entityiterator : _entfound) {
/* 109 */           if (entityiterator instanceof CursedSpiritGrade16Entity) {
/*     */             
/* 111 */             Entity _ent = entityiterator;
/* 112 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 113 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 114 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 122 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 123 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildTowerTempleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */