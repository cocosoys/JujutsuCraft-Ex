/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class ItadoriDomainExpansionProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     double num1 = 0.0D;
/*  28 */     double x_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double z_pos = 0.0D;
/*  31 */     double dis = 0.0D;
/*  32 */     double num2 = 0.0D;
/*  33 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  34 */     entity.getPersistentData().m_128347_("select", 21.0D);
/*  35 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  36 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/*  37 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  38 */       if (world instanceof Level) { Level _level = (Level)world;
/*  39 */         if (!_level.m_5776_()) {
/*  40 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.bat.takeoff")), SoundSource.NEUTRAL, 4.0F, (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 1.0D));
/*     */         } else {
/*  42 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.bat.takeoff")), SoundSource.NEUTRAL, 4.0F, (float)Mth.m_216263_(RandomSource.m_216327_(), 0.8D, 1.0D), false);
/*     */         }  }
/*     */       
/*  45 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  46 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */       }
/*  48 */       for (int index0 = 0; index0 < 6; index0++) {
/*  49 */         for (int index1 = 0; index1 < 32; index1++) {
/*  50 */           num2 = Math.random();
/*  51 */           if (num2 > 0.5D) {
/*  52 */             num2 *= dis - 4.0D;
/*     */             break;
/*     */           } 
/*     */         } 
/*  56 */         num1 = Math.toRadians(Math.random() * 90.0D + 180.0D);
/*  57 */         x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + Math.sin(num1) * num2;
/*  58 */         y_pos = entity.getPersistentData().m_128459_("y_pos_doma") + 1.0D;
/*  59 */         z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + Math.cos(num1) * num2;
/*  60 */         for (int index2 = 0; index2 < 16; index2++) {
/*  61 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  62 */             y_pos++;
/*  63 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  64 */             y_pos--;
/*  65 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  66 */             y_pos = Math.floor(y_pos);
/*     */             break;
/*     */           } 
/*     */         } 
/*  70 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  71 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_TREE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  72 */           if (entityinstance != null) {
/*  73 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/*  75 */             Entity _ent = entityinstance;
/*  76 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  77 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  78 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/*  82 */             _ent = entityinstance;
/*  83 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/*  84 */             _ent.m_146926_((float)((Math.random() - 0.5D) * 30.0D));
/*  85 */             _ent.m_5618_(_ent.m_146908_());
/*  86 */             _ent.m_5616_(_ent.m_146908_());
/*  87 */             _ent.f_19859_ = _ent.m_146908_();
/*  88 */             _ent.f_19860_ = _ent.m_146909_();
/*  89 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  90 */               _entity.f_20884_ = _entity.m_146908_();
/*  91 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/*  94 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/*  95 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*  96 */             if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity25 = (LivingEntity)entityinstance; if (_livingEntity25.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/*  97 */                 _livingEntity25.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(1.0D + Math.random());  }
/*  98 */              _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 104 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ItadoriDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */