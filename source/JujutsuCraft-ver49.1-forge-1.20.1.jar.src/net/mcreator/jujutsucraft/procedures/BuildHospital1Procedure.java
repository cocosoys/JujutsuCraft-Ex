/*     */ package net.mcreator.jujutsucraft.procedures;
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
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class BuildHospital1Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z) {
/*  20 */     boolean boss_flag = false;
/*  21 */     boolean SUCCESS = false;
/*  22 */     double x_pos = 0.0D;
/*  23 */     double y_pos = 0.0D;
/*  24 */     double z_pos = 0.0D;
/*  25 */     double grade = 0.0D;
/*  26 */     double kind = 0.0D;
/*  27 */     double entity_height = 0.0D;
/*  28 */     double entity_width = 0.0D;
/*  29 */     double sx = 0.0D;
/*  30 */     double sy = 0.0D;
/*  31 */     double sz = 0.0D;
/*  32 */     if (world instanceof Level) { Level _level = (Level)world;
/*  33 */       if (!_level.m_5776_()) {
/*  34 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */       } else {
/*  36 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ambient.cave")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */       }  }
/*     */     
/*  39 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  40 */       _level.m_8767_((ParticleOptions)ParticleTypes.f_123746_, x, y, z, 25, 0.25D, 0.25D, 0.25D, 0.1D); }
/*  41 */      boss_flag = false;
/*  42 */     for (int index0 = 0; index0 < 20; index0++) {
/*  43 */       SUCCESS = false;
/*  44 */       for (int index1 = 0; index1 < 256; index1++) {
/*  45 */         entity_height = 2.0D;
/*  46 */         entity_width = 2.0D;
/*  47 */         x_pos = x + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  48 */         y_pos = y - 20.0D;
/*  49 */         z_pos = z + (Math.random() - 0.5D) * 48.0D * 0.8D;
/*  50 */         for (int index2 = 0; index2 < 24; index2++) {
/*  51 */           if (world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos)) && !world.m_46859_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)) && 
/*  52 */             Math.random() < 0.5D) {
/*  53 */             SUCCESS = true;
/*  54 */             sx = x_pos - entity_width * 0.5D;
/*  55 */             for (int index3 = 0; index3 < (int)Math.round(entity_width); index3++) {
/*  56 */               sz = z_pos - entity_width * 0.5D;
/*  57 */               for (int index4 = 0; index4 < (int)Math.round(entity_width); index4++) {
/*  58 */                 sy = y_pos;
/*  59 */                 for (int index5 = 0; index5 < (int)Math.round(entity_height); index5++) {
/*  60 */                   if (world.m_8055_(BlockPos.m_274561_(sx, sy, sz)).m_60815_()) {
/*  61 */                     SUCCESS = false;
/*     */                     break;
/*     */                   } 
/*  64 */                   sy++;
/*     */                 } 
/*  66 */                 if (!SUCCESS) {
/*     */                   break;
/*     */                 }
/*  69 */                 sz++;
/*     */               } 
/*  71 */               if (!SUCCESS) {
/*     */                 break;
/*     */               }
/*  74 */               sx++;
/*     */             } 
/*  76 */             if (SUCCESS) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */           
/*  81 */           y_pos++;
/*     */         } 
/*  83 */         if (SUCCESS) {
/*     */           break;
/*     */         }
/*     */       } 
/*  87 */       grade = 3.0D;
/*  88 */       for (int index6 = 0; index6 < 256; ) {
/*  89 */         kind = Math.round(Math.random() * 19.0D);
/*  90 */         if (kind == 7.0D) {
/*     */           index6++;
/*     */         }
/*     */       } 
/*     */       
/*  95 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  96 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_" + 
/*  97 */             Math.round(grade) + Math.round(kind)); }
/*     */     
/*  99 */     }  if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 100 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BuildHospital1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */