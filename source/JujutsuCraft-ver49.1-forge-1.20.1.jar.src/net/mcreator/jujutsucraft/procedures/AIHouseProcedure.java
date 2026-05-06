/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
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
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ public class AIHouseProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     boolean logic_a = false;
/*  24 */     Entity entity_a = null;
/*  25 */     double x_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double z_pos = 0.0D;
/*  28 */     double dis = 0.0D;
/*  29 */     double rad = 0.0D;
/*  30 */     double pitch = 0.0D;
/*  31 */     double num1 = 0.0D;
/*  32 */     double num2 = 0.0D;
/*  33 */     double CNT6 = 0.0D;
/*  34 */     double y_power = 0.0D;
/*  35 */     double z_power = 0.0D;
/*  36 */     double width = 0.0D;
/*  37 */     double x_power = 0.0D;
/*  38 */     double range = 0.0D;
/*  39 */     double height = 0.0D;
/*  40 */     CNT6 = 1.0D + entity.getPersistentData().m_128459_("cnt6") * 0.1D;
/*  41 */     range = ReturnEntitySizeProcedure.execute(entity);
/*  42 */     height = entity.m_20206_();
/*  43 */     width = entity.m_20205_();
/*  44 */     x_pos = entity.m_20185_();
/*  45 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/*  46 */     z_pos = entity.m_20189_();
/*  47 */     x_power = entity.m_20184_().m_7096_();
/*  48 */     y_power = entity.m_20184_().m_7098_();
/*  49 */     z_power = entity.m_20184_().m_7094_();
/*  50 */     dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/*  51 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  52 */     if (dis > 0.25D) {
/*  53 */       entity.getPersistentData().m_128347_("cnt4", 0.0D);
/*  54 */       entity.getPersistentData().m_128347_("cnt5", dis);
/*  55 */       if (dis != 0.0D) {
/*     */         
/*  57 */         entity.getPersistentData().m_128347_("Damage", 24.0D * CNT6 * Math.min(dis, 2.0D));
/*  58 */         entity.getPersistentData().m_128347_("Range", (4.0F + 1.0F * entity.m_20205_()));
/*  59 */         entity.getPersistentData().m_128347_("knockback", 0.25D * Math.min(dis, 2.0D));
/*  60 */         RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */         
/*  62 */         x_power /= dis;
/*  63 */         y_power /= dis;
/*  64 */         z_power /= dis;
/*  65 */         x_pos = entity.m_20185_();
/*  66 */         y_pos = entity.m_20186_();
/*  67 */         z_pos = entity.m_20189_();
/*  68 */         for (int index0 = 0; index0 < (int)(dis + 1.0D); index0++) {
/*  69 */           x_pos += x_power;
/*  70 */           y_pos += y_power;
/*  71 */           z_pos += z_power;
/*  72 */           if (InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos, height, width)) {
/*  73 */             for (int index1 = 0; index1 < 6; index1++) {
/*  74 */               entity.getPersistentData().m_128347_("BlockDamage", 100.0D);
/*  75 */               entity.getPersistentData().m_128347_("BlockRange", 4.0D + 0.5D * entity.m_20205_());
/*  76 */               entity.getPersistentData().m_128379_("noParticle", true);
/*  77 */               entity.getPersistentData().m_128379_("ExtinctionBlock", true);
/*  78 */               BlockDestroyAllDirectionProcedure.execute(world, x_pos + x_power, y_pos + y_power, z_pos + z_power, entity);
/*  79 */               if (!InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos, height, width)) {
/*     */                 break;
/*     */               }
/*     */             } 
/*  83 */             if (InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos, height, width)) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*  88 */         if (InsideSolidCalculateProcedure.execute(world, x_pos, y_pos, z_pos, height, width)) {
/*  89 */           dis = 0.0D;
/*     */           
/*  91 */           Entity _ent = entity;
/*  92 */           _ent.m_6021_(x_pos, y_pos, z_pos);
/*  93 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  94 */             _serverPlayer.f_8906_.m_9774_(x_pos, y_pos, z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*     */         
/*     */         } 
/*     */       } 
/*     */     } 
/*  99 */     if (dis < 0.25D && (entity.getPersistentData().m_128459_("cnt4") > 0.0D || entity.getPersistentData().m_128459_("cnt5") > 0.0D)) {
/* 100 */       entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/* 101 */       entity.getPersistentData().m_128347_("cnt5", 0.0D);
/* 102 */       if (entity.getPersistentData().m_128459_("cnt4") <= Math.max(range * 4.0D, 1.0D)) {
/* 103 */         if (world instanceof Level) { Level _level = (Level)world;
/* 104 */           if (!_level.m_5776_()) {
/* 105 */             _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, (float)(range * 2.0D), 0.5F);
/*     */           } else {
/* 107 */             _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.generic.explode")), SoundSource.NEUTRAL, (float)(range * 2.0D), 0.5F, false);
/*     */           }  }
/*     */         
/* 110 */         if (entity.getPersistentData().m_128459_("cnt4") == 1.0D) {
/* 111 */           entity.getPersistentData().m_128347_("BlockRange", 4.0D + 0.75D * entity.m_20205_());
/* 112 */           entity.getPersistentData().m_128347_("BlockDamage", 1.0D);
/* 113 */           entity.getPersistentData().m_128379_("noParticle", true);
/* 114 */           BlockDestroyAllDirectionProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */         } 
/* 116 */         if (entity.getPersistentData().m_128459_("cnt4") % 5.0D == 1.0D) {
/* 117 */           entity.getPersistentData().m_128347_("Damage", 30.0D * CNT6);
/* 118 */           entity.getPersistentData().m_128347_("Range", 4.0D + 1.25D * entity.m_20205_());
/* 119 */           entity.getPersistentData().m_128347_("knockback", 2.5D);
/* 120 */           RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 121 */           entity.getPersistentData().m_128347_("Range", 4.0D + 1.25D * entity.m_20205_());
/* 122 */           entity.getPersistentData().m_128347_("knockback", 1.25D);
/* 123 */           KnockbackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/*     */         } 
/*     */       } 
/* 126 */       if (entity.getPersistentData().m_128459_("cnt4") < Math.max(range * 6.0D, 1.0D)) {
/* 127 */         ParticleGeneratorCircleProcedure.execute(world, 4.0D * range, 90.0D, 0.0D * range, 4.0D * range, 2.0D, x_pos, x_pos, entity.m_20186_(), entity.m_20186_() + range * 1.0D * Math.random(), 0.0D, z_pos, z_pos, "jujutsucraft:particle_big_smoke");
/*     */       }
/*     */     } 
/* 130 */     if ((entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D || !entity.m_6084_()) && (
/* 131 */       entity.getPersistentData().m_128459_("cnt4") > range * 6.0D + 20.0D || !entity.m_6084_())) {
/* 132 */       if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 133 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "particle jujutsucraft:particle_big_smoke ~ ~ ~ " + range * 2.0D + " " + range * 2.0D + " " + range * 2.0D + " 2 " + 
/* 134 */             Math.round(25.0D * range) + " force"); }
/* 135 */        if (!entity.m_9236_().m_5776_())
/* 136 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHouseProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */