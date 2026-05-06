/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class AIBloodBallProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     boolean logic_a = false;
/*  30 */     Entity entity_a = null;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double y_pos = 0.0D;
/*  33 */     double x_pos = 0.0D;
/*  34 */     double yaw = 0.0D;
/*  35 */     double pitch = 0.0D;
/*  36 */     double dis = 0.0D;
/*  37 */     double yaw_fix = 0.0D;
/*  38 */     double old_skill = 0.0D;
/*  39 */     double range = 0.0D;
/*  40 */     double old_cooldown = 0.0D;
/*  41 */     if (entity.getPersistentData().m_128471_("despawn")) {
/*  42 */       logic_a = false;
/*  43 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  44 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  45 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  46 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged") && entity_a.m_6084_()) {
/*  47 */           logic_a = true;
/*     */           
/*  49 */           Entity _ent = entity;
/*  50 */           _ent.m_6021_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"));
/*  51 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  52 */             _serverPlayer.f_8906_.m_9774_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent
/*  53 */                 .m_146909_()); }
/*     */           
/*  55 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */         } 
/*  57 */         if (entity_a.getPersistentData().m_128459_("skill") <= 0.0D) {
/*  58 */           logic_a = false;
/*     */         }
/*  60 */         if (entity_a.getPersistentData().m_128459_("cnt1") > 20.0D) {
/*  61 */           logic_a = false;
/*     */         }
/*     */       } 
/*     */       
/*  65 */       if (!logic_a && 
/*  66 */         !entity.m_9236_().m_5776_()) {
/*  67 */         entity.m_146870_();
/*     */       }
/*     */     }
/*  70 */     else if (entity.m_6084_()) {
/*  71 */       logic_a = false;
/*  72 */       if (entity.getPersistentData().m_128471_("explode")) {
/*  73 */         entity.getPersistentData().m_128347_("cnt_explode", entity.getPersistentData().m_128459_("cnt_explode") + 1.0D);
/*  74 */         dis = 0.75D + Math.min(entity.getPersistentData().m_128459_("cnt_explode") * 0.5D, 4.0D);
/*  75 */         entity.getPersistentData().m_128347_("yaw", entity.getPersistentData().m_128459_("yaw") * 0.75D);
/*  76 */         entity.getPersistentData().m_128347_("pitch", entity.getPersistentData().m_128459_("pitch") * 0.75D);
/*     */       } else {
/*  78 */         dis = 0.75D;
/*     */       } 
/*  80 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  81 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  82 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  83 */         if ((entity_a instanceof net.minecraft.world.entity.player.Player) ? (((JujutsucraftModVariables.PlayerVariables)entity_a
/*  84 */           .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique == 10.0D || ((JujutsucraftModVariables.PlayerVariables)entity_a
/*  85 */           .getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2 == 10.0D) : entity_a
/*  86 */           .m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:death_painting")))) {
/*  87 */           entity.getPersistentData().m_128379_("explode", true);
/*     */         }
/*  89 */         if (entity.getPersistentData().m_128459_("yaw") == 0.0D) {
/*  90 */           entity.getPersistentData().m_128347_("distance", Math.random() * 1.0D);
/*  91 */           entity.getPersistentData().m_128347_("yaw", 180.0D + (Math.random() - 0.5D) * 180.0D);
/*  92 */           entity.getPersistentData().m_128347_("pitch", 0.0D + (Math.random() - 0.5D) * 90.0D);
/*     */         } 
/*  94 */         dis = dis + entity_a.m_20205_() * 0.5D + entity.getPersistentData().m_128459_("distance");
/*  95 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged") && entity_a.m_6084_()) {
/*  96 */           logic_a = true;
/*  97 */           yaw = Math.toRadians((entity_a.m_146908_() + 90.0F) + entity.getPersistentData().m_128459_("yaw"));
/*  98 */           pitch = Math.toRadians(entity_a.m_146909_() + entity.getPersistentData().m_128459_("pitch"));
/*     */           
/* 100 */           Entity _ent = entity;
/* 101 */           _ent.m_6021_(entity_a.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * dis, entity_a.m_20186_() + entity_a.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * dis, entity_a.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * dis);
/* 102 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 103 */             _serverPlayer.f_8906_.m_9774_(entity_a.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * dis, entity_a.m_20186_() + entity_a.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * dis, entity_a
/* 104 */                 .m_20189_() + Math.sin(yaw) * Math.cos(pitch) * dis, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/* 106 */           if (entity.getPersistentData().m_128459_("cnt_explode") < 5.0D) {
/* 107 */             entity.m_20256_(new Vec3(entity_a.m_20184_().m_7096_(), entity_a.m_20184_().m_7098_(), entity_a.m_20184_().m_7094_()));
/*     */           } else {
/* 109 */             entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 114 */       if (!logic_a || entity.getPersistentData().m_128459_("cnt_explode") > 10.0D) {
/* 115 */         entity.getPersistentData().m_128347_("cnt_bullet_hit", 15.0D);
/* 116 */         BulletDomainHit2Procedure.execute(world, entity);
/*     */         
/* 118 */         Entity _ent = entity;
/* 119 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 120 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 121 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*     */         }
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 127 */       entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 128 */       entity.getPersistentData().m_128347_("cnt_die", entity.getPersistentData().m_128459_("cnt_die") + 1.0D);
/* 129 */       if (entity.getPersistentData().m_128459_("cnt_die") < 4.0D) {
/* 130 */         if (world instanceof Level) { Level _level = (Level)world;
/* 131 */           if (!_level.m_5776_()) {
/* 132 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, 1.5F, 2.0F);
/*     */           } else {
/* 134 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.firework_rocket.large_blast")), SoundSource.NEUTRAL, 1.5F, 2.0F, false);
/*     */           }  }
/*     */         
/* 137 */         if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/* 138 */             _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/* 139 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 140 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x, y, z, 4, 0.5D, 0.5D, 0.5D, 2.0D); }
/*     */       
/* 142 */       }  if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 143 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x, y, z, 25, 0.1D, 0.1D, 0.1D, 2.0D); }
/* 144 */        entity.getPersistentData().m_128347_("Damage", 20.0D);
/* 145 */       entity.getPersistentData().m_128347_("Range", 8.0D);
/* 146 */       entity.getPersistentData().m_128347_("knockback", 1.5D);
/* 147 */       entity.getPersistentData().m_128347_("effect", 11.0D);
/* 148 */       RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity);
/* 149 */       entity.getPersistentData().m_128347_("Damage", 17.0D);
/* 150 */       entity.getPersistentData().m_128347_("Range", 12.0D);
/* 151 */       entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 152 */       entity.getPersistentData().m_128347_("effect", 11.0D);
/* 153 */       RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity);
/* 154 */       entity.getPersistentData().m_128347_("BlockRange", Math.min(entity.getPersistentData().m_128459_("cnt_die"), 6.0D));
/* 155 */       entity.getPersistentData().m_128347_("BlockDamage", 0.3D);
/* 156 */       BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), entity);
/* 157 */       if (entity.getPersistentData().m_128459_("cnt_die") > 7.0D && 
/* 158 */         !entity.m_9236_().m_5776_()) {
/* 159 */         entity.m_146870_();
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 164 */     if (entity.m_20071_()) {
/* 165 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 166 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_BLOOD_RED.get(), x, y, z, 8, 0.1D, 0.1D, 0.1D, 0.0D); }
/* 167 */        if (!entity.m_9236_().m_5776_())
/* 168 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBloodBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */