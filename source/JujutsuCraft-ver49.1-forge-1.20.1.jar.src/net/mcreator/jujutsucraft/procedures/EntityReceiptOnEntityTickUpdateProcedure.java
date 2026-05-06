/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.BulletKitchenKnifeEntity;
/*     */ import net.mcreator.jujutsucraft.entity.EntityReceiptEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class EntityReceiptOnEntityTickUpdateProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  34 */     if (entity == null)
/*     */       return; 
/*  36 */     double damage = 0.0D;
/*  37 */     double HP = 0.0D;
/*  38 */     double x_pos = 0.0D;
/*  39 */     double y_pos = 0.0D;
/*  40 */     double z_pos = 0.0D;
/*  41 */     double x_power = 0.0D;
/*  42 */     double y_power = 0.0D;
/*  43 */     double z_power = 0.0D;
/*  44 */     double speed = 0.0D;
/*  45 */     Entity owner_entity = null;
/*  46 */     if (LogicOwnerExistProcedure.execute(world, entity)) {
/*  47 */       owner_entity = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*     */     }
/*  49 */     if (!(owner_entity instanceof LivingEntity)) {
/*  50 */       owner_entity = entity;
/*     */     }
/*  52 */     x_pos = entity.m_20185_();
/*  53 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  54 */     z_pos = entity.m_20189_();
/*  55 */     x_power = (entity.m_20154_()).f_82479_;
/*  56 */     y_power = (entity.m_20154_()).f_82480_;
/*  57 */     z_power = (entity.m_20154_()).f_82481_;
/*  58 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  59 */     if (entity.getPersistentData().m_128459_("cnt1") < 10.0D) {
/*  60 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  61 */         if (world instanceof Level) { Level _level = (Level)world;
/*  62 */           if (!_level.m_5776_()) {
/*  63 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.ambient")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  65 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.fire.ambient")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/*  68 */         if (world instanceof Level) { Level _level = (Level)world;
/*  69 */           if (!_level.m_5776_()) {
/*  70 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 0.5F, 1.0F);
/*     */           } else {
/*  72 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")), SoundSource.NEUTRAL, 0.5F, 1.0F, false);
/*     */           }  }
/*     */       
/*     */       } 
/*  76 */       if ((entity.getPersistentData().m_128459_("cnt1") == 1.0D || Math.random() < 0.2D) && 
/*  77 */         world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  78 */         _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE.get(), x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, 0.0D); }
/*     */     
/*     */     } else {
/*  81 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  82 */         _level.m_8767_((ParticleOptions)ParticleTypes.f_123755_, x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, 0.0D); }
/*  83 */        EntityReceiptEntity _datEntI = (EntityReceiptEntity)entity; if ((entity instanceof EntityReceiptEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityReceiptEntity.DATA_mode)).intValue() : false) {
/*  84 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  85 */           _level.m_8767_((ParticleOptions)ParticleTypes.f_123797_, x_pos, y_pos, z_pos, 5, 0.1D, 0.1D, 0.1D, 0.5D); }
/*  86 */          if (world instanceof Level) { Level _level = (Level)world;
/*  87 */           if (!_level.m_5776_()) {
/*  88 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.item.pickup")), SoundSource.NEUTRAL, 1.0F, 1.0F);
/*     */           } else {
/*  90 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.item.pickup")), SoundSource.NEUTRAL, 1.0F, 1.0F, false);
/*     */           }  }
/*     */         
/*  93 */         EntityReceiptEntity entityReceiptEntity = (EntityReceiptEntity)entity; if (((entity instanceof EntityReceiptEntity) ? ((Integer)entityReceiptEntity.m_20088_().m_135370_(EntityReceiptEntity.DATA_mode)).intValue() : false) == true)
/*  94 */         { entity.getPersistentData().m_128347_("Damage", 2.4D);
/*  95 */           DamageFixProcedure.execute(entity);
/*  96 */           damage = entity.getPersistentData().m_128459_("Damage");
/*  97 */           if (world instanceof ServerLevel) { ServerLevel projectileLevel = (ServerLevel)world;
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
/*     */             
/* 109 */             Projectile _entityToSpawn = (new Object() { public Projectile getArrow(Level level, Entity shooter, float damage, int knockback, byte piercing) { BulletKitchenKnifeEntity bulletKitchenKnifeEntity = new BulletKitchenKnifeEntity((EntityType)JujutsucraftModEntities.BULLET_KITCHEN_KNIFE.get(), level); bulletKitchenKnifeEntity.m_5602_(shooter); bulletKitchenKnifeEntity.m_36781_(damage); bulletKitchenKnifeEntity.m_36735_(knockback); bulletKitchenKnifeEntity.m_20225_(true); bulletKitchenKnifeEntity.m_36767_(piercing); bulletKitchenKnifeEntity.m_36762_(true); return (Projectile)bulletKitchenKnifeEntity; } }).getArrow((Level)projectileLevel, owner_entity, (float)damage, 0, (byte)1);
/* 110 */             _entityToSpawn.m_6034_(x_pos, y_pos, z_pos);
/* 111 */             _entityToSpawn.m_6686_(x_power, y_power, z_power, 5.0F, 0.0F);
/* 112 */             projectileLevel.m_7967_((Entity)_entityToSpawn); }
/*     */            }
/* 114 */         else { EntityReceiptEntity entityReceiptEntity1 = (EntityReceiptEntity)entity; if (((entity instanceof EntityReceiptEntity) ? ((Integer)entityReceiptEntity1.m_20088_().m_135370_(EntityReceiptEntity.DATA_mode)).intValue() : 0) == 5)
/* 115 */           { speed = 6.5D;
/* 116 */             if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 117 */               Entity entityinstance = ((EntityType)JujutsucraftModEntities.CAR.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 118 */               if (entityinstance != null) {
/* 119 */                 entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 120 */                 SetRangedAmmoProcedure.execute(owner_entity, entityinstance);
/*     */                 
/* 122 */                 Entity _ent = entityinstance;
/* 123 */                 _ent.m_146922_(entity.m_146908_());
/* 124 */                 _ent.m_146926_(entity.m_146909_());
/* 125 */                 _ent.m_5618_(_ent.m_146908_());
/* 126 */                 _ent.m_5616_(_ent.m_146908_());
/* 127 */                 _ent.f_19859_ = _ent.m_146908_();
/* 128 */                 _ent.f_19860_ = _ent.m_146909_();
/* 129 */                 if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 130 */                   _entity.f_20884_ = _entity.m_146908_();
/* 131 */                   _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */                 
/* 134 */                 entityinstance.m_5997_(x_power * speed, y_power * speed, z_power * speed);
/* 135 */                 entityinstance.m_20256_(new Vec3(x_power * speed, y_power * speed, z_power * speed));
/* 136 */                 if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance; if (!_entity.m_9236_().m_5776_())
/* 137 */                     _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), 50, 0, false, false));  }
/* 138 */                  if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance; if (!_entity.m_9236_().m_5776_())
/* 139 */                     _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get(), 2147483647, 0, false, false));  }
/* 140 */                  entityinstance.getPersistentData().m_128379_("Shikigami", true);
/* 141 */                 entityinstance.getPersistentData().m_128379_("canFly", true);
/* 142 */                 entityinstance.getPersistentData().m_128347_("skill", 1706.0D);
/* 143 */                 entityinstance.getPersistentData().m_128347_("cnt1", 6.0D);
/* 144 */                 entityinstance.getPersistentData().m_128347_("cnt6", 2.5D);
/* 145 */                 entityinstance.getPersistentData().m_128347_("yaw", entity.m_146908_());
/* 146 */                 entityinstance.getPersistentData().m_128347_("pitch", entity.m_146909_());
/* 147 */                 entityinstance.getPersistentData().m_128347_("x_power", x_power * speed * 0.5D);
/* 148 */                 entityinstance.getPersistentData().m_128347_("y_power", y_power * speed * 0.5D);
/* 149 */                 entityinstance.getPersistentData().m_128347_("z_power", z_power * speed * 0.5D);
/* 150 */                 if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 151 */                   ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.SLAUGHTER_DEMON.get())).m_41777_();
/* 152 */                   _setstack.m_41764_(1);
/* 153 */                   _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 154 */                   if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 155 */                     _player.m_150109_().m_6596_(); }
/*     */                    }
/* 157 */                  _serverLevel.m_7967_(entityinstance);
/*     */               }  }
/*     */              }
/* 160 */           else { EntityReceiptEntity entityReceiptEntity2 = (EntityReceiptEntity)entity; if (((entity instanceof EntityReceiptEntity) ? ((Integer)entityReceiptEntity2.m_20088_().m_135370_(EntityReceiptEntity.DATA_mode)).intValue() : 0) == 6)
/* 161 */             { speed = 6.5D;
/* 162 */               if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 163 */                 Entity entityinstance = ((EntityType)JujutsucraftModEntities.TRUCK.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 164 */                 if (entityinstance != null) {
/* 165 */                   entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 166 */                   SetRangedAmmoProcedure.execute(owner_entity, entityinstance);
/*     */                   
/* 168 */                   Entity _ent = entityinstance;
/* 169 */                   _ent.m_146922_(entity.m_146908_());
/* 170 */                   _ent.m_146926_(entity.m_146909_());
/* 171 */                   _ent.m_5618_(_ent.m_146908_());
/* 172 */                   _ent.m_5616_(_ent.m_146908_());
/* 173 */                   _ent.f_19859_ = _ent.m_146908_();
/* 174 */                   _ent.f_19860_ = _ent.m_146909_();
/* 175 */                   if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 176 */                     _entity.f_20884_ = _entity.m_146908_();
/* 177 */                     _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */                   
/* 180 */                   entityinstance.m_5997_(x_power * speed, y_power * speed, z_power * speed);
/* 181 */                   entityinstance.m_20256_(new Vec3(x_power * speed, y_power * speed, z_power * speed));
/* 182 */                   if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance; if (!_entity.m_9236_().m_5776_())
/* 183 */                       _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), 50, 0, false, false));  }
/* 184 */                    if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance; if (!_entity.m_9236_().m_5776_())
/* 185 */                       _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get(), 2147483647, 0, false, false));  }
/* 186 */                    entityinstance.getPersistentData().m_128379_("Shikigami", true);
/* 187 */                   entityinstance.getPersistentData().m_128379_("canFly", true);
/* 188 */                   entityinstance.getPersistentData().m_128347_("skill", 1706.0D);
/* 189 */                   entityinstance.getPersistentData().m_128347_("cnt1", 6.0D);
/* 190 */                   entityinstance.getPersistentData().m_128347_("cnt6", 5.0D);
/* 191 */                   entityinstance.getPersistentData().m_128347_("yaw", entity.m_146908_());
/* 192 */                   entityinstance.getPersistentData().m_128347_("pitch", entity.m_146909_());
/* 193 */                   entityinstance.getPersistentData().m_128347_("x_power", x_power * speed * 0.5D);
/* 194 */                   entityinstance.getPersistentData().m_128347_("y_power", y_power * speed * 0.5D);
/* 195 */                   entityinstance.getPersistentData().m_128347_("z_power", z_power * speed * 0.5D);
/* 196 */                   if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity103 = (LivingEntity)entityinstance; if (_livingEntity103.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 197 */                       _livingEntity103.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(1.5D);  }
/* 198 */                    if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 199 */                     ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.SLAUGHTER_DEMON.get())).m_41777_();
/* 200 */                     _setstack.m_41764_(1);
/* 201 */                     _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 202 */                     if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 203 */                       _player.m_150109_().m_6596_(); }
/*     */                      }
/* 205 */                    _serverLevel.m_7967_(entityinstance);
/*     */                 }  }
/*     */                }
/* 208 */             else { EntityReceiptEntity entityReceiptEntity3 = (EntityReceiptEntity)entity; if (((entity instanceof EntityReceiptEntity) ? ((Integer)entityReceiptEntity3.m_20088_().m_135370_(EntityReceiptEntity.DATA_mode)).intValue() : 0) == 15 && 
/* 209 */                 world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 210 */                 Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_HOUSE.get()).m_262451_(_serverLevel, null, null, 
/* 211 */                     BlockPos.m_274561_(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos") + 16.0D, entity.getPersistentData().m_128459_("z_pos")), MobSpawnType.MOB_SUMMONED, false, false);
/* 212 */                 if (entityinstance != null)
/* 213 */                 { entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 214 */                   SetRangedAmmoProcedure.execute(owner_entity, entityinstance);
/* 215 */                   entityinstance.getPersistentData().m_128347_("skill", entity.getPersistentData().m_128459_("skill"));
/* 216 */                   entityinstance.getPersistentData().m_128347_("COOLDOWN_TICKS", entity.getPersistentData().m_128459_("COOLDOWN_TICKS"));
/* 217 */                   if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 218 */                     ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.ITADORI_ARM.get())).m_41777_();
/* 219 */                     _setstack.m_41764_(1);
/* 220 */                     _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 221 */                     if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 222 */                       _player.m_150109_().m_6596_(); }
/*     */                      }
/* 224 */                    _serverLevel.m_7967_(entityinstance); }  }
/*     */                }
/*     */              }
/*     */            }
/*     */       
/* 229 */       }  if (!entity.m_9236_().m_5776_())
/* 230 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityReceiptOnEntityTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */