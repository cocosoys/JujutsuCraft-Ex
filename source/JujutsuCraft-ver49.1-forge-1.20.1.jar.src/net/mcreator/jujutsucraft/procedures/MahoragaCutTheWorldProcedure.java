/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.minecraft.advancements.Advancement;
/*     */ import net.minecraft.advancements.AdvancementProgress;
/*     */ import net.minecraft.commands.arguments.EntityAnchorArgument;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class MahoragaCutTheWorldProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  29 */     if (entity == null)
/*     */       return; 
/*  31 */     double dis = 0.0D;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double y_pos = 0.0D;
/*  34 */     double z_pos = 0.0D;
/*  35 */     double yaw = 0.0D;
/*  36 */     double picth = 0.0D;
/*  37 */     double yaw2 = 0.0D;
/*  38 */     double pitch2 = 0.0D;
/*  39 */     double CNT6 = 0.0D;
/*  40 */     double range = 0.0D;
/*  41 */     boolean logic_a = false;
/*  42 */     boolean pitch = false;
/*  43 */     boolean worldCutter = false;
/*  44 */     boolean mahoraga_exist = false;
/*  45 */     boolean canUseWorld = false;
/*  46 */     Entity entity_owner = null;
/*  47 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  48 */     Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*     */       
/*  50 */       Mob mob1 = (Mob)entity;
/*  51 */       Mob mob2 = (Mob)entity; mob1 = (Mob)entity;
/*  52 */       mob1 = (Mob)entity; entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_(), ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D, ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_()));
/*     */     } 
/*  54 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  55 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  56 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  57 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  58 */        if (entity instanceof LivingEntity) { LivingEntity _livingEntity16 = (LivingEntity)entity; if (_livingEntity16.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  59 */           _livingEntity16.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-5.0D);  }
/*  60 */        if (entity instanceof LivingEntity) { LivingEntity _livingEntity17 = (LivingEntity)entity; if (_livingEntity17.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  61 */           _livingEntity17.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/*  62 */        PlayAnimationProcedure.execute(world, entity);
/*  63 */     } else if (entity.getPersistentData().m_128459_("cnt1") == 5.0D) {
/*  64 */       worldCutter = true;
/*  65 */       yaw = entity.m_146908_();
/*  66 */       picth = entity.m_146909_();
/*  67 */       if (world instanceof Level) { Level _level = (Level)world;
/*  68 */         if (!_level.m_5776_()) {
/*  69 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, (float)(0.3D * CNT6), 0.5F);
/*     */         } else {
/*  71 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, (float)(0.3D * CNT6), 0.5F, false);
/*     */         }  }
/*     */       
/*  74 */       if (world instanceof Level) { Level _level = (Level)world;
/*  75 */         if (!_level.m_5776_()) {
/*  76 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, (float)(0.3D * CNT6), 0.75F);
/*     */         } else {
/*  78 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, (float)(0.3D * CNT6), 0.75F, false);
/*     */         }  }
/*     */       
/*  81 */       if (world instanceof Level) { Level _level = (Level)world;
/*  82 */         if (!_level.m_5776_()) {
/*  83 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, (float)(0.3D * CNT6), 1.0F);
/*     */         } else {
/*  85 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, (float)(0.3D * CNT6), 1.0F, false);
/*     */         }  }
/*     */       
/*  88 */       entity.getPersistentData().m_128347_("cnt2", Math.random() * 4.0D - 2.0D);
/*  89 */       entity.getPersistentData().m_128347_("cnt3", Math.abs(entity.getPersistentData().m_128459_("cnt2")) - 2.0D);
/*  90 */       range = 2.0D;
/*  91 */       yaw2 = yaw - entity.getPersistentData().m_128459_("cnt2") * 15.0D * range;
/*  92 */       pitch2 = picth - entity.getPersistentData().m_128459_("cnt3") * 15.0D * range;
/*  93 */       for (int index0 = 0; index0 < Math.round(30.0D * range); index0++) {
/*     */         
/*  95 */         Entity entity1 = entity;
/*  96 */         entity1.m_146922_((float)yaw2);
/*  97 */         entity1.m_146926_((float)pitch2);
/*  98 */         entity1.m_5618_(entity1.m_146908_());
/*  99 */         entity1.m_5616_(entity1.m_146908_());
/* 100 */         entity1.f_19859_ = entity1.m_146908_();
/* 101 */         entity1.f_19860_ = entity1.m_146909_();
/* 102 */         if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 103 */           _entity.f_20884_ = _entity.m_146908_();
/* 104 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 107 */         yaw2 += entity.getPersistentData().m_128459_("cnt2");
/* 108 */         pitch2 += entity.getPersistentData().m_128459_("cnt3");
/* 109 */         dis = 0.0D;
/* 110 */         for (int index1 = 0; index1 < Math.round(20.0D + Math.max(entity.getPersistentData().m_128459_("cnt6"), 0.0D) * 2.0D); index1++) {
/* 111 */           x_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/* 112 */           y_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/* 113 */           z_pos = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/* 114 */           entity.getPersistentData().m_128347_("Damage", 15.0D);
/* 115 */           if (Math.round(Math.floor(dis)) > 0L) {
/* 116 */             for (int index2 = 0; index2 < (int)Math.round(Math.floor(dis)); index2++) {
/* 117 */               entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * 0.99D);
/* 118 */               if (entity.getPersistentData().m_128459_("Damage") < 9.0D) {
/* 119 */                 entity.getPersistentData().m_128347_("Damage", 9.0D);
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/* 124 */           entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * Math.max(CNT6, 0.75D));
/* 125 */           entity.getPersistentData().m_128347_("Range", 3.0D * CNT6);
/* 126 */           entity.getPersistentData().m_128347_("knockback", (0.5D + Math.max(30.0D - dis, 0.0D) / 20.0D) * Math.min(CNT6, 1.0D));
/* 127 */           entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 128 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/* 129 */           if (worldCutter) {
/* 130 */             entity.getPersistentData().m_128379_("ignore", true);
/* 131 */             entity.getPersistentData().m_128347_("effectConfirm", 3.0D);
/*     */           } 
/* 133 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 134 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 135 */             if (Math.random() > CNT6 * 0.5D) {
/* 136 */               if ((!worldCutter || entity.getPersistentData().m_128459_("cnt6") >= 5.0D) && 
/* 137 */                 world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 138 */                   _level.m_254849_(null, x_pos, y_pos, z_pos, 0.0F, Level.ExplosionInteraction.NONE);  }
/*     */               
/* 140 */               if (world instanceof Level) { Level _level = (Level)world;
/* 141 */                 if (!_level.m_5776_()) {
/* 142 */                   _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, 0.05F, 2.0F);
/*     */                 } else {
/* 144 */                   _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:sword_sweep")), SoundSource.NEUTRAL, 0.05F, 2.0F, false);
/*     */                 }  }
/*     */             
/*     */             } 
/* 148 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 149 */               _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, 0.0D); }
/* 150 */              logic_a = true;
/*     */           } 
/* 152 */           if (!world.m_46859_(BlockPos.m_274561_(x_pos, y_pos, z_pos))) {
/* 153 */             entity.getPersistentData().m_128347_("BlockRange", 1.0D * CNT6);
/* 154 */             entity.getPersistentData().m_128347_("BlockDamage", 6.0D * CNT6);
/* 155 */             if (worldCutter) {
/* 156 */               entity.getPersistentData().m_128379_("ExtinctionBlock", true);
/* 157 */               entity.getPersistentData().m_128347_("BlockDamage", 99999.0D);
/*     */             } 
/* 159 */             entity.getPersistentData().m_128379_("noEffect", true);
/* 160 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */           } 
/* 162 */           dis += 1.5D;
/* 163 */           if (!worldCutter && 
/* 164 */             logic_a) {
/* 165 */             logic_a = false;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 172 */       Entity _ent = entity;
/* 173 */       _ent.m_146922_((float)yaw);
/* 174 */       _ent.m_146926_((float)picth);
/* 175 */       _ent.m_5618_(_ent.m_146908_());
/* 176 */       _ent.m_5616_(_ent.m_146908_());
/* 177 */       _ent.f_19859_ = _ent.m_146908_();
/* 178 */       _ent.f_19860_ = _ent.m_146909_();
/* 179 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 180 */         _entity.f_20884_ = _entity.m_146908_();
/* 181 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */     
/* 185 */     if (entity.getPersistentData().m_128459_("cnt1") > 10.0D) {
/* 186 */       entity_owner = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 187 */       if (entity_owner instanceof net.minecraft.world.entity.player.Player)
/* 188 */       { if (entity_owner instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_owner;
/* 189 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_dismantle_cut_the_world"));
/* 190 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 191 */           if (!_ap.m_8193_())
/* 192 */             for (String criteria : _ap.m_8219_()) {
/* 193 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 196 */       else if (entity_owner instanceof SukunaFushiguroEntity && 
/* 197 */         entity_owner instanceof SukunaFushiguroEntity) { SukunaFushiguroEntity _datEntSetL = (SukunaFushiguroEntity)entity_owner;
/* 198 */         _datEntSetL.m_20088_().m_135381_(SukunaFushiguroEntity.DATA_world_cut, Boolean.valueOf(true)); }
/*     */       
/* 200 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MahoragaCutTheWorldProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */