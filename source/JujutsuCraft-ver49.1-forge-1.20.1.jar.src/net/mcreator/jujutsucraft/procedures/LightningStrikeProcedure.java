/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModParticleTypes;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class LightningStrikeProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  31 */     if (entity == null)
/*     */       return; 
/*  33 */     boolean logic_a = false;
/*  34 */     boolean logic_attack = false;
/*  35 */     double dis = 0.0D;
/*  36 */     double x_pos = 0.0D;
/*  37 */     double y_pos = 0.0D;
/*  38 */     double z_pos = 0.0D;
/*  39 */     double power = 0.0D;
/*  40 */     double repeat_num = 0.0D;
/*  41 */     double x_power = 0.0D;
/*  42 */     double y_power = 0.0D;
/*  43 */     double z_power = 0.0D;
/*  44 */     double max_power = 0.0D;
/*  45 */     double energy = 0.0D;
/*  46 */     double repeat_num_now = 0.0D;
/*  47 */     double x_target = 0.0D;
/*  48 */     double y_target = 0.0D;
/*  49 */     double z_target = 0.0D;
/*  50 */     double x_pos_test = 0.0D;
/*  51 */     double y_pos_test = 0.0D;
/*  52 */     double z_pos_test = 0.0D;
/*  53 */     double CNT6 = 0.0D;
/*  54 */     if ((entity.getPersistentData().m_128459_("cnt1") == 0.0D && entity.m_20069_()) || entity.getPersistentData().m_128459_("cnt2") > 180.0D) {
/*  55 */       LightningStrike2Procedure.execute(world, x, y, z, entity);
/*     */     } else {
/*  57 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  58 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  59 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  60 */           _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI.get(), entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_(), 
/*  61 */               (int)(8.0D * ReturnEntitySizeProcedure.execute(entity)), 0.25D * entity.m_20205_(), 0.25D * entity.m_20206_(), 0.25D * entity.m_20205_(), 0.1D); }
/*  62 */          if (world instanceof Level) { Level _level = (Level)world;
/*  63 */           if (!_level.m_5776_()) {
/*  64 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.5F);
/*     */           } else {
/*  66 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, 1.0F, 1.5F, false);
/*     */           }  }
/*     */         
/*  69 */         if (world instanceof Level) { Level _level = (Level)world;
/*  70 */           if (!_level.m_5776_()) {
/*  71 */             _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:thunder_impact")), SoundSource.NEUTRAL, 1.0F, 1.5F);
/*     */           } else {
/*  73 */             _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:thunder_impact")), SoundSource.NEUTRAL, 1.0F, 1.5F, false);
/*     */           }  }
/*     */         
/*  76 */         if (world instanceof Level) { Level _level = (Level)world; if (!_level.m_5776_())
/*  77 */             _level.m_254849_(null, x, y, z, 0.0F, Level.ExplosionInteraction.NONE);  }
/*  78 */          for (int index0 = 0; index0 < 100; index0++) {
/*  79 */           logic_attack = false;
/*     */           
/*  81 */           Vec3 _center = new Vec3(x, y, z);
/*  82 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(128.0D), e -> true);
/*  83 */           Iterator<Entity> iterator = _entfound.iterator(); label150: while (true) { Entity entityiterator; while (true) { if (iterator.hasNext()) { entityiterator = iterator.next();
/*  84 */                 if (entity != entityiterator)
/*  85 */                 { if (!LogicAttackProcedure.execute(world, entity, entityiterator)) { if (entityiterator instanceof net.mcreator.jujutsucraft.entity.EntityItemEntity)
/*  86 */                     { LivingEntity _entGetArmor = (LivingEntity)entityiterator; if (((entityiterator instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.NYOI_STAFF.get() && entity
/*  87 */                         .m_20149_().equals(entityiterator.getPersistentData().m_128461_("OWNER_UUID"))) break;  }  continue; }  break; }  continue; }  break label150; }  if (entityiterator.getPersistentData().m_128459_("Thunder") >= 5.0D) {
/*  88 */               logic_a = true;
/*  89 */               logic_attack = true;
/*  90 */               power = Math.min(entityiterator.getPersistentData().m_128459_("Thunder"), 15.0D) - 5.0D;
/*  91 */               dis = GetDistanceIteratorProcedure.execute(entity, entityiterator);
/*  92 */               x_target = entityiterator.m_20185_();
/*  93 */               y_target = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D + entityiterator.m_20206_() * 0.5D * Math.random();
/*  94 */               z_target = entityiterator.m_20189_();
/*  95 */               entityiterator.getPersistentData().m_128347_("Thunder", 0.0D);
/*     */               
/*     */               break;
/*     */             }  }
/*     */ 
/*     */           
/* 101 */           if (logic_attack) {
/* 102 */             x_pos = entity.m_20185_();
/* 103 */             y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 104 */             z_pos = entity.m_20189_();
/* 105 */             energy = 1.0D + power * 0.05D;
/* 106 */             repeat_num = Math.round(dis * 4.0D + 4.0D);
/* 107 */             repeat_num_now = 0.0D;
/* 108 */             for (int index1 = 0; index1 < (int)repeat_num; index1++) {
/* 109 */               repeat_num_now = Math.round(repeat_num_now + 1.0D);
/* 110 */               x_power = x_target - x_pos;
/* 111 */               y_power = y_target - y_pos;
/* 112 */               z_power = z_target - z_pos;
/* 113 */               dis = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 114 */               if (dis != 0.0D) {
/* 115 */                 x_power /= dis * 4.0D;
/* 116 */                 y_power /= dis * 4.0D;
/* 117 */                 z_power /= dis * 4.0D;
/* 118 */                 if (repeat_num_now < repeat_num) {
/* 119 */                   if (repeat_num_now % 4.0D == 1.0D || world.m_8055_(BlockPos.m_274561_(x_pos + x_power * 2.0D, y_pos + y_power * 2.0D, z_pos + z_power * 2.0D)).m_60815_()) {
/* 120 */                     for (int index2 = 0; index2 < 32; index2++) {
/* 121 */                       x_power = (Math.random() - 0.5D) * dis * 3.0D;
/* 122 */                       y_power = (Math.random() - 0.5D) * dis * 3.0D;
/* 123 */                       z_power = (Math.random() - 0.5D) * dis * 3.0D;
/* 124 */                       x_power = x_target + x_power;
/* 125 */                       y_power = y_target + y_power;
/* 126 */                       z_power = z_target + z_power;
/* 127 */                       entity.getPersistentData().m_128347_("x_power", x_power - x_pos);
/* 128 */                       entity.getPersistentData().m_128347_("y_power", y_power - y_pos);
/* 129 */                       entity.getPersistentData().m_128347_("z_power", z_power - z_pos);
/* 130 */                       entity.getPersistentData().m_128347_("cnt2", 
/* 131 */                           Math.sqrt(Math.pow(entity.getPersistentData().m_128459_("x_power"), 2.0D) + Math.pow(entity.getPersistentData().m_128459_("y_power"), 2.0D) + Math.pow(entity.getPersistentData().m_128459_("z_power"), 2.0D)));
/* 132 */                       if (entity.getPersistentData().m_128459_("cnt2") != 0.0D) {
/* 133 */                         entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_power") / entity.getPersistentData().m_128459_("cnt2") * 4.0D);
/* 134 */                         entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_power") / entity.getPersistentData().m_128459_("cnt2") * 4.0D);
/* 135 */                         entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_power") / entity.getPersistentData().m_128459_("cnt2") * 4.0D);
/*     */                       } 
/* 137 */                       x_power = entity.getPersistentData().m_128459_("x_power");
/* 138 */                       y_power = entity.getPersistentData().m_128459_("y_power");
/* 139 */                       z_power = entity.getPersistentData().m_128459_("z_power");
/* 140 */                       x_pos_test = x_pos;
/* 141 */                       y_pos_test = y_pos;
/* 142 */                       z_pos_test = z_pos;
/* 143 */                       logic_attack = true;
/* 144 */                       for (int index3 = 0; index3 < 2; index3++) {
/* 145 */                         if (world.m_8055_(BlockPos.m_274561_(x_pos_test, y_pos_test, z_pos_test)).m_60815_()) {
/* 146 */                           logic_attack = false;
/*     */                           break;
/*     */                         } 
/* 149 */                         x_pos_test += x_power;
/* 150 */                         y_pos_test += y_power;
/* 151 */                         z_pos_test += z_power;
/*     */                       } 
/* 153 */                       if (logic_attack) {
/*     */                         break;
/*     */                       }
/*     */                     } 
/*     */                   }
/* 158 */                   x_power = entity.getPersistentData().m_128459_("x_power");
/* 159 */                   y_power = entity.getPersistentData().m_128459_("y_power");
/* 160 */                   z_power = entity.getPersistentData().m_128459_("z_power");
/*     */                 } 
/*     */               } 
/* 163 */               if (repeat_num_now % 2.0D == 0.0D) {
/* 164 */                 if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 165 */                   _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI.get(), x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, 0.0D); }
/* 166 */                  if (repeat_num_now % 4.0D == 0.0D) {
/* 167 */                   if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 168 */                     _level.m_8767_((ParticleOptions)ParticleTypes.f_123747_, x_pos, y_pos, z_pos, 1, 0.1D, 0.1D, 0.1D, 0.0D); }
/* 169 */                    entity.getPersistentData().m_128347_("Damage", 30.0D * energy);
/* 170 */                   entity.getPersistentData().m_128347_("Range", 5.0D);
/* 171 */                   entity.getPersistentData().m_128347_("knockback", 0.1D);
/* 172 */                   entity.getPersistentData().m_128347_("projectile_type", 1.0D);
/* 173 */                   entity.getPersistentData().m_128347_("effect", 1.0D);
/* 174 */                   entity.getPersistentData().m_128347_("effectConfirm", 2.0D);
/* 175 */                   RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 176 */                   if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 177 */                     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 178 */                       _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI.get(), x_pos, y_pos, z_pos, (int)(20.0D * energy), 0.25D, 0.25D, 0.25D, 0.5D * energy); }
/* 179 */                      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 180 */                       _level.m_8767_((ParticleOptions)ParticleTypes.f_123813_, x_pos, y_pos, z_pos, (int)(4.0D * energy), 0.25D, 0.25D, 0.25D, 0.5D * energy); }
/* 181 */                      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 182 */                       _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x_pos, y_pos, z_pos, (int)(4.0D * energy), 0.25D, 0.25D, 0.25D, 0.5D * energy); }
/* 183 */                      entity.getPersistentData().m_128347_("BlockRange", 1.0D * energy);
/* 184 */                     entity.getPersistentData().m_128347_("BlockDamage", 4.0D * energy);
/* 185 */                     entity.getPersistentData().m_128379_("noEffect", true);
/* 186 */                     BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */                   } 
/*     */                 } 
/*     */               } 
/* 190 */               if (repeat_num_now + 1.0D >= repeat_num) {
/* 191 */                 if (dis > 1.5D) {
/* 192 */                   repeat_num = Math.round(repeat_num + 1.0D);
/*     */                 }
/* 194 */                 else if (repeat_num_now >= repeat_num) {
/* 195 */                   if (dis < 0.3D) {
/*     */                     break;
/*     */                   }
/* 198 */                   repeat_num = Math.round(repeat_num + 1.0D);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/* 203 */               x_pos += x_power;
/* 204 */               y_pos += y_power;
/* 205 */               z_pos += z_power;
/*     */             } 
/* 207 */             if (world instanceof Level) { Level _level = (Level)world;
/* 208 */               if (!_level.m_5776_()) {
/* 209 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, (float)energy, 1.5F);
/*     */               } else {
/* 211 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:electric_shock")), SoundSource.NEUTRAL, (float)energy, 1.5F, false);
/*     */               }  }
/*     */             
/* 214 */             if (world instanceof Level) { Level _level = (Level)world;
/* 215 */               if (!_level.m_5776_()) {
/* 216 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.impact")), SoundSource.NEUTRAL, (float)energy, 1.5F);
/*     */               } else {
/* 218 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.impact")), SoundSource.NEUTRAL, (float)energy, 1.5F, false);
/*     */               }  }
/*     */             
/* 221 */             if (world instanceof Level) { Level _level = (Level)world;
/* 222 */               if (!_level.m_5776_()) {
/* 223 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, (float)energy, 1.5F);
/*     */               } else {
/* 225 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.lightning_bolt.thunder")), SoundSource.NEUTRAL, (float)energy, 1.5F, false);
/*     */               }  }
/*     */             
/* 228 */             if (world instanceof Level) { Level _level = (Level)world;
/* 229 */               if (!_level.m_5776_()) {
/* 230 */                 _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:thunder_impact")), SoundSource.NEUTRAL, (float)energy, 1.5F);
/*     */               } else {
/* 232 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:thunder_impact")), SoundSource.NEUTRAL, (float)energy, 1.5F, false);
/*     */               }  }
/*     */             
/* 235 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 236 */               _level.m_8767_((ParticleOptions)JujutsucraftModParticleTypes.PARTICLE_THUNDER_BLUE_MINI.get(), x_pos, y_pos, z_pos, (int)(25.0D * energy), 0.5D, 0.5D, 0.5D, 1.0D * energy); }
/* 237 */              max_power = Math.max(max_power, entity.getPersistentData().m_128459_("Damage"));
/*     */           } else {
/* 239 */             entity.getPersistentData().m_128347_("Damage", max_power);
/*     */             break;
/*     */           } 
/*     */         } 
/* 243 */         if (logic_a) {
/* 244 */           if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 245 */             _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*     */           
/* 247 */           Entity _ent = entity;
/* 248 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 249 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 250 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "effect give @s slowness 1 4 true");
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 255 */       if (entity.getPersistentData().m_128459_("cnt1") > 10.0D) {
/* 256 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       }
/* 258 */       x_pos = entity.m_20185_();
/* 259 */       y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 260 */       z_pos = entity.m_20189_();
/* 261 */       power = entity.getPersistentData().m_128459_("Damage");
/* 262 */       entity.getPersistentData().m_128347_("Damage", 10.0D);
/* 263 */       entity.getPersistentData().m_128347_("Range", (2.0F + entity.m_20205_()));
/* 264 */       entity.getPersistentData().m_128347_("knockback", 0.1D);
/* 265 */       entity.getPersistentData().m_128347_("effect", 9.0D);
/* 266 */       RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 267 */       entity.getPersistentData().m_128347_("Damage", Math.max(power, entity.getPersistentData().m_128459_("Damage")));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LightningStrikeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */