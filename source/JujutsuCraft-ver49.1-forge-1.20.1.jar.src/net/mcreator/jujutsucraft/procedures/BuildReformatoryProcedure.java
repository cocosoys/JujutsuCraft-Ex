/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade01Entity;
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
/*     */ public class BuildReformatoryProcedure {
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
/*  41 */     if (world.m_6443_(CursedSpiritGrade01Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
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
/*  57 */           x_pos = x + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  58 */           y_pos = y + Math.random() * 0.1D;
/*  59 */           z_pos = z + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  60 */           for (int index2 = 0; index2 < 25; index2++) {
/*  61 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  62 */               !world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_204336_(BlockTags.create(new ResourceLocation("minecraft:slabs")))) {
/*  63 */               SUCCESS = true;
/*  64 */               sx = x_pos - entity_width * 0.5D;
/*  65 */               for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  66 */                 sz = z_pos - entity_width * 0.5D;
/*  67 */                 for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  68 */                   sy = y_pos;
/*  69 */                   for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  70 */                     if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  71 */                       SUCCESS = false;
/*     */                       break;
/*     */                     } 
/*  74 */                     sy++;
/*     */                   } 
/*  76 */                   if (!SUCCESS) {
/*     */                     break;
/*     */                   }
/*  79 */                   sz++;
/*     */                 } 
/*  81 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  84 */                 sx++;
/*     */               } 
/*  86 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/*     */             } 
/*  90 */             y_pos++;
/*     */           } 
/*  92 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/*  96 */         if (!boss_flag) {
/*  97 */           boss_flag = true;
/*  98 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  99 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_01.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 100 */             if (entityToSpawn != null) {
/* 101 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */ 
/*     */           
/* 105 */           Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 106 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 107 */           for (Entity entityiterator : _entfound) {
/* 108 */             if (entityiterator instanceof CursedSpiritGrade01Entity)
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
/* 121 */           grade = 3.0D;
/* 122 */           for (int index6 = 0; index6 < 256; ) {
/* 123 */             kind = Math.round(Math.random() * 19.0D);
/* 124 */             if (kind == 7.0D) {
/*     */               index6++;
/*     */             }
/*     */           } 
/*     */           
/* 129 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 130 */             _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 131 */                   (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_" + 
/* 132 */                 Math.round(grade) + Math.round(kind)); }
/*     */         
/*     */         } 
/* 135 */       }  if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 136 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildReformatoryProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */