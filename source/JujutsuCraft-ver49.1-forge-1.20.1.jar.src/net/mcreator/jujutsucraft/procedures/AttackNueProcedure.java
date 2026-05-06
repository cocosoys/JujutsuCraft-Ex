/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AttackNueProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  27 */     if (entity == null)
/*     */       return; 
/*  29 */     boolean rotate = false;
/*  30 */     double x_pos = 0.0D;
/*  31 */     double y_pos = 0.0D;
/*  32 */     double z_pos = 0.0D;
/*  33 */     double HP = 0.0D;
/*  34 */     double yaw = 0.0D;
/*  35 */     double pitch = 0.0D;
/*  36 */     double level_jump = 0.0D;
/*  37 */     double level = 0.0D;
/*  38 */     double level_speed = 0.0D;
/*  39 */     double dis = 0.0D;
/*  40 */     double distance = 0.0D;
/*  41 */     double entity_size = 0.0D;
/*  42 */     Entity entity_a = null;
/*  43 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  44 */     entity_size = ReturnEntitySizeProcedure.execute(entity);
/*  45 */     if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  46 */       if (entity instanceof net.mcreator.jujutsucraft.entity.NueEntity) {
/*  47 */         PlayAnimationEntity2Procedure.execute(entity, "tackle");
/*     */       }
/*  49 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  50 */         Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  51 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  52 */         mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */       } else {
/*  54 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  55 */         pitch = Math.toRadians(entity.m_146909_());
/*  56 */         distance = (64.0F + entity.m_20205_());
/*  57 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/*  58 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.9D + Math.sin(pitch) * -1.0D * distance;
/*  59 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/*  60 */         if (!(entity instanceof net.minecraft.world.entity.player.Player)) {
/*  61 */           rotate = false;
/*     */           
/*  63 */           Vec3 _center = new Vec3(x, y, z);
/*  64 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(24.0D), e -> true);
/*  65 */           for (Entity entityiterator : _entfound) {
/*  66 */             if (!rotate && 
/*  67 */               entity != entityiterator && 
/*  68 */               LogicAttackProcedure.execute(world, entity, entityiterator)) {
/*  69 */               rotate = true;
/*  70 */               x_pos = entityiterator.m_20185_();
/*  71 */               y_pos = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/*  72 */               z_pos = entityiterator.m_20189_();
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/*  78 */           if (!rotate && 
/*  79 */             entity.getPersistentData().m_128459_("friend_num") != 0.0D && 
/*  80 */             LogicOwnerExistProcedure.execute(world, entity)) {
/*  81 */             entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  82 */             if (entity.getPersistentData().m_128459_("friend_num") == entity_a.getPersistentData().m_128459_("friend_num")) {
/*  83 */               dis = GetDistanceIteratorProcedure.execute(entity, entity_a);
/*  84 */               Mob mob = (Mob)entity_a; if ((entity_a instanceof Mob) ? mob.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  85 */                 Mob mob1 = (Mob)entity_a; x_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  86 */                 Mob mob2 = (Mob)entity_a; mob1 = (Mob)entity_a; y_pos = ((entity_a instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  87 */                 mob1 = (Mob)entity_a; z_pos = ((entity_a instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*     */               }
/*     */               else {
/*     */                 
/*  91 */                 x_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123341_();
/*     */ 
/*     */                 
/*  94 */                 y_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123342_();
/*     */ 
/*     */                 
/*  97 */                 z_pos = entity_a.m_9236_().m_45547_(new ClipContext(entity_a.m_20299_(1.0F), entity_a.m_20299_(1.0F).m_82549_(entity_a.m_20252_(1.0F).m_82490_(dis * 1.5D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity_a)).m_82425_().m_123343_();
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 105 */       entity.getPersistentData().m_128379_("canFly", true);
/* 106 */       GetPowerForwardProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 107 */       if (world instanceof Level) { Level _level = (Level)world;
/* 108 */         if (!_level.m_5776_()) {
/* 109 */           _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.bat.takeoff")), SoundSource.NEUTRAL, 1.0F, 0.75F);
/*     */         } else {
/* 111 */           _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.bat.takeoff")), SoundSource.NEUTRAL, 1.0F, 0.75F, false);
/*     */         }  }
/*     */     
/*     */     } 
/* 115 */     if (entity.getPersistentData().m_128459_("cnt1") < 30.0D) {
/* 116 */       entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * 0.75D, entity.getPersistentData().m_128459_("y_power") * 0.75D, entity.getPersistentData().m_128459_("z_power") * 0.75D));
/*     */     }
/* 118 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 119 */       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_PURPLE.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), (int)(2.0D * entity_size), 0.4D * entity.m_20205_(), 0.4D * entity
/* 120 */           .m_20206_(), 0.4D * entity.m_20205_(), 0.1D); }
/* 121 */      RotateEntityProcedure.execute(entity.m_20185_() + entity.m_20184_().m_7096_() * 100.0D, entity.m_20186_() + entity.m_20206_() * 0.9D + entity.m_20184_().m_7098_() * 100.0D, entity.m_20189_() + entity.m_20184_().m_7094_() * 100.0D, entity);
/* 122 */     entity.getPersistentData().m_128347_("Damage", 12.0D);
/* 123 */     entity.getPersistentData().m_128347_("Range", (2.0F + entity.m_20206_()));
/* 124 */     entity.getPersistentData().m_128347_("knockback", 0.5D + Math.random());
/* 125 */     entity.getPersistentData().m_128347_("effect", 9.0D);
/* 126 */     entity.getPersistentData().m_128379_("swing", true);
/* 127 */     entity.getPersistentData().m_128379_("attack", true);
/* 128 */     RangeAttackProcedure.execute(world, x, y + entity.m_20206_() * 0.5D, z, entity);
/* 129 */     if (entity.getPersistentData().m_128459_("cnt1") > 40.0D)
/* 130 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackNueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */