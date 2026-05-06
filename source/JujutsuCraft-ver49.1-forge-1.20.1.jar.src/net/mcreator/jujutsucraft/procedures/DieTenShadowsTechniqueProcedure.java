/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.advancements.Advancement;
/*     */ import net.minecraft.advancements.AdvancementProgress;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DieTenShadowsTechniqueProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  20 */     if (entity == null)
/*     */       return; 
/*  22 */     double NUM1 = 0.0D;
/*  23 */     double NUM2 = 0.0D;
/*  24 */     double NUM_RabbitEscape = 0.0D;
/*  25 */     Entity entity_a = null;
/*  26 */     if (!entity.getPersistentData().m_128471_("domain_entity") && 
/*  27 */       LogicOwnerExistProcedure.execute(world, entity)) {
/*  28 */       entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  29 */       if ((entity.getPersistentData().m_128459_("friend_num") != 0.0D && entity.getPersistentData().m_128459_("friend_num") == entity_a.getPersistentData().m_128459_("friend_num")) || (entity
/*  30 */         .getPersistentData().m_128459_("friend_num2") != 0.0D && entity.getPersistentData().m_128459_("friend_num2") == entity_a.getPersistentData().m_128459_("friend_num"))) {
/*  31 */         NUM1 = ReturnTenShadowsNumProcedure.execute(entity);
/*  32 */         if (entity.getPersistentData().m_128471_("Ambush")) {
/*  33 */           NUM2 = -2.0D;
/*  34 */           if (entity instanceof net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity && 
/*  35 */             entity_a instanceof SukunaFushiguroEntity && 
/*  36 */             entity_a instanceof SukunaFushiguroEntity) { SukunaFushiguroEntity _datEntSetL = (SukunaFushiguroEntity)entity_a;
/*  37 */             _datEntSetL.m_20088_().m_135381_(SukunaFushiguroEntity.DATA_world_cut, Boolean.valueOf(true)); }
/*     */ 
/*     */         
/*     */         }
/*  41 */         else if (entity.getPersistentData().m_128471_("failed_adjustment")) {
/*  42 */           NUM2 = 0.0D;
/*  43 */         } else if (entity.getPersistentData().m_128471_("Despawn")) {
/*  44 */           if (entity_a instanceof net.minecraft.world.entity.player.Player) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  49 */             LivingEntity livingEntity1 = (LivingEntity)entity, _livEnt = (LivingEntity)entity; double _setval = ((JujutsucraftModVariables.PlayerVariables)GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID")).getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCursePowerChange + entity.getPersistentData().m_128459_("BaseCursePower") * 0.5D * (((entity instanceof LivingEntity) ? livingEntity1.m_21223_() : -1.0F) / Math.max((entity instanceof LivingEntity) ? _livEnt.m_21233_() : -1.0F, 1.0F));
/*  50 */             GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID")).getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */                   capability.PlayerCursePowerChange = _setval;
/*     */                   
/*     */                   capability.syncPlayerVariables(GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID")));
/*     */                 });
/*     */           } 
/*  56 */           NUM2 = entity.getPersistentData().m_128459_("Ambush_Number");
/*  57 */           if (entity instanceof net.mcreator.jujutsucraft.entity.DivineDogTotalityEntity) {
/*  58 */             if (entity_a.getPersistentData().m_128459_("TenShadowsTechnique1") > -2.0D) {
/*  59 */               entity_a.getPersistentData().m_128347_("TenShadowsTechnique1", 1.0D);
/*     */             }
/*  61 */             if (entity_a.getPersistentData().m_128459_("TenShadowsTechnique2") > -2.0D) {
/*  62 */               entity_a.getPersistentData().m_128347_("TenShadowsTechnique2", 1.0D);
/*     */             }
/*     */           } 
/*  65 */           if (entity instanceof net.mcreator.jujutsucraft.entity.MergedBeastAgitoEntity && 
/*  66 */             entity_a.getPersistentData().m_128459_("TenShadowsTechnique4") > -2.0D) {
/*  67 */             entity_a.getPersistentData().m_128347_("TenShadowsTechnique4", 1.0D);
/*     */           }
/*     */         } else {
/*     */           
/*  71 */           NUM2 = 1.0D;
/*  72 */           if (NUM1 == 4.0D)
/*  73 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  74 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_nue"));
/*  75 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  76 */               if (!_ap.m_8193_())
/*  77 */                 for (String criteria : _ap.m_8219_()) {
/*  78 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/*  81 */           else if (NUM1 == 5.0D)
/*  82 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  83 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_great_serpent"));
/*  84 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  85 */               if (!_ap.m_8193_())
/*  86 */                 for (String criteria : _ap.m_8219_()) {
/*  87 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/*  90 */           else if (NUM1 == 6.0D)
/*  91 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  92 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_toad"));
/*  93 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  94 */               if (!_ap.m_8193_())
/*  95 */                 for (String criteria : _ap.m_8219_()) {
/*  96 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/*  99 */           else if (NUM1 == 7.0D)
/* 100 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 101 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_max_elephant"));
/* 102 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 103 */               if (!_ap.m_8193_())
/* 104 */                 for (String criteria : _ap.m_8219_()) {
/* 105 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/* 108 */           else if (NUM1 == 8.0D && 
/* 109 */             entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 110 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_rabbit_escape"));
/* 111 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 112 */             if (!_ap.m_8193_()) {
/* 113 */               for (String criteria : _ap.m_8219_()) {
/* 114 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }
/*     */             } }
/*     */           
/* 118 */           if (NUM1 == 9.0D)
/* 119 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 120 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_round_deer"));
/* 121 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 122 */               if (!_ap.m_8193_())
/* 123 */                 for (String criteria : _ap.m_8219_()) {
/* 124 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/* 127 */           else if (NUM1 == 10.0D)
/* 128 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 129 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_piercing_ox"));
/* 130 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 131 */               if (!_ap.m_8193_())
/* 132 */                 for (String criteria : _ap.m_8219_()) {
/* 133 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/* 136 */           else if (NUM1 == 11.0D)
/* 137 */           { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 138 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_tiger_funeral"));
/* 139 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 140 */               if (!_ap.m_8193_())
/* 141 */                 for (String criteria : _ap.m_8219_()) {
/* 142 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */              }
/* 145 */           else if (NUM1 == 14.0D && 
/* 146 */             entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 147 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_mahoraga"));
/* 148 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 149 */             if (!_ap.m_8193_()) {
/* 150 */               for (String criteria : _ap.m_8219_()) {
/* 151 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }
/*     */             } }
/*     */         
/*     */         } 
/*     */         
/* 157 */         entity_a.getPersistentData().m_128347_("TenShadowsTechnique" + Math.round(NUM1), Math.round(NUM2));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DieTenShadowsTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */