/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class IshigoriDomainExpansionProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  18 */     if (entity == null)
/*     */       return; 
/*  20 */     Entity entity_a = null;
/*  21 */     double num1 = 0.0D;
/*  22 */     double x_pos = 0.0D;
/*  23 */     double y_pos = 0.0D;
/*  24 */     double z_pos = 0.0D;
/*  25 */     double num2 = 0.0D;
/*  26 */     double dis = 0.0D;
/*  27 */     double x_center = 0.0D;
/*  28 */     double z_center = 0.0D;
/*  29 */     double y_center = 0.0D;
/*  30 */     dis = (JujutsucraftModVariables.MapVariables.get(world)).DomainExpansionRadius;
/*  31 */     x_center = entity.getPersistentData().m_128459_("x_pos_doma");
/*  32 */     y_center = entity.getPersistentData().m_128459_("y_pos_doma");
/*  33 */     z_center = entity.getPersistentData().m_128459_("z_pos_doma");
/*  34 */     entity.getPersistentData().m_128347_("select", 12.0D);
/*  35 */     DomainExpansionCreateBarrierProcedure.execute(world, x, y, z, entity);
/*  36 */     if (entity.getPersistentData().m_128459_("cnt1") == 34.0D) {
/*  37 */       if (entity.getPersistentData().m_128459_("NameRanged") == 0.0D) {
/*  38 */         entity.getPersistentData().m_128347_("NameRanged", Math.random());
/*     */       }
/*  40 */       for (int index0 = 0; index0 < 22; index0++) {
/*  41 */         num1 = Math.toRadians(Math.random() * 360.0D);
/*  42 */         for (int index1 = 0; index1 < 128; index1++) {
/*  43 */           num2 = (Math.random() * dis * 2.0D - dis) * 0.8D;
/*  44 */           if (Math.abs(num2) > dis * 0.5D) {
/*     */             break;
/*     */           }
/*     */         } 
/*  48 */         x_pos = x_center + Math.sin(num1) * num2;
/*  49 */         y_pos = y_center + 2.0D;
/*  50 */         z_pos = z_center + Math.cos(num1) * num2;
/*  51 */         for (int index2 = 0; index2 < 100; index2++) {
/*  52 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/*  53 */             y_pos++;
/*  54 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  55 */             y_pos--;
/*  56 */           } else if (!world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && world.m_8055_(BlockPos.m_274561_(x_pos, y_pos - 1.0D, z_pos)).m_60815_()) {
/*  57 */             y_pos++;
/*     */             break;
/*     */           } 
/*     */         } 
/*  61 */         y_pos--;
/*  62 */         if (Math.random() < 0.75D)
/*  63 */         { y_pos += Math.random();
/*  64 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  65 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_SAND_STONE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  66 */             if (entityinstance != null) {
/*  67 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */               
/*  69 */               Entity _ent = entityinstance;
/*  70 */               if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  71 */                 _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  72 */                       .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Invulnerable:1b}");
/*     */               }
/*     */ 
/*     */               
/*  76 */               _ent = entityinstance;
/*  77 */               _ent.m_146922_((float)(Math.random() * 360.0D));
/*  78 */               _ent.m_146926_(0.0F);
/*  79 */               _ent.m_5618_(_ent.m_146908_());
/*  80 */               _ent.m_5616_(_ent.m_146908_());
/*  81 */               _ent.f_19859_ = _ent.m_146908_();
/*  82 */               _ent.f_19860_ = _ent.m_146909_();
/*  83 */               if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  84 */                 _entity.f_20884_ = _entity.m_146908_();
/*  85 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/*  88 */               entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/*  89 */               entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/*  90 */               _serverLevel.m_7967_(entityinstance);
/*     */             }
/*     */              }
/*     */            }
/*  94 */         else if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/*  95 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.PALM_TREE.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/*  96 */           if (entityinstance != null) {
/*  97 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*     */             
/*  99 */             Entity _ent = entityinstance;
/* 100 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 101 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 102 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b,Invulnerable:1b}");
/*     */             }
/*     */ 
/*     */             
/* 106 */             _ent = entityinstance;
/* 107 */             _ent.m_146922_((float)(Math.random() * 360.0D));
/* 108 */             _ent.m_146926_(0.0F);
/* 109 */             _ent.m_5618_(_ent.m_146908_());
/* 110 */             _ent.m_5616_(_ent.m_146908_());
/* 111 */             _ent.f_19859_ = _ent.m_146908_();
/* 112 */             _ent.f_19860_ = _ent.m_146909_();
/* 113 */             if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 114 */               _entity.f_20884_ = _entity.m_146908_();
/* 115 */               _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */             
/* 118 */             entityinstance.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged"));
/* 119 */             entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 120 */             if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity33 = (LivingEntity)entityinstance; if (_livingEntity33.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 121 */                 _livingEntity33.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(0.3D);  }
/* 122 */              _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 128 */     PlayAnimationProcedure.execute(world, entity);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\IshigoriDomainExpansionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */