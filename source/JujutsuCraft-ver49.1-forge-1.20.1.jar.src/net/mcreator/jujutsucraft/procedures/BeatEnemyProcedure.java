/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity;
/*     */ import net.minecraft.advancements.Advancement;
/*     */ import net.minecraft.advancements.AdvancementProgress;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BeatEnemyProcedure
/*     */ {
/*     */   public static void execute(Entity entity, Entity entityiterator) {
/*  23 */     if (entity == null || entityiterator == null)
/*     */       return; 
/*  25 */     Entity entity_a = null;
/*  26 */     entity_a = entityiterator;
/*  27 */     if (entity instanceof net.mcreator.jujutsucraft.entity.HanamiEntity)
/*  28 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  29 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hanami"));
/*  30 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  31 */         if (!_ap.m_8193_())
/*  32 */           for (String criteria : _ap.m_8219_()) {
/*  33 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  36 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.DagonEntity)
/*  37 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  38 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_dagon"));
/*  39 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  40 */         if (!_ap.m_8193_())
/*  41 */           for (String criteria : _ap.m_8219_()) {
/*  42 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  45 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.JogoEntity)
/*  46 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  47 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_jogo"));
/*  48 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  49 */         if (!_ap.m_8193_())
/*  50 */           for (String criteria : _ap.m_8219_()) {
/*  51 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  54 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.MahitoEntity)
/*  55 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  56 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_mahito"));
/*  57 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  58 */         if (!_ap.m_8193_())
/*  59 */           for (String criteria : _ap.m_8219_()) {
/*  60 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  63 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.KenjakuEntity && 
/*  64 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  65 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_kenjaku"));
/*  66 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  67 */       if (!_ap.m_8193_()) {
/*  68 */         for (String criteria : _ap.m_8219_()) {
/*  69 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/*  73 */     if (entity instanceof net.mcreator.jujutsucraft.entity.RozetsuEntity && 
/*  74 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  75 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_rozetsu"));
/*  76 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  77 */       if (!_ap.m_8193_()) {
/*  78 */         for (String criteria : _ap.m_8219_()) {
/*  79 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/*  83 */     if (entity instanceof net.mcreator.jujutsucraft.entity.UraumeEntity)
/*  84 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  85 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_uraume"));
/*  86 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  87 */         if (!_ap.m_8193_())
/*  88 */           for (String criteria : _ap.m_8219_()) {
/*  89 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  92 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity)
/*  93 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  94 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_sukuna"));
/*  95 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  96 */         if (!_ap.m_8193_())
/*  97 */           for (String criteria : _ap.m_8219_()) {
/*  98 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 101 */     else if (entity instanceof SukunaFushiguroEntity)
/* 102 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 103 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_sukuna_2"));
/* 104 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 105 */         if (!_ap.m_8193_())
/* 106 */           for (String criteria : _ap.m_8219_()) {
/* 107 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 110 */       if (entity instanceof SukunaFushiguroEntity) { SukunaFushiguroEntity _datEntL18 = (SukunaFushiguroEntity)entity; if (((Boolean)_datEntL18.m_20088_().m_135370_(SukunaFushiguroEntity.DATA_perfect_mode)).booleanValue() && 
/* 111 */           entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 112 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_sukuna_3"));
/* 113 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 114 */           if (!_ap.m_8193_())
/* 115 */             for (String criteria : _ap.m_8219_()) {
/* 116 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/*     */        }
/* 120 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity && 
/* 121 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 122 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_sukuna_3"));
/* 123 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 124 */       if (!_ap.m_8193_()) {
/* 125 */         for (String criteria : _ap.m_8219_()) {
/* 126 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 130 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninNaoyaCursedSpiritEntity && 
/* 131 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 132 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_naoya_zenin_cursed_spirit"));
/* 133 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 134 */       if (!_ap.m_8193_()) {
/* 135 */         for (String criteria : _ap.m_8219_()) {
/* 136 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 140 */     BeatSpecialGradeProcedure.execute(entity, entityiterator);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BeatEnemyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */