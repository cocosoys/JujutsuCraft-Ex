/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.level.block.Blocks;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class AICoffinProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     double y_pos = 0.0D;
/*  24 */     boolean successed = false;
/*  25 */     boolean flag_kill = false;
/*  26 */     Entity entity_target = null;
/*  27 */     Entity entity_stone = null;
/*  28 */     Entity entity_owner = null;
/*  29 */     entity_owner = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  30 */     entity_target = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("TARGET"));
/*  31 */     if (entity.m_6084_()) {
/*  32 */       successed = false;
/*  33 */       entity.getPersistentData().m_128347_("cnt_life", entity.getPersistentData().m_128459_("cnt_life") + 1.0D);
/*  34 */       if (entity.getPersistentData().m_128459_("cnt_life") == 15.0D && 
/*  35 */         entity_owner instanceof LivingEntity) {
/*  36 */         entity_owner.getPersistentData().m_128379_("StartDomainAttack", true);
/*     */       }
/*     */       
/*  39 */       if (entity_target instanceof LivingEntity) {
/*  40 */         if (entity_target.m_6084_()) {
/*  41 */           entity_target.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */           
/*  43 */           Entity _ent = entity_target;
/*  44 */           _ent.m_6021_(entity.m_20185_(), entity.m_20186_() + 0.25D, entity.m_20189_());
/*  45 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  46 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() + 0.25D, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*  48 */           if (entity_target instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_target; if (!_entity.m_9236_().m_5776_())
/*  49 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 2, 9, false, false));  }
/*  50 */            if (entity_target instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity_target; if (!_entity.m_9236_().m_5776_())
/*  51 */               _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.SCALE_CHANGE.get(), 2, 0, false, false));  }
/*  52 */            y_pos = entity.m_20186_();
/*  53 */           for (int index0 = 0; index0 < (int)entity.m_20206_(); index0++) {
/*  54 */             if (!world.m_46859_(BlockPos.m_274561_(entity.m_20185_(), y_pos, entity.m_20189_()))) {
/*  55 */               successed = true;
/*     */               break;
/*     */             } 
/*  58 */             y_pos++;
/*     */           } 
/*  60 */           if (successed) {
/*  61 */             entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*  62 */             entity.getPersistentData().m_128347_("death_count1", entity.getPersistentData().m_128459_("death_count1") + 1.0D);
/*  63 */             if (entity.getPersistentData().m_128459_("death_count1") > 0.0D) {
/*  64 */               entity.getPersistentData().m_128347_("death_count1", -20.0D);
/*  65 */               entity.getPersistentData().m_128347_("death_count2", entity.getPersistentData().m_128459_("death_count2") + 1.0D);
/*  66 */               for (int index1 = 0; index1 < 2; index1++) {
/*     */                 
/*  68 */                 Entity entity1 = entity_target;
/*  69 */                 if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  70 */                   entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/*  71 */                         (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "playsound ui.button.click master @s");
/*     */                 }
/*     */               } 
/*     */               
/*  75 */               if (entity.getPersistentData().m_128459_("death_count2") <= 3.0D) {
/*     */                 
/*  77 */                 Entity entity1 = entity_target;
/*  78 */                 if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  79 */                   entity1.m_20194_().m_129892_()
/*  80 */                     .m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1
/*  81 */                         .m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "title @s title {\"text\":\"\\uE11" + 
/*  82 */                       Math.round(4.0D - entity.getPersistentData().m_128459_("death_count2")) + "\"}");
/*     */                 }
/*     */               }
/*     */               else {
/*     */                 
/*  87 */                 Entity entity1 = entity_target;
/*  88 */                 if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  89 */                   entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/*  90 */                         (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "title @s title {\"text\":\"\"}");
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/*  95 */                 entity1 = entity_target;
/*  96 */                 if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  97 */                   entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/*  98 */                         (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "kill @s");
/*     */                 }
/*     */                 
/* 101 */                 if (!entity.m_9236_().m_5776_())
/* 102 */                   entity.m_146870_(); 
/* 103 */                 flag_kill = true;
/*     */               } 
/*     */             } 
/*     */           } else {
/* 107 */             entity.getPersistentData().m_128347_("death_count1", 0.0D);
/* 108 */             entity.getPersistentData().m_128347_("death_count2", 0.0D);
/*     */           } 
/*     */         } else {
/* 111 */           if (!entity.m_9236_().m_5776_())
/* 112 */             entity.m_146870_(); 
/* 113 */           flag_kill = true;
/*     */         } 
/*     */       } else {
/* 116 */         entity.getPersistentData().m_128347_("death_count1", 0.0D);
/* 117 */         entity.getPersistentData().m_128347_("death_count2", 0.0D);
/*     */       } 
/*     */     } 
/* 120 */     if (!entity.m_6084_() || flag_kill) {
/* 121 */       entity_stone = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("CONNECT_UUID"));
/* 122 */       for (int index2 = 0; index2 < 100; index2++) {
/* 123 */         y_pos = entity.m_20186_();
/* 124 */         successed = true;
/* 125 */         for (int index3 = 0; index3 < (int)entity.m_20206_(); index3++) {
/* 126 */           if (!world.m_46859_(BlockPos.m_274561_(entity.m_20185_(), y_pos, entity.m_20189_()))) {
/* 127 */             successed = false;
/*     */             break;
/*     */           } 
/* 130 */           y_pos++;
/*     */         } 
/* 132 */         if (successed) {
/*     */           break;
/*     */         }
/*     */         
/* 136 */         Entity _ent = entity;
/* 137 */         _ent.m_6021_(entity.m_20185_(), entity.m_20186_() + 1.0D, entity.m_20189_());
/* 138 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 139 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_() + 1.0D, entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */       
/*     */       } 
/* 142 */       if (entity_target instanceof LivingEntity) {
/* 143 */         entity_target.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */         
/* 145 */         Entity _ent = entity_target;
/* 146 */         _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
/* 147 */         if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 148 */           _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */ 
/*     */         
/* 151 */         _ent = entity_target;
/* 152 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 153 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 154 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "title @s title {\"text\":\"\"}");
/*     */         }
/*     */       } 
/*     */       
/* 158 */       if (entity_stone instanceof LivingEntity) {
/* 159 */         if (flag_kill) {
/* 160 */           if (!entity_stone.m_9236_().m_5776_()) {
/* 161 */             entity_stone.m_146870_();
/*     */           }
/*     */         } else {
/* 164 */           Entity _ent = entity_stone;
/* 165 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 166 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 167 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 172 */       if (!flag_kill) {
/* 173 */         y_pos = entity.m_20186_();
/* 174 */         for (int index4 = 0; index4 < (int)entity.m_20206_(); index4++) {
/* 175 */           world.m_46796_(2001, BlockPos.m_274561_(entity.m_20185_(), y_pos, entity.m_20189_()), Block.m_49956_(Blocks.f_50045_.m_49966_()));
/* 176 */           y_pos++;
/*     */         } 
/*     */       } 
/* 179 */       if (!entity.m_9236_().m_5776_())
/* 180 */         entity.m_146870_(); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICoffinProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */