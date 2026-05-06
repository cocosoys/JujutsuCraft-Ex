/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletCursePowerProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.tags.BlockTags;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class HanamiFlowerOfferingProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  39 */     if (entity == null)
/*     */       return; 
/*  41 */     boolean logic_a = false;
/*  42 */     boolean logic_b = false;
/*  43 */     BlockState block_a = Blocks.f_50016_.m_49966_();
/*  44 */     double x_pos = 0.0D;
/*  45 */     double y_pos = 0.0D;
/*  46 */     double z_pos = 0.0D;
/*  47 */     double yaw = 0.0D;
/*  48 */     double num1 = 0.0D;
/*  49 */     double range = 0.0D;
/*  50 */     double num2 = 0.0D;
/*  51 */     double distance = 0.0D;
/*  52 */     double x_dis = 0.0D;
/*  53 */     double y_dis = 0.0D;
/*  54 */     double z_dis = 0.0D;
/*  55 */     double energy = 0.0D;
/*  56 */     double pitch = 0.0D;
/*  57 */     double damage = 0.0D;
/*  58 */     double CNT6 = 0.0D;
/*  59 */     ItemStack target_item = ItemStack.f_41583_;
/*  60 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  61 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get())
/*  62 */     { LivingEntity livingEntity = (LivingEntity)entity; target_item = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_(); }
/*  63 */     else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/*  64 */         LivingEntity livingEntity1 = (LivingEntity)entity; target_item = ((entity instanceof LivingEntity) ? livingEntity1.m_21206_() : ItemStack.f_41583_).m_41777_();
/*     */       }  }
/*  66 */      if (entity.getPersistentData().m_128459_("cnt10") == 0.0D) {
/*  67 */       if (entity instanceof Player) {
/*  68 */         if (target_item.m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/*  69 */           if (target_item.m_41784_().m_128459_("C_Power") == 0.0D) {
/*  70 */             entity.getPersistentData().m_128347_("cnt10", 1.0D);
/*     */           } else {
/*  72 */             entity.getPersistentData().m_128347_("cnt10", 2.0D);
/*  73 */             entity.getPersistentData().m_128347_("cnt1", 40.0D);
/*  74 */             entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*     */           } 
/*     */         } else {
/*  77 */           entity.getPersistentData().m_128347_("cnt10", -1.0D);
/*     */         } 
/*     */       } else {
/*  80 */         entity.getPersistentData().m_128347_("cnt10", -1.0D);
/*     */       } 
/*     */     }
/*  83 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  84 */       if (entity.m_20096_()) {
/*  85 */         entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  86 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  87 */         entity.getPersistentData().m_128347_("x_pos", x);
/*  88 */         entity.getPersistentData().m_128347_("y_pos", y);
/*  89 */         entity.getPersistentData().m_128347_("z_pos", z);
/*  90 */         _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get())
/*  91 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  92 */             _entity.m_21011_(InteractionHand.MAIN_HAND, true); }  }
/*  93 */         else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get() && 
/*  94 */             entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  95 */             _entity.m_21011_(InteractionHand.OFF_HAND, true); }
/*     */            }
/*     */       
/*  98 */       } else if (entity.getPersistentData().m_128459_("cnt1") > 200.0D) {
/*  99 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       }
/*     */     
/*     */     }
/* 103 */     else if (entity.getPersistentData().m_128459_("cnt1") < 40.0D) {
/* 104 */       if (entity.getPersistentData().m_128459_("cnt1") < 30.0D) {
/* 105 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 106 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 5, 19, false, false));  }
/* 107 */          range = entity.getPersistentData().m_128459_("cnt1");
/* 108 */         x_pos = Math.round(entity.getPersistentData().m_128459_("x_pos") - range);
/* 109 */         for (int index0 = 0; index0 < (int)Math.round(range * 2.0D); index0++) {
/* 110 */           x_dis = Math.pow(x_pos - entity.getPersistentData().m_128459_("x_pos"), 2.0D);
/* 111 */           y_pos = Math.round(entity.getPersistentData().m_128459_("y_pos") + range);
/* 112 */           for (int index1 = 0; index1 < (int)Math.round(range * 2.0D); index1++) {
/* 113 */             y_dis = Math.pow(y_pos - entity.getPersistentData().m_128459_("y_pos"), 2.0D);
/* 114 */             z_pos = Math.round(entity.getPersistentData().m_128459_("z_pos") - range);
/* 115 */             for (int index2 = 0; index2 < (int)Math.round(range * 2.0D); index2++) {
/* 116 */               z_dis = Math.pow(z_pos - entity.getPersistentData().m_128459_("z_pos"), 2.0D);
/* 117 */               distance = Math.sqrt(x_dis + y_dis + z_dis);
/*     */               
/* 119 */               block_a = world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos));
/* 120 */               if (distance < range && distance > range - 2.0D && !block_a.m_204336_(BlockTags.create(new ResourceLocation("jujutsucraft:barrier"))) && block_a.m_60734_() != Blocks.f_50036_ && (
/* 121 */                 block_a.m_60734_() == Blocks.f_50440_ || block_a.m_204336_(BlockTags.create(new ResourceLocation("minecraft:replaceable_plants"))) || block_a.m_204336_(BlockTags.create(new ResourceLocation("minecraft:tall_flowers"))) || block_a
/* 122 */                 .m_204336_(BlockTags.create(new ResourceLocation("minecraft:saplings"))) || block_a.m_204336_(BlockTags.create(new ResourceLocation("minecraft:leaves"))) || block_a.m_60734_() == Blocks.f_50034_ || block_a
/* 123 */                 .m_60734_() == Blocks.f_50359_)) {
/* 124 */                 if (block_a.m_60734_() == Blocks.f_50440_)
/* 125 */                 { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 126 */                     _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 127 */                           (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ dirt"); }
/*     */                    }
/* 129 */                 else if (block_a.m_204336_(BlockTags.create(new ResourceLocation("minecraft:saplings"))))
/* 130 */                 { if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 131 */                     _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 132 */                           (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ dead_bush"); }
/*     */                   
/*     */                    }
/* 135 */                 else if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 136 */                   _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 137 */                         (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock ~ ~ ~ air"); }
/*     */ 
/*     */                 
/* 140 */                 if (block_a.m_60734_() != world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60734_()) {
/* 141 */                   entity.getPersistentData().m_128347_("cnt6", entity.getPersistentData().m_128459_("cnt6") + 0.7D);
/* 142 */                   if (target_item.m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/* 143 */                     LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get())
/* 144 */                     { LivingEntity livingEntity1 = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity1.m_21205_() : ItemStack.f_41583_).m_41784_().m_128347_("C_Power", entity.getPersistentData().m_128459_("cnt6")); }
/* 145 */                     else { LivingEntity livingEntity1 = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity1.m_21206_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/* 146 */                         LivingEntity livingEntity2 = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity2.m_21206_() : ItemStack.f_41583_).m_41784_().m_128347_("C_Power", entity.getPersistentData().m_128459_("cnt6"));
/*     */                       }  }
/*     */                   
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */               
/* 153 */               z_pos = Math.round(z_pos + 1.0D);
/*     */             } 
/* 155 */             y_pos = Math.round(y_pos - 1.0D);
/*     */           } 
/* 157 */           x_pos = Math.round(x_pos + 1.0D);
/*     */         } 
/*     */       } else {
/* 160 */         if (entity.getPersistentData().m_128471_("PRESS_Z")) {
/* 161 */           entity.getPersistentData().m_128347_("cnt1", Math.min(entity.getPersistentData().m_128459_("cnt1"), 38.0D));
/*     */         }
/* 163 */         if (entity.getPersistentData().m_128459_("cnt10") > 0.0D) {
/* 164 */           entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */         }
/*     */       } 
/* 167 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*     */         
/* 169 */         Mob mob = (Mob)entity;
/* 170 */         mob = (Mob)entity;
/* 171 */         mob = (Mob)entity; mob = (Mob)entity;
/* 172 */         mob = (Mob)entity;
/*     */         
/* 174 */         mob = (Mob)entity;
/* 175 */         mob = (Mob)entity;
/* 176 */         mob = (Mob)entity; mob = (Mob)entity;
/* 177 */         mob = (Mob)entity;
/*     */         
/* 179 */         mob = (Mob)entity;
/* 180 */         mob = (Mob)entity;
/* 181 */         mob = (Mob)entity; mob = (Mob)entity;
/* 182 */         mob = (Mob)entity; RotateEntityProcedure.execute(((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123341_(), ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null)).m_82425_().m_123342_(), ((entity instanceof Mob) ? mob.m_5448_() : null).m_9236_().m_45547_(new ClipContext(((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F), ((entity instanceof Mob) ? mob.m_5448_() : null).m_20299_(1.0F).m_82549_(((entity instanceof Mob) ? mob.m_5448_() : null).m_20252_(1.0F).m_82490_(0.0D)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (entity instanceof Mob) ? (Entity)mob.m_5448_() : null))
/* 183 */             .m_82425_().m_123343_(), entity);
/*     */       } 
/*     */     } else {
/*     */       
/* 187 */       if (target_item.m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/* 188 */         entity.getPersistentData().m_128347_("cnt6", Math.max(entity.getPersistentData().m_128459_("cnt6"), target_item.m_41784_().m_128459_("C_Power")));
/* 189 */         _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get())
/* 190 */         { LivingEntity livingEntity = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41784_().m_128347_("C_Power", 0.0D);
/* 191 */           if (entity instanceof Player) { Player _player = (Player)entity;
/* 192 */             LivingEntity livingEntity1 = (LivingEntity)entity; _player.m_36335_().m_41524_(((entity instanceof LivingEntity) ? livingEntity1.m_21205_() : ItemStack.f_41583_).m_41720_(), 100); }  }
/* 193 */         else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/* 194 */             LivingEntity livingEntity1 = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity1.m_21206_() : ItemStack.f_41583_).m_41784_().m_128347_("C_Power", 0.0D);
/* 195 */             if (entity instanceof Player) { Player _player = (Player)entity;
/* 196 */               LivingEntity livingEntity2 = (LivingEntity)entity; _player.m_36335_().m_41524_(((entity instanceof LivingEntity) ? livingEntity2.m_21206_() : ItemStack.f_41583_).m_41720_(), 100); } 
/*     */           }  }
/*     */       
/* 199 */       }  energy = 1.0D + Math.sqrt(entity.getPersistentData().m_128459_("cnt6")) * 0.5D;
/* 200 */       CNT6 = 1.0D + energy * 0.03D;
/* 201 */       range = 5.0D + Math.min(energy / 10.0D, 10.0D);
/* 202 */       if (entity.getPersistentData().m_128459_("cnt1") <= 50.0D + energy * 0.5D) {
/* 203 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 204 */         pitch = Math.toRadians(entity.m_146909_());
/* 205 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * (2.0F + entity.m_20205_());
/* 206 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * (0.5D + entity.m_20205_());
/* 207 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * (2.0F + entity.m_20205_());
/* 208 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 209 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_ORANGE.get(), x_pos, y_pos, z_pos, (int)CNT6, 0.1D + CNT6 * 0.2D, 0.1D + CNT6 * 0.2D, 0.1D + CNT6 * 0.2D, 1.0D); }
/* 210 */          pitch = 0.8D;
/* 211 */         for (int index3 = 0; index3 < (int)Math.round(CNT6 + 1.0D); index3++) {
/* 212 */           if (world instanceof Level) { Level _level = (Level)world;
/* 213 */             if (!_level.m_5776_()) {
/* 214 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.2F, (float)pitch);
/*     */             } else {
/* 216 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, 1.2F, (float)pitch, false);
/*     */             }  }
/*     */           
/* 219 */           pitch -= 0.1D;
/*     */         } 
/* 221 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 222 */             _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 5, 6, false, false));  }
/* 223 */          entity.getPersistentData().m_128347_("Damage", 1.0D * CNT6);
/* 224 */         DamageFixProcedure.execute(entity);
/* 225 */         damage = entity.getPersistentData().m_128459_("Damage");
/* 226 */         yaw = entity.m_146908_();
/* 227 */         pitch = entity.m_146909_();
/* 228 */         for (int index4 = 0; index4 < 1; index4++) {
/*     */           
/* 230 */           Entity entity1 = entity;
/* 231 */           entity1.m_146922_((float)(yaw + (Math.random() - 0.5D) * (5.0D + CNT6 * 3.0D)));
/* 232 */           entity1.m_146926_((float)(pitch + (Math.random() - 0.5D) * (5.0D + CNT6 * 3.0D)));
/* 233 */           entity1.m_5618_(entity1.m_146908_());
/* 234 */           entity1.m_5616_(entity1.m_146908_());
/* 235 */           entity1.f_19859_ = entity1.m_146908_();
/* 236 */           entity1.f_19860_ = entity1.m_146909_();
/* 237 */           if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 238 */             _entity.f_20884_ = _entity.m_146908_();
/* 239 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */ 
/*     */           
/* 243 */           Entity _shootFrom = entity;
/* 244 */           Level projectileLevel = _shootFrom.m_9236_();
/* 245 */           if (!projectileLevel.m_5776_()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 256 */             Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback, byte piercing) { BulletCursePowerProjectileEntity bulletCursePowerProjectileEntity = new BulletCursePowerProjectileEntity((EntityType)JujutsucraftModEntities.BULLET_CURSE_POWER_PROJECTILE.get(), level); bulletCursePowerProjectileEntity.m_5602_(shooter); bulletCursePowerProjectileEntity.m_36781_(damage); bulletCursePowerProjectileEntity.m_36735_(knockback); bulletCursePowerProjectileEntity.m_20225_(true); bulletCursePowerProjectileEntity.m_36767_(piercing); return (Projectile)bulletCursePowerProjectileEntity; } }).getArrow(projectileLevel, entity, (float)damage, 0, (byte)1);
/* 257 */             _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1D, _shootFrom.m_20189_());
/* 258 */             _entityToSpawn.m_6686_((_shootFrom.m_20154_()).f_82479_, (_shootFrom.m_20154_()).f_82480_, (_shootFrom.m_20154_()).f_82481_, (float)(2.5D * CNT6 + Math.random() * 0.2D), 0.0F);
/* 259 */             projectileLevel.m_7967_((Entity)_entityToSpawn);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 264 */         Entity _ent = entity;
/* 265 */         _ent.m_146922_((float)yaw);
/* 266 */         _ent.m_146926_((float)pitch);
/* 267 */         _ent.m_5618_(_ent.m_146908_());
/* 268 */         _ent.m_5616_(_ent.m_146908_());
/* 269 */         _ent.f_19859_ = _ent.m_146908_();
/* 270 */         _ent.f_19860_ = _ent.m_146909_();
/* 271 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 272 */           _entity.f_20884_ = _entity.m_146908_();
/* 273 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */         
/* 276 */         entity.getPersistentData().m_128347_("Damage", energy);
/* 277 */         entity.getPersistentData().m_128347_("Range", range);
/* 278 */         entity.getPersistentData().m_128347_("knockback", 2.0D);
/* 279 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 280 */         entity.getPersistentData().m_128347_("cnt7", energy);
/*     */       }
/* 282 */       else if (entity.getPersistentData().m_128459_("cnt1") > 60.0D + energy * 0.5D) {
/* 283 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiFlowerOfferingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */