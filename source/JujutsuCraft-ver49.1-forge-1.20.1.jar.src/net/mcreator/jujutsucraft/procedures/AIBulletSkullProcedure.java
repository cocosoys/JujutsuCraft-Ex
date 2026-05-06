/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIBulletSkullProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     boolean logic_b = false;
/*  27 */     Entity entity_a = null;
/*  28 */     double d = 0.0D;
/*  29 */     double range = 0.0D;
/*  30 */     double x_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double range_fix = 0.0D;
/*  33 */     double speed = 0.0D;
/*  34 */     double dis = 0.0D;
/*  35 */     double CNT6 = 0.0D;
/*  36 */     double y_power = 0.0D;
/*  37 */     double z_power = 0.0D;
/*  38 */     double x_power = 0.0D;
/*  39 */     double y_pos = 0.0D;
/*  40 */     double speed2 = 0.0D;
/*  41 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  42 */     x_pos = entity.m_20185_();
/*  43 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  44 */     z_pos = entity.m_20189_();
/*  45 */     entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  46 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  47 */     entity.getPersistentData().m_128347_("x_knockback", entity.m_20184_().m_7096_() * 1.0D);
/*  48 */     entity.getPersistentData().m_128347_("z_knockback", entity.m_20184_().m_7094_() * 1.0D);
/*  49 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  50 */     range_fix = 1.0D;
/*  51 */     RotateEntityProcedure.execute(entity.m_20185_() + entity.getPersistentData().m_128459_("x_power") * 50.0D, entity.m_20186_() + entity.m_20206_() * 0.9D + entity.getPersistentData().m_128459_("y_power") * 50.0D, entity
/*  52 */         .m_20189_() + entity.getPersistentData().m_128459_("z_power") * 50.0D, entity);
/*  53 */     if (entity.getPersistentData().m_128471_("Stop")) {
/*  54 */       entity.getPersistentData().m_128379_("Stop", false);
/*  55 */       speed = 0.0D;
/*  56 */       speed2 = 0.0D;
/*     */     } else {
/*  58 */       speed = 1.25D;
/*  59 */       speed2 = 0.25D;
/*  60 */       BulletDomainHit2Procedure.execute(world, entity);
/*     */     } 
/*  62 */     x_power = entity.getPersistentData().m_128459_("x_power") * speed;
/*  63 */     y_power = entity.getPersistentData().m_128459_("y_power") * speed;
/*  64 */     z_power = entity.getPersistentData().m_128459_("z_power") * speed;
/*  65 */     entity.m_20256_(new Vec3(x_power, y_power, z_power));
/*  66 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  67 */     if (dis > 1.0D) {
/*  68 */       x_power /= dis;
/*  69 */       y_power /= dis;
/*  70 */       z_power /= dis;
/*     */     } else {
/*  72 */       dis = 1.0D;
/*     */     } 
/*  74 */     for (int index0 = 0; index0 < (int)dis; index0++) {
/*  75 */       range = ReturnEntitySizeProcedure.execute(entity);
/*  76 */       x_pos = entity.m_20185_();
/*  77 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  78 */       z_pos = entity.m_20189_();
/*  79 */       entity.getPersistentData().m_128347_("Damage", 15.0D);
/*  80 */       if (entity.getPersistentData().m_128459_("cnt_life") > 0.0D) {
/*  81 */         entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * Math.pow(0.99D, Math.min(entity.getPersistentData().m_128459_("cnt_life"), 25.0D)));
/*     */       }
/*  83 */       entity.getPersistentData().m_128347_("Damage", entity.getPersistentData().m_128459_("Damage") * CNT6);
/*  84 */       entity.getPersistentData().m_128347_("Range", 3.0D * range_fix);
/*  85 */       entity.getPersistentData().m_128347_("knockback", 0.5D);
/*  86 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */       
/*  88 */       Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/*  89 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(entity.getPersistentData().m_128459_("Range") / 2.0D), e -> true);
/*  90 */       for (Entity entityiterator : _entfound) {
/*  91 */         if (entity != entityiterator && 
/*  92 */           entityiterator.m_6084_() && 
/*  93 */           LogicAttackProcedure.execute(world, entity, entityiterator)) {
/*  94 */           logic_b = true;
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/* 101 */       d = Math.sqrt(1.0D + entity.getPersistentData().m_128459_("Damage"));
/* 102 */       if (logic_b || entity.m_5830_() || !entity.m_6084_()) {
/* 103 */         entity.getPersistentData().m_128379_("Stop", true);
/* 104 */         range = d * 0.25D + 3.0D * range_fix;
/* 105 */         entity.getPersistentData().m_128347_("Damage", 15.0D * CNT6);
/* 106 */         entity.getPersistentData().m_128347_("Range", range * 2.0D);
/* 107 */         entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 108 */         entity.getPersistentData().m_128347_("effect", 0.0D);
/* 109 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 110 */         entity.getPersistentData().m_128347_("BlockDamage", d * 1.0D);
/* 111 */         entity.getPersistentData().m_128347_("BlockRange", range);
/* 112 */         entity.getPersistentData().m_128379_("noParticle", true);
/* 113 */         BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 114 */         if (world instanceof Level) { Level _level = (Level)world;
/* 115 */           if (!_level.m_5776_()) {
/* 116 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(range * 0.5D), 1.0F);
/*     */           } else {
/* 118 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_gateway.spawn")), SoundSource.NEUTRAL, (float)(range * 0.5D), 1.0F, false);
/*     */           }  }
/*     */         
/* 121 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 122 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle soul ~ ~ ~ " + range * 0.25D + " " + range * 0.25D + " " + range * 0.25D + " 1 " + 
/* 123 */               Math.round(5.0D * range) + " force"); }
/* 124 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 125 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle squid_ink ~ ~ ~ " + range * 0.25D + " " + range * 0.25D + " " + range * 0.25D + " 1 " + 
/* 126 */               Math.round(5.0D * range) + " force"); }
/* 127 */          if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 128 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle explosion ~ ~ ~ " + range * 0.75D + " " + range * 0.75D + " " + range * 0.75D + " 1 " + 
/* 129 */               Math.round(10.0D * range) + " force"); }
/* 130 */          entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") - 1.0D);
/* 131 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*     */         
/*     */         break;
/*     */       } 
/* 135 */       Entity _ent = entity;
/* 136 */       _ent.m_6021_(entity.m_20185_() + x_power * 1.0D, entity.m_20186_() + y_power * 1.0D, entity.m_20189_() + z_power * 1.0D);
/* 137 */       if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 138 */         _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power * 1.0D, entity.m_20186_() + y_power * 1.0D, entity.m_20189_() + z_power * 1.0D, _ent.m_146908_(), _ent.m_146909_()); }
/*     */     
/*     */     } 
/* 141 */     if ((entity.getPersistentData().m_128459_("cnt1") > 15.0D || entity.getPersistentData().m_128459_("cnt2") > 10.0D * CNT6) && 
/* 142 */       !entity.m_9236_().m_5776_()) {
/* 143 */       entity.m_146870_();
/*     */     }
/* 145 */     entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/* 146 */     if (entity.getPersistentData().m_128459_("cnt_life") > 1.0D) {
/* 147 */       x_pos = entity.getPersistentData().m_128459_("old_x");
/* 148 */       y_pos = entity.getPersistentData().m_128459_("old_y");
/* 149 */       z_pos = entity.getPersistentData().m_128459_("old_z");
/* 150 */       x_power = entity.m_20185_() - x_pos;
/* 151 */       y_power = entity.m_20186_() - y_pos;
/* 152 */       z_power = entity.m_20189_() - z_pos;
/* 153 */       dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 154 */       if (dis > 1.0D) {
/* 155 */         x_power /= dis;
/* 156 */         y_power /= dis;
/* 157 */         z_power /= dis;
/*     */       } 
/* 159 */       range = ReturnEntitySizeProcedure.execute(entity);
/* 160 */       for (int index1 = 0; index1 < (int)Math.max(dis * 4.0D, 1.0D); index1++) {
/* 161 */         ParticleGeneratorProcedure.execute(world, range * 1.0D, 2.0D * range, 22.5D, 4.0D, x_pos, x_pos - x_power, y_pos, y_pos - y_power, z_pos, z_pos - z_power, "minecraft:squid_ink");
/* 162 */         x_pos += x_power * 0.25D;
/* 163 */         y_pos += y_power * 0.25D;
/* 164 */         z_pos += z_power * 0.25D;
/*     */       } 
/*     */     } 
/* 167 */     entity.getPersistentData().m_128347_("old_x", entity.m_20185_());
/* 168 */     entity.getPersistentData().m_128347_("old_y", entity.m_20186_());
/* 169 */     entity.getPersistentData().m_128347_("old_z", entity.m_20189_());
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIBulletSkullProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */