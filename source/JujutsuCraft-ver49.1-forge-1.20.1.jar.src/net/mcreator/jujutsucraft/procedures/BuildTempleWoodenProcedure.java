/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade13Entity;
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
/*     */ import net.minecraft.tags.BlockTags;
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
/*     */ public class BuildTempleWoodenProcedure {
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
/*  41 */     if (world.m_6443_(CursedSpiritGrade13Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
/*  42 */       if (world instanceof Level) { Level _level = (Level)world;
/*  43 */         if (!_level.m_5776_()) {
/*  44 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  46 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  49 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  50 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  51 */        boss_flag = false;
/*  52 */       for (int index0 = 0; index0 < 20; index0++) {
/*  53 */         entity_height = 3.0D;
/*  54 */         entity_width = 2.0D;
/*  55 */         SUCCESS = false;
/*  56 */         for (int index1 = 0; index1 < 256; index1++) {
/*  57 */           if (!boss_flag) {
/*  58 */             entity_height = 8.0D;
/*  59 */             entity_width = 8.0D;
/*  60 */             x_pos = x;
/*  61 */             y_pos = y + 24.0D;
/*  62 */             z_pos = z;
/*     */             break;
/*     */           } 
/*  65 */           entity_height = 3.0D;
/*  66 */           entity_width = 2.0D;
/*  67 */           x_pos = x + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  68 */           y_pos = y - 20.0D;
/*  69 */           z_pos = z + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*     */           
/*  71 */           for (int index2 = 0; index2 < 24; index2++) {
/*  72 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  73 */               !world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_204336_(BlockTags.create(new ResourceLocation("minecraft:slabs")))) {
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
/* 101 */             y_pos++;
/*     */           } 
/* 103 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/* 107 */         if (!boss_flag) {
/* 108 */           boss_flag = true;
/* 109 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 110 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_13.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 111 */             if (entityToSpawn != null) {
/* 112 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */ 
/*     */           
/* 116 */           Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 117 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 118 */           for (Entity entityiterator : _entfound) {
/* 119 */             if (entityiterator instanceof CursedSpiritGrade13Entity)
/*     */             {
/* 121 */               Entity _ent = entityiterator;
/* 122 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 123 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 124 */                       (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {PersistenceRequired:1b}");
/*     */               }
/*     */             }
/*     */           
/*     */           }
/*     */         
/*     */         } else {
/*     */           
/* 132 */           grade = 3.0D;
/* 133 */           for (int index6 = 0; index6 < 256; ) {
/* 134 */             kind = Math.round(Math.random() * 18.0D);
/* 135 */             if (kind == 7.0D) {
/*     */               index6++;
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


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildTempleWoodenProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */