/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class SukunaEntityDiesProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
/*  25 */     if (entity == null || sourceentity == null)
/*     */       return; 
/*  27 */     boolean dieOnlySukuna = false;
/*  28 */     if (!entity.m_6084_()) {
/*  29 */       LivingEntity _livEnt = (LivingEntity)sourceentity; if (((sourceentity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.EXECUTIONERS_SWORD.get() && (
/*  30 */         sourceentity.getPersistentData().m_128459_("skill") <= 0.0D || sourceentity.getPersistentData().m_128471_("attack"))) {
/*  31 */         dieOnlySukuna = true;
/*     */       }
/*     */       
/*  34 */       if (sourceentity.getPersistentData().m_128459_("skill") >= 2800.0D && sourceentity.getPersistentData().m_128459_("skill") < 2850.0D) {
/*  35 */         dieOnlySukuna = true;
/*     */       }
/*  37 */       if (dieOnlySukuna)
/*  38 */         if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity) {
/*  39 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  40 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ITADORI_YUJI_SHIBUYA.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), MobSpawnType.MOB_SUMMONED, false, false);
/*  41 */             if (entityinstance != null) {
/*  42 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*  43 */               if (entityinstance instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entityinstance; if (!livingEntity.m_9236_().m_5776_())
/*  44 */                   livingEntity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.STUN.get(), 60, 1, false, false));  }
/*  45 */                entityinstance.m_20256_(new Vec3(entity.m_20184_().m_7096_(), entity.m_20184_().m_7098_(), entity.m_20184_().m_7094_()));
/*     */               
/*  47 */               Entity _ent = entityinstance;
/*  48 */               _ent.m_146922_(entity.m_146908_());
/*  49 */               _ent.m_146926_(entity.m_146909_());
/*  50 */               _ent.m_5618_(_ent.m_146908_());
/*  51 */               _ent.m_5616_(_ent.m_146908_());
/*  52 */               _ent.f_19859_ = _ent.m_146908_();
/*  53 */               _ent.f_19860_ = _ent.m_146909_();
/*  54 */               if (_ent instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)_ent;
/*  55 */                 livingEntity.f_20884_ = livingEntity.m_146908_();
/*  56 */                 livingEntity.f_20886_ = livingEntity.m_146908_(); }
/*     */ 
/*     */ 
/*     */               
/*  60 */               Entity _entity = entityinstance;
/*  61 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  62 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(3, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_);
/*  63 */                 _player.m_150109_().m_6596_(); }
/*  64 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  65 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.HEAD, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_); }
/*     */ 
/*     */ 
/*     */               
/*  69 */               _entity = entityinstance;
/*  70 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/*     */                 
/*  72 */                 LivingEntity livingEntity1 = (LivingEntity)entity;
/*     */                 
/*  74 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(2, (((entity instanceof LivingEntity) ? livingEntity1.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE.get()) ? ItemStack.f_41583_ : ((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_));
/*  75 */                 _player.m_150109_().m_6596_(); }
/*  76 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*     */                 
/*  78 */                 LivingEntity livingEntity1 = (LivingEntity)entity;
/*     */                 
/*  80 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.CHEST, (((entity instanceof LivingEntity) ? livingEntity1.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE.get()) ? ItemStack.f_41583_ : ((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_)); }
/*     */ 
/*     */ 
/*     */               
/*  84 */               _entity = entityinstance;
/*  85 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  86 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(1, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.LEGS) : ItemStack.f_41583_);
/*  87 */                 _player.m_150109_().m_6596_(); }
/*  88 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  89 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.LEGS, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.LEGS) : ItemStack.f_41583_); }
/*     */ 
/*     */ 
/*     */               
/*  93 */               _entity = entityinstance;
/*  94 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/*  95 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(0, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.FEET) : ItemStack.f_41583_);
/*  96 */                 _player.m_150109_().m_6596_(); }
/*  97 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*  98 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.FEET, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.FEET) : ItemStack.f_41583_); }
/*     */ 
/*     */               
/* 101 */               if (entityinstance instanceof LivingEntity) { LivingEntity livingEntity1 = (LivingEntity)entityinstance;
/* 102 */                 LivingEntity livingEntity2 = (LivingEntity)entity; ItemStack _setstack = ((entity instanceof LivingEntity) ? livingEntity2.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 103 */                 _setstack.m_41764_(1);
/* 104 */                 livingEntity1.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 105 */                 if (livingEntity1 instanceof Player) { Player _player = (Player)livingEntity1;
/* 106 */                   _player.m_150109_().m_6596_(); }
/*     */                  }
/* 108 */                if (entityinstance instanceof LivingEntity) { LivingEntity livingEntity1 = (LivingEntity)entityinstance;
/* 109 */                 LivingEntity livingEntity2 = (LivingEntity)entity; ItemStack _setstack = ((entity instanceof LivingEntity) ? livingEntity2.m_21206_() : ItemStack.f_41583_).m_41777_();
/* 110 */                 _setstack.m_41764_(1);
/* 111 */                 livingEntity1.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 112 */                 if (livingEntity1 instanceof Player) { Player _player = (Player)livingEntity1;
/* 113 */                   _player.m_150109_().m_6596_(); }
/*     */                  }
/* 115 */                _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */           
/* 118 */           if (!entity.m_9236_().m_5776_())
/* 119 */             entity.m_146870_(); 
/* 120 */         } else if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity) {
/* 121 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 122 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.FUSHIGURO_MEGUMI_SHIBUYA.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()), MobSpawnType.MOB_SUMMONED, false, false);
/* 123 */             if (entityinstance != null) {
/* 124 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 125 */               if (entityinstance instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entityinstance; if (!livingEntity.m_9236_().m_5776_())
/* 126 */                   livingEntity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.STUN.get(), 60, 1, false, false));  }
/* 127 */                entityinstance.m_20256_(new Vec3(entity.m_20184_().m_7096_(), entity.m_20184_().m_7098_(), entity.m_20184_().m_7094_()));
/*     */               
/* 129 */               Entity _ent = entityinstance;
/* 130 */               _ent.m_146922_(entity.m_146908_());
/* 131 */               _ent.m_146926_(entity.m_146909_());
/* 132 */               _ent.m_5618_(_ent.m_146908_());
/* 133 */               _ent.m_5616_(_ent.m_146908_());
/* 134 */               _ent.f_19859_ = _ent.m_146908_();
/* 135 */               _ent.f_19860_ = _ent.m_146909_();
/* 136 */               if (_ent instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)_ent;
/* 137 */                 livingEntity.f_20884_ = livingEntity.m_146908_();
/* 138 */                 livingEntity.f_20886_ = livingEntity.m_146908_(); }
/*     */ 
/*     */ 
/*     */               
/* 142 */               Entity _entity = entityinstance;
/* 143 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 144 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(3, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_);
/* 145 */                 _player.m_150109_().m_6596_(); }
/* 146 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 147 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.HEAD, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_); }
/*     */ 
/*     */ 
/*     */               
/* 151 */               _entity = entityinstance;
/* 152 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/*     */                 
/* 154 */                 LivingEntity livingEntity1 = (LivingEntity)entity;
/*     */                 
/* 156 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(2, (((entity instanceof LivingEntity) ? livingEntity1.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE.get()) ? ItemStack.f_41583_ : ((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_));
/* 157 */                 _player.m_150109_().m_6596_(); }
/* 158 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/*     */                 
/* 160 */                 LivingEntity livingEntity1 = (LivingEntity)entity;
/*     */                 
/* 162 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.CHEST, (((entity instanceof LivingEntity) ? livingEntity1.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.SUKUNA_BODY_CHESTPLATE.get()) ? ItemStack.f_41583_ : ((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_)); }
/*     */ 
/*     */ 
/*     */               
/* 166 */               _entity = entityinstance;
/* 167 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 168 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(1, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.LEGS) : ItemStack.f_41583_);
/* 169 */                 _player.m_150109_().m_6596_(); }
/* 170 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 171 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.LEGS, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.LEGS) : ItemStack.f_41583_); }
/*     */ 
/*     */ 
/*     */               
/* 175 */               _entity = entityinstance;
/* 176 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 177 */                 LivingEntity _entGetArmor = (LivingEntity)entity; (_player.m_150109_()).f_35975_.set(0, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.FEET) : ItemStack.f_41583_);
/* 178 */                 _player.m_150109_().m_6596_(); }
/* 179 */               else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 180 */                 LivingEntity _entGetArmor = (LivingEntity)entity; _living.m_8061_(EquipmentSlot.FEET, (entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.FEET) : ItemStack.f_41583_); }
/*     */ 
/*     */               
/* 183 */               if (entityinstance instanceof LivingEntity) { LivingEntity livingEntity1 = (LivingEntity)entityinstance;
/* 184 */                 LivingEntity livingEntity2 = (LivingEntity)entity; ItemStack _setstack = ((entity instanceof LivingEntity) ? livingEntity2.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 185 */                 _setstack.m_41764_(1);
/* 186 */                 livingEntity1.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 187 */                 if (livingEntity1 instanceof Player) { Player _player = (Player)livingEntity1;
/* 188 */                   _player.m_150109_().m_6596_(); }
/*     */                  }
/* 190 */                if (entityinstance instanceof LivingEntity) { LivingEntity livingEntity1 = (LivingEntity)entityinstance;
/* 191 */                 LivingEntity livingEntity2 = (LivingEntity)entity; ItemStack _setstack = ((entity instanceof LivingEntity) ? livingEntity2.m_21206_() : ItemStack.f_41583_).m_41777_();
/* 192 */                 _setstack.m_41764_(1);
/* 193 */                 livingEntity1.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 194 */                 if (livingEntity1 instanceof Player) { Player _player = (Player)livingEntity1;
/* 195 */                   _player.m_150109_().m_6596_(); }
/*     */                  }
/* 197 */                _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */           
/* 200 */           if (!entity.m_9236_().m_5776_())
/* 201 */             entity.m_146870_(); 
/*     */         }  
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SukunaEntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */