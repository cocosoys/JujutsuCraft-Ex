/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade03Entity;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade29Entity;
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
/*     */ public class BuildGate1Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z) {
/*  29 */     boolean boss_flag = false;
/*  30 */     boolean SUCCESS = false;
/*  31 */     double x_pos = 0.0D;
/*  32 */     double y_pos = 0.0D;
/*  33 */     double z_pos = 0.0D;
/*  34 */     double grade = 0.0D;
/*  35 */     double kind = 0.0D;
/*  36 */     double entity_height = 0.0D;
/*  37 */     double entity_width = 0.0D;
/*  38 */     double sx = 0.0D;
/*  39 */     double sy = 0.0D;
/*  40 */     double sz = 0.0D;
/*  41 */     if (world.m_6443_(CursedSpiritGrade03Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty() && world
/*  42 */       .m_6443_(CursedSpiritGrade29Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
/*  43 */       if (world instanceof Level) { Level _level = (Level)world;
/*  44 */         if (!_level.m_5776_()) {
/*  45 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  47 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  50 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  51 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  52 */        boss_flag = false;
/*  53 */       int index0 = 0; if (index0 < 1) {
/*  54 */         SUCCESS = false;
/*  55 */         for (int index1 = 0; index1 < 256; index1++) {
/*  56 */           if (!boss_flag) {
/*  57 */             entity_height = 4.0D;
/*  58 */             entity_width = 4.0D;
/*  59 */             x_pos = x;
/*  60 */             y_pos = y + -4.0D;
/*  61 */             z_pos = z;
/*     */             break;
/*     */           } 
/*  64 */           entity_height = 2.0D;
/*  65 */           entity_width = 2.0D;
/*  66 */           x_pos = x + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  67 */           y_pos = y - 2.0D;
/*  68 */           z_pos = z + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*     */           
/*  70 */           for (int index2 = 0; index2 < 24; index2++) {
/*  71 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  72 */               Math.random() < 0.5D) {
/*  73 */               SUCCESS = true;
/*  74 */               sx = x_pos - entity_width * 0.5D;
/*  75 */               for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  76 */                 sz = z_pos - entity_width * 0.5D;
/*  77 */                 for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  78 */                   sy = y_pos;
/*  79 */                   for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  80 */                     if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  81 */                       SUCCESS = false;
/*     */                       break;
/*     */                     } 
/*  84 */                     sy++;
/*     */                   } 
/*  86 */                   if (!SUCCESS) {
/*     */                     break;
/*     */                   }
/*  89 */                   sz++;
/*     */                 } 
/*  91 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  94 */                 sx++;
/*     */               } 
/*  96 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */             
/* 101 */             y_pos++;
/*     */           } 
/* 103 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/* 107 */         if (Math.random() < 0.1D)
/* 108 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 109 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_03.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 110 */             if (entityToSpawn != null) {
/* 111 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */ 
/*     */           
/* 115 */           Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 116 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 117 */           for (Entity entityiterator : _entfound) {
/* 118 */             if (entityiterator instanceof CursedSpiritGrade03Entity) {
/*     */               
/* 120 */               Entity _ent = entityiterator;
/* 121 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 122 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 123 */                       (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*     */               }
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/* 130 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 131 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */           
/*     */            }
/* 134 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 135 */           Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_29.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 136 */           if (entityToSpawn != null)
/* 137 */             entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);  }
/*     */       
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildGate1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */