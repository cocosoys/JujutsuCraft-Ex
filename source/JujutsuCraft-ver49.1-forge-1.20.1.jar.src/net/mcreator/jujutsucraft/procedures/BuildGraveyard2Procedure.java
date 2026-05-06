/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade05Entity;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade12Entity;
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
/*     */ public class BuildGraveyard2Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z) {
/*  29 */     double x_pos = 0.0D;
/*  30 */     double y_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double grade = 0.0D;
/*  33 */     double kind = 0.0D;
/*  34 */     double entity_height = 0.0D;
/*  35 */     double entity_width = 0.0D;
/*  36 */     double sx = 0.0D;
/*  37 */     double sy = 0.0D;
/*  38 */     double sz = 0.0D;
/*  39 */     boolean boss_flag = false;
/*  40 */     boolean SUCCESS = false;
/*  41 */     boolean superBoss = false;
/*  42 */     if (world.m_6443_(CursedSpiritGrade12Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty() && world
/*  43 */       .m_6443_(CursedSpiritGrade05Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
/*  44 */       if (world instanceof Level) { Level _level = (Level)world;
/*  45 */         if (!_level.m_5776_()) {
/*  46 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  48 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  51 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  52 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  53 */        boss_flag = false;
/*  54 */       for (int index0 = 0; index0 < 4; index0++) {
/*  55 */         SUCCESS = false;
/*  56 */         for (int index1 = 0; index1 < 256; index1++) {
/*  57 */           if (!boss_flag) {
/*  58 */             entity_height = 6.0D;
/*  59 */             entity_width = 6.0D;
/*  60 */             x_pos = x;
/*  61 */             y_pos = y + 16.0D;
/*  62 */             z_pos = z;
/*     */             break;
/*     */           } 
/*  65 */           entity_height = 2.0D;
/*  66 */           entity_width = 2.0D;
/*  67 */           x_pos = x + (Math.random() - 0.5D) * 34.0D * 0.8D;
/*  68 */           y_pos = y - 8.0D;
/*  69 */           z_pos = z + (Math.random() - 0.5D) * 34.0D * 0.8D;
/*     */           
/*  71 */           for (int index2 = 0; index2 < 25; index2++) {
/*  72 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  73 */               Math.random() < 0.5D) {
/*  74 */               SUCCESS = true;
/*  75 */               sx = x_pos - entity_width * 0.5D;
/*  76 */               for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  77 */                 sz = z_pos - entity_width * 0.5D;
/*  78 */                 for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  79 */                   sy = y_pos;
/*  80 */                   for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  81 */                     if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  82 */                       SUCCESS = false;
/*     */                       break;
/*     */                     } 
/*  85 */                     sy++;
/*     */                   } 
/*  87 */                   if (!SUCCESS) {
/*     */                     break;
/*     */                   }
/*  90 */                   sz++;
/*     */                 } 
/*  92 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  95 */                 sx++;
/*     */               } 
/*  97 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */             
/* 102 */             y_pos++;
/*     */           } 
/* 104 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/* 108 */         if (!boss_flag)
/* 109 */         { boss_flag = true;
/* 110 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 111 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_12.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 112 */             if (entityToSpawn != null) {
/* 113 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */ 
/*     */           
/* 117 */           Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 118 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 119 */           for (Entity entityiterator : _entfound) {
/* 120 */             if (entityiterator instanceof CursedSpiritGrade12Entity) {
/*     */               
/* 122 */               Entity _ent = entityiterator;
/* 123 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 124 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 125 */                       (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*     */               }
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 132 */           y_pos = y + 2.0D;
/* 133 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 134 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_05.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 135 */             if (entityToSpawn != null) {
/* 136 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */ 
/*     */           
/* 140 */           _center = new Vec3(x_pos, y_pos, z_pos);
/* 141 */           _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 142 */           for (Entity entityiterator : _entfound) {
/* 143 */             if (entityiterator instanceof CursedSpiritGrade05Entity)
/*     */             {
/* 145 */               Entity _ent = entityiterator;
/* 146 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 147 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 148 */                       (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*     */               
/*     */               }
/*     */             }
/*     */           
/*     */           }
/*     */            }
/*     */         
/* 156 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 157 */           Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_25.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 158 */           if (entityToSpawn != null) {
/* 159 */             entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */           } }
/*     */       
/*     */       } 
/*     */       
/* 164 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 165 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildGraveyard2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */