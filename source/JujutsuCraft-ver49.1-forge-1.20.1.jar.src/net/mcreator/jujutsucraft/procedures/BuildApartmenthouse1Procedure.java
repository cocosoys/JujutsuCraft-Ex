/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.CursedSpiritGrade24Entity;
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
/*     */ public class BuildApartmenthouse1Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z) {
/*  26 */     boolean boss_flag = false;
/*  27 */     boolean SUCCESS = false;
/*  28 */     double x_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double z_pos = 0.0D;
/*  31 */     double grade = 0.0D;
/*  32 */     double kind = 0.0D;
/*  33 */     double entity_height = 0.0D;
/*  34 */     double entity_width = 0.0D;
/*  35 */     double sx = 0.0D;
/*  36 */     double sy = 0.0D;
/*  37 */     double sz = 0.0D;
/*  38 */     if (world.m_6443_(CursedSpiritGrade24Entity.class, AABB.m_165882_(new Vec3(x, y, z), 64.0D, 64.0D, 64.0D), e -> true).isEmpty()) {
/*  39 */       if (world instanceof Level) { Level _level = (Level)world;
/*  40 */         if (!_level.m_5776_()) {
/*  41 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/*  43 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */       
/*  46 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  47 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  48 */        boss_flag = false;
/*  49 */       for (int index0 = 0; index0 < 2; index0++) {
/*  50 */         SUCCESS = false;
/*  51 */         for (int index1 = 0; index1 < 256; index1++) {
/*  52 */           entity_height = 2.0D;
/*  53 */           entity_width = 2.0D;
/*  54 */           x_pos = x + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  55 */           y_pos = y - 12.0D;
/*  56 */           z_pos = z + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  57 */           for (int index2 = 0; index2 < 24; index2++) {
/*  58 */             if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  59 */               Math.random() < 0.5D) {
/*  60 */               SUCCESS = true;
/*  61 */               sx = x_pos - entity_width * 0.5D;
/*  62 */               for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  63 */                 sz = z_pos - entity_width * 0.5D;
/*  64 */                 for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  65 */                   sy = y_pos;
/*  66 */                   for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  67 */                     if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  68 */                       SUCCESS = false;
/*     */                       break;
/*     */                     } 
/*  71 */                     sy++;
/*     */                   } 
/*  73 */                   if (!SUCCESS) {
/*     */                     break;
/*     */                   }
/*  76 */                   sz++;
/*     */                 } 
/*  78 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  81 */                 sx++;
/*     */               } 
/*  83 */               if (SUCCESS) {
/*     */                 break;
/*     */               }
/*     */             } 
/*     */             
/*  88 */             y_pos++;
/*     */           } 
/*  90 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*     */         } 
/*  94 */         if (Math.random() < 0.5D)
/*  95 */         { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  96 */             Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_24.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/*  97 */             if (entityToSpawn != null) {
/*  98 */               entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             } }
/*     */           
/*     */            }
/* 102 */         else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 103 */           Entity entityToSpawn = ((EntityType)JujutsucraftModEntities.CURSED_SPIRIT_GRADE_29.get()).m_262496_(_level, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED);
/* 104 */           if (entityToSpawn != null) {
/* 105 */             entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */           } }
/*     */       
/*     */       } 
/*     */       
/* 110 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 111 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildApartmenthouse1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */