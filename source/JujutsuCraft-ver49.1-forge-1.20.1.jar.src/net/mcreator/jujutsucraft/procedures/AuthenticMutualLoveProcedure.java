/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.entity.EntityItemEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class AuthenticMutualLoveProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  23 */     if (entity == null)
/*     */       return; 
/*  25 */     double x_center = 0.0D;
/*  26 */     double z_center = 0.0D;
/*  27 */     double num1 = 0.0D;
/*  28 */     double x_pos = 0.0D;
/*  29 */     double y_center = 0.0D;
/*  30 */     double y_pos = 0.0D;
/*  31 */     double z_pos = 0.0D;
/*  32 */     double pitch = 0.0D;
/*  33 */     double yaw = 0.0D;
/*  34 */     double dis = 0.0D;
/*  35 */     double num2 = 0.0D;
/*  36 */     entity.getPersistentData().m_128347_("select", 5.0D);
/*  37 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  38 */     if (entity.getPersistentData().m_128459_("cnt1") > 0.0D && 
/*  39 */       entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  40 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  41 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */       }
/*  43 */       dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  44 */       yaw = 0.0D;
/*  45 */       x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/*  46 */       y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/*  47 */       z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/*  48 */       y_pos = y_center + 2.0D;
/*  49 */       for (int index0 = 0; index0 < 8; index0++) {
/*  50 */         x_pos = x_center + Math.cos(Math.toRadians(yaw)) * (dis - 4.5D);
/*  51 */         z_pos = z_center + Math.sin(Math.toRadians(yaw)) * (dis - 4.5D);
/*  52 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  53 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_AWAJI_KNOT.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  54 */           if (entityinstance != null) {
/*  55 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/*  57 */             Entity _ent = entityinstance;
/*  58 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  59 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  60 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/*  64 */             _ent = entityinstance;
/*  65 */             _ent.m_146922_((float)(yaw + ((num1 % 2.0D == 1.0D) ? 90 : -90)));
/*  66 */             _ent.m_146926_(0.0F);
/*  67 */             _ent.m_5618_(_ent.m_146908_());
/*  68 */             _ent.m_5616_(_ent.m_146908_());
/*  69 */             _ent.f_19859_ = _ent.m_146908_();
/*  70 */             _ent.f_19860_ = _ent.m_146909_();
/*  71 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  72 */               _entity.f_20884_ = _entity.m_146908_();
/*  73 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/*  76 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/*  77 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*     */             
/*  79 */             _ent = entityinstance;
/*  80 */             _ent.m_6021_(x_pos, y_pos, z_pos);
/*  81 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  82 */               _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/*  84 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */         
/*  87 */         yaw += 45.0D;
/*  88 */         num1++;
/*     */       } 
/*  90 */       for (int index1 = 0; index1 < 12; index1++) {
/*  91 */         num1 = Math.toRadians(Math.random() * 720.0D);
/*  92 */         for (int index2 = 0; index2 < 32; index2++) {
/*  93 */           num2 = Math.random();
/*  94 */           if (num2 > 0.45D && num2 < 0.9D) {
/*  95 */             num2 *= dis - 3.0D;
/*     */             break;
/*     */           } 
/*     */         } 
/*  99 */         x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + Math.sin(num1) * num2;
/* 100 */         y_pos = entity.getPersistentData().m_128459_("y_pos_doma") - Math.random() + 1.0D;
/* 101 */         z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + Math.cos(num1) * num2;
/* 102 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 103 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.GRAVESTONE_4.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 104 */           if (entityinstance != null) {
/* 105 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/* 107 */             Entity _ent = entityinstance;
/* 108 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 109 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 110 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/* 114 */             _ent = entityinstance;
/* 115 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/* 116 */             _ent.m_146926_((float)((Math.random() - 0.5D) * 70.0D));
/* 117 */             _ent.m_5618_(_ent.m_146908_());
/* 118 */             _ent.m_5616_(_ent.m_146908_());
/* 119 */             _ent.f_19859_ = _ent.m_146908_();
/* 120 */             _ent.f_19860_ = _ent.m_146909_();
/* 121 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 122 */               _entity.f_20884_ = _entity.m_146908_();
/* 123 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 126 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 127 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 128 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */       
/*     */       } 
/* 132 */       for (int index3 = 0; index3 < 20; index3++) {
/* 133 */         num1 = Math.toRadians(Math.random() * 720.0D);
/* 134 */         for (int index4 = 0; index4 < 32; index4++) {
/* 135 */           num2 = Math.random();
/* 136 */           if (num2 < 0.9D) {
/* 137 */             num2 *= dis - 3.0D;
/*     */             break;
/*     */           } 
/*     */         } 
/* 141 */         pitch = (Math.random() - 0.5D) * 30.0D;
/* 142 */         x_pos = entity.getPersistentData().m_128459_("x_pos_doma") + Math.sin(num1) * num2;
/* 143 */         y_pos = entity.getPersistentData().m_128459_("y_pos_doma") - 0.0D + Math.sin(Math.toRadians(Math.abs(pitch * 3.0D)));
/* 144 */         z_pos = entity.getPersistentData().m_128459_("z_pos_doma") + Math.cos(num1) * num2;
/* 145 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 146 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_ITEM.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 147 */           if (entityinstance != null) {
/* 148 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/* 150 */             Entity _ent = entityinstance;
/* 151 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 152 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 153 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/* 157 */             _ent = entityinstance;
/* 158 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/* 159 */             _ent.m_146926_((float)pitch);
/* 160 */             _ent.m_5618_(_ent.m_146908_());
/* 161 */             _ent.m_5616_(_ent.m_146908_());
/* 162 */             _ent.f_19859_ = _ent.m_146908_();
/* 163 */             _ent.f_19860_ = _ent.m_146909_();
/* 164 */             if (_ent instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)_ent;
/* 165 */               livingEntity.f_20884_ = livingEntity.m_146908_();
/* 166 */               livingEntity.f_20886_ = livingEntity.m_146908_(); }
/*     */ 
/*     */             
/* 169 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 170 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 171 */             if (entityinstance instanceof EntityItemEntity) { EntityItemEntity _datEntSetL = (EntityItemEntity)entityinstance;
/* 172 */               _datEntSetL.m_20088_().m_135381_(EntityItemEntity.DATA_domain_decoration, Boolean.valueOf(true)); }
/*     */             
/* 174 */             Entity _entity = entityinstance;
/* 175 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 176 */               (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.SWORD_OKKOTSU_YUTA.get()));
/* 177 */               _player.m_150109_().m_6596_(); }
/* 178 */             else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 179 */               _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.SWORD_OKKOTSU_YUTA.get())); }
/*     */ 
/*     */             
/* 182 */             _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 188 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AuthenticMutualLoveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */