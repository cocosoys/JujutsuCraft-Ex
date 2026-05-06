/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class DeadlySentencingProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  33 */     if (entity == null)
/*     */       return; 
/*  35 */     ItemStack item_mainHand = ItemStack.f_41583_;
/*  36 */     Entity entity_a = null;
/*  37 */     double x_center = 0.0D;
/*  38 */     double z_center = 0.0D;
/*  39 */     double num1 = 0.0D;
/*  40 */     double x_pos = 0.0D;
/*  41 */     double y_center = 0.0D;
/*  42 */     double y_pos = 0.0D;
/*  43 */     double z_pos = 0.0D;
/*  44 */     double yaw = 0.0D;
/*  45 */     double dis = 0.0D;
/*  46 */     double tick = 0.0D;
/*  47 */     double num3 = 0.0D;
/*  48 */     double num2 = 0.0D;
/*  49 */     entity.getPersistentData().m_128347_("select", 27.0D);
/*  50 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  51 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  52 */       if (entity.getPersistentData().m_128459_("cnt1") % 10.0D == 1.0D) {
/*  53 */         GetGavelProcedure.execute(world, x, y, z, entity);
/*  54 */         for (int index0 = 0; index0 < 5; index0++) {
/*  55 */           LivingEntity livingEntity = (LivingEntity)entity; item_mainHand = ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41777_();
/*  56 */           if (item_mainHand.m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/*     */             break;
/*     */           }
/*  59 */           GavelRightClicked2Procedure.execute(world, x, y, z, entity);
/*     */         } 
/*  61 */         LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.GAVEL.get()) {
/*  62 */           if (entity instanceof net.minecraft.world.entity.player.Player && 
/*  63 */             entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  64 */             _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*     */           
/*  66 */           if (world instanceof Level) { Level _level = (Level)world;
/*  67 */             if (!_level.m_5776_()) {
/*  68 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:gavel")), SoundSource.NEUTRAL, 1.5F, 1.25F);
/*     */             } else {
/*  70 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:gavel")), SoundSource.NEUTRAL, 1.5F, 1.25F, false);
/*     */             }  }
/*     */           
/*  73 */           if (world instanceof Level) { Level _level = (Level)world;
/*  74 */             if (!_level.m_5776_()) {
/*  75 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:gavel")), SoundSource.NEUTRAL, 1.5F, 1.25F);
/*     */             } else {
/*  77 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("jujutsucraft:gavel")), SoundSource.NEUTRAL, 1.5F, 1.25F, false);
/*     */             }  }
/*     */           
/*  80 */           if (entity instanceof LivingEntity) { LivingEntity _livingEntity11 = (LivingEntity)entity; if (_livingEntity11.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  81 */               _livingEntity11.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(4.0D);  }
/*  82 */            if (entity instanceof LivingEntity) { LivingEntity _livingEntity12 = (LivingEntity)entity; if (_livingEntity12.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  83 */               _livingEntity12.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(4.0D);  }
/*  84 */            PlayAnimationProcedure.execute(world, entity);
/*     */         } 
/*  86 */       } else if (entity.getPersistentData().m_128459_("cnt1") % 10.0D == 5.0D) {
/*  87 */         if (entity instanceof LivingEntity) { LivingEntity _livingEntity14 = (LivingEntity)entity; if (_livingEntity14.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()))
/*  88 */             _livingEntity14.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_1.get()).m_22100_(-49.0D);  }
/*  89 */          if (entity instanceof LivingEntity) { LivingEntity _livingEntity15 = (LivingEntity)entity; if (_livingEntity15.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()))
/*  90 */             _livingEntity15.m_21051_((Attribute)JujutsucraftModAttributes.ANIMATION_2.get()).m_22100_(0.0D);  }
/*  91 */          PlayAnimationProcedure.execute(world, entity);
/*     */       } 
/*  93 */       if (entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  94 */         entity.getPersistentData().m_128347_("x_power", -1.0D);
/*  95 */         if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  96 */           entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */         }
/*  98 */         dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  99 */         yaw = 0.0D;
/* 100 */         x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/* 101 */         y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/* 102 */         z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/* 103 */         for (int index1 = 0; index1 < 20; index1++) {
/* 104 */           x_pos = x_center + Math.cos(Math.toRadians(yaw)) * (dis - 7.5D);
/* 105 */           y_pos = y_center - 1.0D;
/* 106 */           z_pos = z_center + Math.sin(Math.toRadians(yaw)) * (dis - 7.5D);
/* 107 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 108 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_GUILLOTINE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 109 */             if (entityinstance != null) {
/* 110 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */               
/* 112 */               Entity _ent = entityinstance;
/* 113 */               _ent.m_6021_(x_pos, y_pos, z_pos);
/* 114 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 115 */                 _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */ 
/*     */               
/* 118 */               _ent = entityinstance;
/* 119 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 120 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 121 */                       .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */               }
/*     */ 
/*     */               
/* 125 */               _ent = entityinstance;
/* 126 */               _ent.m_146922_((float)(yaw + 90.0D));
/* 127 */               _ent.m_146926_(0.0F);
/* 128 */               _ent.m_5618_(_ent.m_146908_());
/* 129 */               _ent.m_5616_(_ent.m_146908_());
/* 130 */               _ent.f_19859_ = _ent.m_146908_();
/* 131 */               _ent.f_19860_ = _ent.m_146909_();
/* 132 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 133 */                 _entity.f_20884_ = _entity.m_146908_();
/* 134 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 137 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 138 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 139 */               if (entityinstance instanceof net.mcreator.jujutsucraft.entity.EntityGuillotineEntity) {
/* 140 */                 PlayAnimationEntity2Procedure.execute(entityinstance, "idle" + Math.round(Mth.m_216271_(RandomSource.m_216327_(), 1, 6)));
/*     */               }
/* 142 */               if (entity instanceof LivingEntity) { LivingEntity _livingEntity38 = (LivingEntity)entity; if (_livingEntity38.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 143 */                   _livingEntity38.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(dis / 17.0D);  }
/* 144 */                _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */           
/* 147 */           yaw += 18.0D;
/* 148 */           num1++;
/*     */         } 
/*     */       } 
/*     */     } 
/* 152 */     entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("takada_UUID"));
/* 153 */     if (!(entity_a instanceof net.mcreator.jujutsucraft.entity.JudgemanEntity)) {
/* 154 */       num1 = Math.toRadians((entity.m_146908_() + 90.0F + 180.0F));
/* 155 */       x_pos = entity.m_20185_() + Math.cos(num1) * (5.0F + entity.m_20205_());
/* 156 */       y_pos = entity.m_20186_();
/* 157 */       z_pos = entity.m_20189_() + Math.sin(num1) * (5.0F + entity.m_20205_());
/* 158 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 159 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.JUDGEMAN.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 160 */         if (entityinstance != null) {
/* 161 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 162 */           SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */           
/* 164 */           Entity _ent = entityinstance;
/* 165 */           _ent.m_146922_(entity.m_146908_());
/* 166 */           _ent.m_146926_(0.0F);
/* 167 */           _ent.m_5618_(_ent.m_146908_());
/* 168 */           _ent.m_5616_(_ent.m_146908_());
/* 169 */           _ent.f_19859_ = _ent.m_146908_();
/* 170 */           _ent.f_19860_ = _ent.m_146909_();
/* 171 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 172 */             _entity.f_20884_ = _entity.m_146908_();
/* 173 */             _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */           
/* 176 */           entity.getPersistentData().m_128359_("takada_UUID", entityinstance.m_20149_());
/* 177 */           entityinstance.getPersistentData().m_128379_("domain_entity", true);
/*     */           
/* 179 */           _ent = entityinstance;
/* 180 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 181 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 182 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Invulnerable:1b}");
/*     */           }
/*     */           
/* 185 */           entity_a = entityinstance;
/* 186 */           _serverLevel.m_7967_(entityinstance);
/*     */         }  }
/*     */     
/*     */     } 
/* 190 */     if (entity_a instanceof net.mcreator.jujutsucraft.entity.JudgemanEntity) {
/* 191 */       num1 = (entity_a.m_146908_() % 360.0F);
/*     */       
/* 193 */       Entity _ent = entity_a;
/* 194 */       _ent.m_146922_(entity.m_146908_() % 360.0F);
/* 195 */       _ent.m_146926_(entity.m_146909_());
/* 196 */       _ent.m_5618_(_ent.m_146908_());
/* 197 */       _ent.m_5616_(_ent.m_146908_());
/* 198 */       _ent.f_19859_ = _ent.m_146908_();
/* 199 */       _ent.f_19860_ = _ent.m_146909_();
/* 200 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 201 */         _entity.f_20884_ = _entity.m_146908_();
/* 202 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/* 205 */       num2 = num1 - entity.m_146908_();
/* 206 */       if (Math.abs(num2) > 180.0D) {
/*     */         
/* 208 */         _ent = entity_a;
/* 209 */         _ent.m_146922_((float)(num1 + Math.min(8.0D, Math.abs(num2)) * ((num2 < 0.0D) ? -1 : true)));
/* 210 */         _ent.m_146926_(entity.m_146909_());
/* 211 */         _ent.m_5618_(_ent.m_146908_());
/* 212 */         _ent.m_5616_(_ent.m_146908_());
/* 213 */         _ent.f_19859_ = _ent.m_146908_();
/* 214 */         _ent.f_19860_ = _ent.m_146909_();
/* 215 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 216 */           _entity.f_20884_ = _entity.m_146908_();
/* 217 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */       
/*     */       } else {
/*     */         
/* 222 */         _ent = entity_a;
/* 223 */         _ent.m_146922_((float)(num1 + Math.min(8.0D, Math.abs(num2)) * ((num2 > 0.0D) ? -1 : true)));
/* 224 */         _ent.m_146926_(entity.m_146909_());
/* 225 */         _ent.m_5618_(_ent.m_146908_());
/* 226 */         _ent.m_5616_(_ent.m_146908_());
/* 227 */         _ent.f_19859_ = _ent.m_146908_();
/* 228 */         _ent.f_19860_ = _ent.m_146909_();
/* 229 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 230 */           _entity.f_20884_ = _entity.m_146908_();
/* 231 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */       
/* 235 */       num1 = Math.toRadians((entity_a.m_146908_() + 90.0F + 180.0F));
/* 236 */       x_pos = entity.m_20185_() + Math.cos(num1) * (5.0F + entity.m_20205_());
/* 237 */       y_pos = entity.m_20186_();
/* 238 */       z_pos = entity.m_20189_() + Math.sin(num1) * (5.0F + entity.m_20205_());
/*     */       
/* 240 */       _ent = entity_a;
/* 241 */       _ent.m_6021_(entity_a.m_20185_() + Math.min(0.5D, Math.abs(x_pos - entity_a.m_20185_())) * ((x_pos > entity_a.m_20185_()) ? true : -1), entity_a.m_20186_() + Math.min(0.5D, Math.abs(y_pos - entity_a.m_20186_())) * ((y_pos > entity_a.m_20186_()) ? true : -1), entity_a
/* 242 */           .m_20189_() + Math.min(0.5D, Math.abs(z_pos - entity_a.m_20189_())) * ((z_pos > entity_a.m_20189_()) ? true : -1));
/* 243 */       if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 244 */         _serverPlayer.f_8906_.m_9774_(entity_a.m_20185_() + Math.min(0.5D, Math.abs(x_pos - entity_a.m_20185_())) * ((x_pos > entity_a.m_20185_()) ? true : -1), entity_a
/* 245 */             .m_20186_() + Math.min(0.5D, Math.abs(y_pos - entity_a.m_20186_())) * ((y_pos > entity_a.m_20186_()) ? true : -1), entity_a.m_20189_() + Math.min(0.5D, Math.abs(z_pos - entity_a.m_20189_())) * ((z_pos > entity_a.m_20189_()) ? true : -1), _ent
/* 246 */             .m_146908_(), _ent.m_146909_()); }
/*     */       
/* 248 */       entity_a.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/* 249 */       if (!entity.m_6084_()) {
/*     */         
/* 251 */         _ent = entity_a;
/* 252 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 253 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 254 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s"); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DeadlySentencingProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */