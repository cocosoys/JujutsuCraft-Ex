/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade02Entity;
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
/*     */ public class BuildSchoolProcedure {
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
/*  40 */     if (world.m_6443_(CursedSpiritGrade02Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
/*  41 */       if (world instanceof Level) { Level _level = (Level)world;
/*  42 */         if (!_level.m_5776_()) {
/*  43 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:school_bell")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  45 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:school_bell")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  48 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  49 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  50 */        boss_flag = false;
/*  51 */       for (int index0 = 0; index0 < 48; index0++) {
/*  52 */         SUCCESS = false;
/*  53 */         for (int index1 = 0; index1 < 256; index1++) {
/*  54 */           entity_height = 2.0D;
/*  55 */           entity_width = 2.0D;
/*  56 */           x_pos = x + (Math.random() - 0.5D) * 90.0D * 0.8D;
/*  57 */           y_pos = y - 24.0D;
/*  58 */           z_pos = z + (Math.random() - 0.5D) * 90.0D * 0.8D;
/*  59 */           for (int index2 = 0; index2 < 30; index2++) {
/*  60 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  61 */               Math.random() < 0.5D) {
/*  62 */               SUCCESS = true;
/*  63 */               sx = x_pos - entity_width * 0.5D;
/*  64 */               for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  65 */                 sz = z_pos - entity_width * 0.5D;
/*  66 */                 for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  67 */                   sy = y_pos;
/*  68 */                   for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  69 */                     if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  70 */                       SUCCESS = false;
/*     */                       break;
/*     */                     } 
/*  73 */                     sy++;
/*     */                   } 
/*  75 */                   if (!SUCCESS) {
/*     */                     break;
/*     */                   }
/*  78 */                   sz++;
/*     */                 } 
/*  80 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  83 */                 sx++;
/*     */               } 
/*  85 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */             
/*  90 */             y_pos++;
/*     */           } 
/*  92 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/*  96 */         if (!boss_flag) {
/*  97 */           boss_flag = true;
/*  98 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  99 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_02.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 100 */             if (entityToSpawn != null) {
/* 101 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */ 
/*     */           
/* 105 */           Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 106 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 107 */           for (Entity entityiterator : _entfound) {
/* 108 */             if (entityiterator instanceof CursedSpiritGrade02Entity)
/*     */             {
/* 110 */               Entity _ent = entityiterator;
/* 111 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 112 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 113 */                       (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*     */               }
/*     */             }
/*     */           
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 121 */           if (Math.random() < 0.9D) {
/* 122 */             grade = 3.0D;
/* 123 */             for (int index6 = 0; index6 < 256; ) {
/* 124 */               kind = Math.round(Math.ceil(Math.random() * 19.0D));
/* 125 */               if (kind == 7.0D) {
/*     */                 index6++;
/*     */               }
/*     */             } 
/*     */           } else {
/*     */             
/* 131 */             grade = 2.0D;
/* 132 */             for (int index7 = 0; index7 < 256; ) {
/* 133 */               kind = Math.round(Math.ceil(Math.random() * 12.0D));
/* 134 */               if (kind != 4.0D && kind != 5.0D && kind != 9.0D && kind != 10.0D && kind != 11.0D && kind != 12.0D) {
/*     */                 index7++;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 140 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 141 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 142 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_" + 
/* 143 */                 Math.round(grade) + Math.round(kind)); }
/*     */         
/*     */         } 
/* 146 */       }  if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 147 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildSchoolProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */