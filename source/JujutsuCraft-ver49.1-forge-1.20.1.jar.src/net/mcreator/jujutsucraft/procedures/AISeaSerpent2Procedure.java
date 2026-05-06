/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AISeaSerpent2Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  20 */     if (entity == null)
/*     */       return; 
/*  22 */     boolean logic_a = false;
/*  23 */     Entity entity_a = null;
/*  24 */     double z_pos = 0.0D;
/*  25 */     double y_pos = 0.0D;
/*  26 */     double x_pos = 0.0D;
/*  27 */     double z_pwoer = 0.0D;
/*  28 */     double y_power = 0.0D;
/*  29 */     double x_power = 0.0D;
/*  30 */     double dis = 0.0D;
/*  31 */     double z_power = 0.0D;
/*  32 */     double speed = 0.0D;
/*  33 */     double CNT6 = 0.0D;
/*  34 */     double strength = 0.0D;
/*  35 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  36 */     if (entity.getPersistentData().m_128459_("old_x") == 0.0D) {
/*  37 */       entity.getPersistentData().m_128347_("old_x", entity.m_20185_() + (entity.m_20154_()).f_82479_ * entity.m_20205_() * 0.25D);
/*  38 */       entity.getPersistentData().m_128347_("old_y", entity.m_20186_() + entity.m_20206_() * 0.5D + (entity.m_20154_()).f_82480_ * entity.m_20205_() * 0.25D);
/*  39 */       entity.getPersistentData().m_128347_("old_z", entity.m_20189_() + (entity.m_20154_()).f_82481_ * entity.m_20205_() * 0.25D);
/*     */     } 
/*  41 */     if (entity.m_6084_()) {
/*  42 */       if (entity.getPersistentData().m_128459_("cnt1") < 12.0D) {
/*  43 */         entity.getPersistentData().m_128347_("x_power", entity.getPersistentData().m_128459_("x_power") * 0.6D);
/*  44 */         entity.getPersistentData().m_128347_("y_power", entity.getPersistentData().m_128459_("y_power") * 0.6D);
/*  45 */         entity.getPersistentData().m_128347_("z_power", entity.getPersistentData().m_128459_("z_power") * 0.6D);
/*  46 */         x_power = entity.getPersistentData().m_128459_("x_power");
/*  47 */         y_power = entity.getPersistentData().m_128459_("y_power");
/*  48 */         z_pwoer = entity.getPersistentData().m_128459_("z_power");
/*  49 */         entity.getPersistentData().m_128347_("speed", Math.max(0.5D, entity.getPersistentData().m_128459_("speed")));
/*  50 */         if (entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentEntity) {
/*  51 */           entity.getPersistentData().m_128347_("cnt1", Math.max(entity.getPersistentData().m_128459_("cnt1"), 11.0D));
/*     */         }
/*     */       } else {
/*  54 */         if (entity.getPersistentData().m_128459_("cnt1") == 12.0D && 
/*  55 */           entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && 
/*  56 */           LogicOwnerExistProcedure.execute(world, entity)) {
/*  57 */           entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  58 */           if (entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  59 */             entity.getPersistentData().m_128347_("x_power", (entity_a.m_20154_()).f_82479_ * 3.0D);
/*  60 */             entity.getPersistentData().m_128347_("y_power", (entity_a.m_20154_()).f_82480_ * 3.0D);
/*  61 */             entity.getPersistentData().m_128347_("z_power", (entity_a.m_20154_()).f_82481_ * 3.0D);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*  66 */         if (entity.getPersistentData().m_128459_("cnt1") == 12.0D || entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentEntity) {
/*  67 */           if (entity.getPersistentData().m_128459_("cnt1") == 12.0D) {
/*  68 */             RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  69 */             if (world instanceof Level) { Level _level = (Level)world;
/*  70 */               if (!_level.m_5776_()) {
/*  71 */                 _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.fish.swim")), SoundSource.NEUTRAL, 1.0F, 1.5F);
/*     */               } else {
/*  73 */                 _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.fish.swim")), SoundSource.NEUTRAL, 1.0F, 1.5F, false);
/*     */               }  }
/*     */           
/*     */           } 
/*  77 */           x_power = entity.getPersistentData().m_128459_("x_power") * entity.getPersistentData().m_128459_("speed");
/*  78 */           y_power = entity.getPersistentData().m_128459_("y_power") * entity.getPersistentData().m_128459_("speed");
/*  79 */           z_pwoer = entity.getPersistentData().m_128459_("z_power") * entity.getPersistentData().m_128459_("speed");
/*  80 */           entity.getPersistentData().m_128347_("movement", 0.0D);
/*  81 */           entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*     */         } else {
/*  83 */           x_power = entity.m_20184_().m_7096_() + ((entity.m_20184_().m_7096_() > entity.getPersistentData().m_128459_("x_power") * entity.getPersistentData().m_128459_("speed")) ? -0.1D : 0.1D);
/*  84 */           y_power = entity.m_20184_().m_7098_() + ((entity.m_20184_().m_7098_() > entity.getPersistentData().m_128459_("y_power") * entity.getPersistentData().m_128459_("speed")) ? -0.1D : 0.1D);
/*  85 */           z_pwoer = entity.m_20184_().m_7094_() + ((entity.m_20184_().m_7094_() > entity.getPersistentData().m_128459_("z_power") * entity.getPersistentData().m_128459_("speed")) ? -0.1D : 0.1D);
/*  86 */           speed = x_power * x_power + y_power * y_power + z_power * z_power;
/*  87 */           if (speed < 1.5D * entity.getPersistentData().m_128459_("speed") * 1.5D * entity.getPersistentData().m_128459_("speed")) {
/*  88 */             speed = 1.5D * entity.getPersistentData().m_128459_("speed") / Math.max(Math.sqrt(speed), 0.01D);
/*  89 */             x_power *= speed;
/*  90 */             y_power *= speed;
/*  91 */             z_power *= speed;
/*     */           } 
/*     */         } 
/*     */       } 
/*  95 */       if (entity.getPersistentData().m_128459_("skill") > -999.0D) {
/*  96 */         entity.m_20256_(new Vec3(x_power, y_power, z_pwoer));
/*     */       }
/*  98 */       if (!entity.m_20160_() && 
/*  99 */         entity.getPersistentData().m_128459_("skill") > -999.0D) {
/* 100 */         y_power = entity.m_20185_() + (entity.m_20154_()).f_82479_ * entity.m_20205_() * 0.25D - entity.getPersistentData().m_128459_("old_x");
/* 101 */         y_power = entity.m_20186_() + entity.m_20206_() * 0.5D + (entity.m_20154_()).f_82480_ * entity.m_20205_() * 0.25D - entity.getPersistentData().m_128459_("old_y");
/* 102 */         z_power = entity.m_20189_() + (entity.m_20154_()).f_82481_ * entity.m_20205_() * 0.25D - entity.getPersistentData().m_128459_("old_z");
/* 103 */         dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 104 */         if (dis > 1.0D) {
/* 105 */           x_power /= dis;
/* 106 */           y_power /= dis;
/* 107 */           z_power /= dis;
/*     */         } 
/* 109 */         x_pos = entity.getPersistentData().m_128459_("old_x");
/* 110 */         y_pos = entity.getPersistentData().m_128459_("old_y");
/* 111 */         z_pos = entity.getPersistentData().m_128459_("old_z");
/* 112 */         for (int index0 = 0; index0 < (int)Math.max(dis, 1.0D); index0++) {
/* 113 */           if (entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity) {
/* 114 */             entity.getPersistentData().m_128347_("Damage", 12.0D * CNT6);
/* 115 */             entity.getPersistentData().m_128347_("knockback", 0.1D);
/*     */           } else {
/* 117 */             entity.getPersistentData().m_128347_("Damage", 14.0D * CNT6);
/* 118 */             entity.getPersistentData().m_128347_("x_knockback", entity.m_20184_().m_7096_() * 1.25D);
/* 119 */             entity.getPersistentData().m_128347_("y_knockback", entity.m_20184_().m_7098_() * 1.25D);
/* 120 */             entity.getPersistentData().m_128347_("z_knockback", entity.m_20184_().m_7094_() * 1.25D);
/* 121 */             entity.getPersistentData().m_128347_("knockback", 1.0D);
/*     */           } 
/* 123 */           entity.getPersistentData().m_128347_("Range", (2.0F + entity.m_20205_()));
/* 124 */           entity.getPersistentData().m_128347_("effect", 1.0D);
/* 125 */           entity.getPersistentData().m_128379_("swing", true);
/* 126 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 127 */           x_pos += x_power;
/* 128 */           y_pos += y_power;
/* 129 */           z_pos += z_power;
/*     */         } 
/* 131 */         x_pos = entity.m_20185_() + (entity.m_20154_()).f_82479_ * entity.m_20205_() * 0.25D;
/* 132 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D + (entity.m_20154_()).f_82480_ * entity.m_20205_() * 0.25D;
/* 133 */         z_pos = entity.m_20189_() + (entity.m_20154_()).f_82481_ * entity.m_20205_() * 0.25D;
/* 134 */         if (!(entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity)) {
/* 135 */           entity.getPersistentData().m_128347_("Range", (1.0F + entity.m_20205_()));
/* 136 */           entity.getPersistentData().m_128347_("effect", -1.0D);
/* 137 */           entity.getPersistentData().m_128347_("knockback", 1.0D);
/* 138 */           KnockbackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 139 */           if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_() && 
/* 140 */             entity.getPersistentData().m_128459_("cnt1") % 20.0D == 10.0D) {
/* 141 */             if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 142 */               _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/* 143 */              entity.getPersistentData().m_128347_("BlockRange", (1.0F * entity.m_20205_()));
/* 144 */             entity.getPersistentData().m_128347_("BlockDamage", entity.m_20205_() * 0.25D * CNT6);
/* 145 */             BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 152 */     if (entity.getPersistentData().m_128459_("cnt1") >= ((entity instanceof net.mcreator.jujutsucraft.entity.SeaSerpentMiniEntity) ? 40 : 80) && 
/* 153 */       !entity.m_9236_().m_5776_()) {
/* 154 */       entity.m_146870_();
/*     */     }
/* 156 */     entity.getPersistentData().m_128347_("old_x", entity.m_20185_() + (entity.m_20154_()).f_82479_ * entity.m_20205_() * 0.25D);
/* 157 */     entity.getPersistentData().m_128347_("old_y", entity.m_20186_() + entity.m_20206_() * 0.5D + (entity.m_20154_()).f_82480_ * entity.m_20205_() * 0.25D);
/* 158 */     entity.getPersistentData().m_128347_("old_z", entity.m_20189_() + (entity.m_20154_()).f_82481_ * entity.m_20205_() * 0.25D);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AISeaSerpent2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */