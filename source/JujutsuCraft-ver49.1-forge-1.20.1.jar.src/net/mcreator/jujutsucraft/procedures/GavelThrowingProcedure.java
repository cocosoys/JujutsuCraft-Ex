/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.Container;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.common.capabilities.ForgeCapabilities;
/*     */ import net.minecraftforge.items.IItemHandler;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class GavelThrowingProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  37 */     if (entity == null)
/*     */       return; 
/*  39 */     Entity target_entity = null;
/*  40 */     double old_skill = 0.0D;
/*  41 */     double distance = 0.0D;
/*  42 */     double range = 0.0D;
/*  43 */     double x_pos = 0.0D;
/*  44 */     double z_pos = 0.0D;
/*  45 */     double yaw = 0.0D;
/*  46 */     double CNT6 = 0.0D;
/*  47 */     double y_power = 0.0D;
/*  48 */     double z_power = 0.0D;
/*  49 */     double x_power = 0.0D;
/*  50 */     double pitch = 0.0D;
/*  51 */     double y_pos = 0.0D;
/*  52 */     ItemStack ITEM_A = ItemStack.f_41583_;
/*  53 */     ItemStack item_offHand = ItemStack.f_41583_;
/*  54 */     ItemStack item_mainHand = ItemStack.f_41583_;
/*  55 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  56 */     entity.getPersistentData().m_128347_("cnt5", entity.getPersistentData().m_128459_("cnt5") + 1.0D);
/*  57 */     if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/*  58 */       if ((entity instanceof Player) ? entity.m_6144_() : (Math.random() < 0.5D)) {
/*  59 */         entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*     */       } else {
/*  61 */         entity.getPersistentData().m_128347_("cnt2", 2.0D);
/*     */       } 
/*     */     }
/*  64 */     if (entity.getPersistentData().m_128459_("cnt1") == 2.0D) {
/*  65 */       if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/*  66 */           _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 10, 4, false, false));  }
/*  67 */        Mob _mobEnt = (Mob)entity; LivingEntity livingEntity1 = (entity instanceof Mob) ? _mobEnt.m_5448_() : null;
/*  68 */       if (livingEntity1 instanceof LivingEntity) {
/*  69 */         RotateEntityProcedure.execute(livingEntity1.m_20185_(), livingEntity1.m_20186_() + livingEntity1.m_20206_() * 0.5D, livingEntity1.m_20189_(), entity);
/*     */       }
/*  71 */       if (entity.getPersistentData().m_128459_("cnt2") == 1.0D) {
/*  72 */         if (livingEntity1 instanceof LivingEntity) {
/*  73 */           entity.getPersistentData().m_128379_("PRESS_Z", true);
/*  74 */           if (entity instanceof LivingEntity) { LivingEntity _livEnt20 = (LivingEntity)entity; if (_livEnt20.m_21023_((MobEffect)JujutsucraftModMobEffects.DAMAGE_EFFECT.get()))
/*  75 */               entity.getPersistentData().m_128379_("PRESS_Z", false);  }
/*     */         
/*     */         } 
/*  78 */         if ((entity.getPersistentData().m_128471_("PRESS_Z") || entity.getPersistentData().m_128459_("cnt5") < 15.0D) && 
/*  79 */           entity.getPersistentData().m_128459_("cnt5") < 40.0D) {
/*  80 */           entity.getPersistentData().m_128347_("cnt1", -5.0D);
/*     */         }
/*     */       } 
/*     */       
/*  84 */       if (entity instanceof LivingEntity) { LivingEntity _livingEntity26 = (LivingEntity)entity; if (_livingEntity26.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  85 */           _livingEntity26.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-5.0D);  }
/*  86 */        if (entity instanceof LivingEntity) { LivingEntity _livingEntity28 = (LivingEntity)entity; if (_livingEntity28.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  87 */           _livingEntity28.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(Mth.m_216271_(RandomSource.m_216327_(), 0, 1));  }
/*  88 */        PlayAnimationProcedure.execute(world, entity);
/*  89 */       range = ReturnEntitySizeProcedure.execute(entity);
/*  90 */       yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  91 */       pitch = Math.toRadians(entity.m_146909_());
/*  92 */       distance = 0.5D + entity.m_20205_();
/*  93 */       x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/*  94 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * distance;
/*  95 */       z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/*  96 */       x_power = (entity.m_20154_()).f_82479_ * 9.0D;
/*  97 */       y_power = (entity.m_20154_()).f_82480_ * 9.0D;
/*  98 */       z_power = (entity.m_20154_()).f_82481_ * 9.0D;
/*  99 */       LivingEntity _livEnt = (LivingEntity)entity; item_mainHand = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 100 */       _livEnt = (LivingEntity)entity; item_offHand = ((entity instanceof LivingEntity) ? _livEnt.m_21206_() : ItemStack.f_41583_).m_41777_();
/* 101 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 102 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.THROWING_ITEM.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 103 */         if (entityinstance != null) {
/* 104 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */           
/* 106 */           Entity _ent = entityinstance;
/* 107 */           _ent.m_6021_(x_pos, y_pos, z_pos);
/* 108 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 109 */             _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/* 111 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */           
/* 113 */           _ent = entityinstance;
/* 114 */           _ent.m_146922_(entity.m_146908_());
/* 115 */           _ent.m_146926_(entity.m_146909_());
/* 116 */           _ent.m_5618_(_ent.m_146908_());
/* 117 */           _ent.m_5616_(_ent.m_146908_());
/* 118 */           _ent.f_19859_ = _ent.m_146908_();
/* 119 */           _ent.f_19860_ = _ent.m_146909_();
/* 120 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 121 */             _entity.f_20884_ = _entity.m_146908_();
/* 122 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/* 125 */           entityinstance.m_20256_(new Vec3(x_power, y_power, z_power));
/* 126 */           entityinstance.getPersistentData().m_128347_("x_power", x_power);
/* 127 */           entityinstance.getPersistentData().m_128347_("y_power", y_power);
/* 128 */           entityinstance.getPersistentData().m_128347_("z_power", z_power);
/* 129 */           if (entityinstance instanceof net.mcreator.jujutsucraft.entity.ThrowingItemEntity) {
/* 130 */             PlayAnimationEntity2Procedure.execute(entityinstance, "rotation1");
/*     */           }
/* 132 */           if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL.get())
/* 133 */           { if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 134 */               ItemStack _setstack = item_mainHand.m_41777_().m_41777_();
/* 135 */               _setstack.m_41764_(1);
/* 136 */               _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 137 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 138 */                 _player.m_150109_().m_6596_(); }  }
/*     */              }
/* 140 */           else if (item_offHand.m_41720_() == JujutsucraftModItems.GAVEL.get())
/* 141 */           { if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 142 */               ItemStack _setstack = item_offHand.m_41777_().m_41777_();
/* 143 */               _setstack.m_41764_(1);
/* 144 */               _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 145 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 146 */                 _player.m_150109_().m_6596_(); }
/*     */                }
/*     */              }
/* 149 */           else { if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 150 */               ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.GAVEL.get())).m_41777_();
/* 151 */               _setstack.m_41764_(1);
/* 152 */               _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 153 */               if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 154 */                 _player.m_150109_().m_6596_(); }
/*     */                }
/*     */             
/* 157 */             AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 158 */             Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 159 */             if (_iitemhandlerref.get() != null) {
/* 160 */               for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 161 */                 ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 162 */                 itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx);
/* 163 */                 if (itemstackiterator.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/* 164 */                   if (entityinstance instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityinstance;
/* 165 */                     ItemStack _setstack = itemstackiterator.m_41777_().m_41777_();
/* 166 */                     _setstack.m_41764_(1);
/* 167 */                     _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 168 */                     if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 169 */                       _player.m_150109_().m_6596_(); }
/*     */                      }
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } }
/*     */           
/* 177 */           entityinstance.getPersistentData().m_128347_("cnt6", ((entity.getPersistentData().m_128459_("cnt2") == 1.0D) ? -1 : true));
/* 178 */           _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */       
/* 181 */       if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/* 182 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 183 */           ItemStack _setstack = ItemStack.f_41583_.m_41777_();
/* 184 */           _setstack.m_41764_(1);
/* 185 */           _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 186 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 187 */             _player.m_150109_().m_6596_(); }  }
/*     */       
/* 189 */       } else if (item_offHand.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/* 190 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 191 */           ItemStack _setstack = ItemStack.f_41583_.m_41777_();
/* 192 */           _setstack.m_41764_(1);
/* 193 */           _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 194 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 195 */             _player.m_150109_().m_6596_(); }
/*     */            }
/*     */       
/*     */       } else {
/* 199 */         AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 200 */         Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 201 */         if (_iitemhandlerref.get() != null) {
/* 202 */           for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 203 */             ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 204 */             itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx);
/* 205 */             if (itemstackiterator.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/* 206 */               if (entity instanceof Player) { Player _player = (Player)entity;
/* 207 */                 ItemStack _stktoremove = itemstackiterator;
/* 208 */                 _player.m_150109_().m_36022_(p -> (_stktoremove.m_41720_() == p.m_41720_()), itemstackiterator.m_41613_(), (Container)_player.f_36095_.m_39730_()); }
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 216 */       ParticleGeneratorCircleProcedure.execute(world, 18.0D + CNT6 * 3.0D, entity.m_146909_(), 0.0D, 30.0D, 8.0D, x_pos, x_pos - x_power, y_pos, y_pos - y_power, entity.m_146908_(), z_pos, z_pos - z_power, "crit");
/* 217 */       if (world instanceof Level) { Level _level = (Level)world;
/* 218 */         if (!_level.m_5776_()) {
/* 219 */           _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")), SoundSource.NEUTRAL, 2.0F, 1.0F);
/*     */         } else {
/* 221 */           _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")), SoundSource.NEUTRAL, 2.0F, 1.0F, false);
/*     */         }  }
/*     */     
/*     */     } 
/* 225 */     if (entity.getPersistentData().m_128459_("cnt1") > 10.0D)
/* 226 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GavelThrowingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */