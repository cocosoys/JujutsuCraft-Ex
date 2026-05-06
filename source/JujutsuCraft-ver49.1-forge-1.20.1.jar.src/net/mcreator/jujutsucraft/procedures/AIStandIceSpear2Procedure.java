/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.minecraft.commands.arguments.EntityAnchorArgument;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.Holder;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.damagesource.DamageSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIStandIceSpear2Procedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  26 */     if (entity == null)
/*     */       return; 
/*  28 */     Entity entity_a = null;
/*  29 */     boolean logic_attack = false;
/*  30 */     boolean skull = false;
/*  31 */     double y_power = 0.0D;
/*  32 */     double z_power = 0.0D;
/*  33 */     double size = 0.0D;
/*  34 */     double x_power = 0.0D;
/*  35 */     double x_pos = 0.0D;
/*  36 */     double y_pos = 0.0D;
/*  37 */     double z_pos = 0.0D;
/*  38 */     double dis = 0.0D;
/*  39 */     if (world instanceof Level) { Level _level = (Level)world;
/*  40 */       if (!_level.m_5776_()) {
/*  41 */         _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.25F);
/*     */       } else {
/*  43 */         _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 0.25F, 1.25F, false);
/*     */       }  }
/*     */     
/*  46 */     size = ReturnEntitySizeProcedure.execute(entity);
/*  47 */     x_pos = entity.m_20185_();
/*  48 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  49 */     z_pos = entity.m_20189_();
/*  50 */     if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/*  51 */       logic_attack = false;
/*  52 */       entity.getPersistentData().m_128379_("Stop", false);
/*  53 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && !skull && 
/*  54 */         LogicOwnerExistProcedure.execute(world, entity)) {
/*  55 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  56 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged") && entity_a.getPersistentData().m_128459_("skill") > 0.0D) {
/*  57 */           logic_attack = true;
/*  58 */           entity.getPersistentData().m_128347_("x_power", entity_a.getPersistentData().m_128459_("x_power"));
/*  59 */           entity.getPersistentData().m_128347_("y_power", entity_a.getPersistentData().m_128459_("y_power"));
/*  60 */           entity.getPersistentData().m_128347_("z_power", entity_a.getPersistentData().m_128459_("z_power"));
/*  61 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  62 */           entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(entity_a
/*     */                 
/*  64 */                 .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/*  65 */                 .m_82425_().m_123341_(), entity_a
/*  66 */                 .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/*  67 */                 .m_82425_().m_123342_(), entity_a
/*  68 */                 .m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(16.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a))
/*  69 */                 .m_82425_().m_123343_()));
/*     */           
/*  71 */           Entity _ent = entity;
/*  72 */           _ent.m_146922_(entity_a.m_146908_());
/*  73 */           _ent.m_146926_(entity_a.m_146909_());
/*  74 */           _ent.m_5618_(_ent.m_146908_());
/*  75 */           _ent.m_5616_(_ent.m_146908_());
/*  76 */           _ent.f_19859_ = _ent.m_146908_();
/*  77 */           _ent.f_19860_ = _ent.m_146909_();
/*  78 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  79 */             _entity.f_20884_ = _entity.m_146908_();
/*  80 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */           
/*  84 */           _ent = entity;
/*  85 */           _ent.m_6021_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"));
/*  86 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  87 */             _serverPlayer.f_8906_.m_9774_(entity_a.getPersistentData().m_128459_("x_pos"), entity_a.getPersistentData().m_128459_("y_pos"), entity_a.getPersistentData().m_128459_("z_pos"), _ent.m_146908_(), _ent
/*  88 */                 .m_146909_()); }
/*     */           
/*  90 */           entity.getPersistentData().m_128347_("cnt6", entity_a.getPersistentData().m_128459_("cnt6"));
/*  91 */           if (entity instanceof LivingEntity) { LivingEntity _livingEntity34 = (LivingEntity)entity; if (_livingEntity34.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/*  92 */               _livingEntity34.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(1.0D + entity_a.getPersistentData().m_128459_("cnt6") * 0.1D);  }
/*  93 */            if (!entity.m_6084_()) {
/*  94 */             entity_a.getPersistentData().m_128347_("skill", 0.0D);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  99 */       if (!logic_attack || !entity.m_6084_()) {
/* 100 */         entity.getPersistentData().m_128347_("cnt3", 1.0D);
/* 101 */         if (world instanceof Level) { Level _level = (Level)world;
/* 102 */           if (!_level.m_5776_()) {
/* 103 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/* 105 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.wither.shoot")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */       
/*     */       } 
/* 109 */       entity.getPersistentData().m_128347_("Damage", 6.0D);
/* 110 */       entity.getPersistentData().m_128347_("Range", 3.0D * size);
/* 111 */       entity.getPersistentData().m_128347_("Range", 2.0D * size);
/* 112 */       entity.getPersistentData().m_128347_("knockback", 0.25D);
/* 113 */       entity.getPersistentData().m_128347_("effect", 1.0D);
/* 114 */       RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*     */     } else {
/* 116 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/* 117 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 118 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 1, 0.25D, 0.25D, 0.25D, 0.1D); }
/* 119 */        if (!entity.getPersistentData().m_128471_("Stop")) {
/* 120 */         x_power = entity.getPersistentData().m_128459_("x_power") * 1.5D;
/* 121 */         y_power = entity.getPersistentData().m_128459_("y_power") * 1.5D;
/* 122 */         z_power = entity.getPersistentData().m_128459_("z_power") * 1.5D;
/* 123 */         entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 124 */         dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 125 */         if (dis > 1.0D) {
/* 126 */           x_power /= dis;
/* 127 */           y_power /= dis;
/* 128 */           z_power /= dis;
/*     */         } else {
/* 130 */           dis = 1.0D;
/*     */         } 
/* 132 */         for (int index0 = 0; index0 < (int)dis; index0++) {
/* 133 */           if (entity.getPersistentData().m_128459_("cnt3") == 0.0D) {
/* 134 */             entity.getPersistentData().m_128347_("Damage", 9.0D);
/*     */           } else {
/* 136 */             entity.getPersistentData().m_128347_("Damage", 15.0D * (1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.15D));
/*     */           } 
/* 138 */           entity.getPersistentData().m_128347_("Range", 3.0D * size);
/* 139 */           entity.getPersistentData().m_128347_("knockback", 0.5D);
/* 140 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/* 141 */           RangeAttackProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/* 142 */           if (entity.m_5830_()) {
/* 143 */             entity.getPersistentData().m_128347_("BlockRange", 2.0D * size);
/* 144 */             entity.getPersistentData().m_128347_("BlockDamage", 4.0D * (1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.15D));
/* 145 */             entity.getPersistentData().m_128379_("noParticle", true);
/* 146 */             BlockDestroyAllDirectionProcedure.execute(world, entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), entity);
/*     */           } else {
/*     */             
/* 149 */             Entity _ent = entity;
/* 150 */             _ent.m_6021_(entity.m_20185_() + x_power * 1.0D, entity.m_20186_() + y_power * 1.0D, entity.m_20189_() + z_power * 1.0D);
/* 151 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 152 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power * 1.0D, entity.m_20186_() + y_power * 1.0D, entity.m_20189_() + z_power * 1.0D, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*     */           } 
/*     */         } 
/* 156 */         BulletDomainHit2Procedure.execute(world, entity);
/*     */       } else {
/* 158 */         entity.getPersistentData().m_128379_("Stop", true);
/*     */       } 
/* 160 */       if (entity.getPersistentData().m_128459_("cnt1") > 40.0D || entity.getPersistentData().m_128459_("cnt2") > 10.0D)
/* 161 */         entity.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268433_)), 9999.0F); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIStandIceSpear2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */