/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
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
/*     */ 
/*     */ public class BeatSpecialGradeProcedure
/*     */ {
/*     */   public static void execute(Entity entity, Entity entityiterator) {
/*  23 */     if (entity == null || entityiterator == null)
/*     */       return; 
/*  25 */     Entity entity_a = null;
/*  26 */     entity_a = entityiterator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  36 */     if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade010Entity)
/*  37 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  38 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_2"));
/*  39 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  40 */         if (!_ap.m_8193_())
/*  41 */           for (String criteria : _ap.m_8219_()) {
/*  42 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  45 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade04Entity)
/*  46 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  47 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_3"));
/*  48 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  49 */         if (!_ap.m_8193_()) {
/*  50 */           for (String criteria : _ap.m_8219_()) {
/*  51 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */          }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*  72 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade011Entity)
/*  73 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  74 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_6"));
/*  75 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  76 */         if (!_ap.m_8193_())
/*  77 */           for (String criteria : _ap.m_8219_()) {
/*  78 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  81 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade02Entity)
/*  82 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  83 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_7"));
/*  84 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  85 */         if (!_ap.m_8193_()) {
/*  86 */           for (String criteria : _ap.m_8219_()) {
/*  87 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/*     */         
/*     */          }
/*     */ 
/*     */       
/*     */        }
/*     */     
/* 100 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade012Entity)
/* 101 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 102 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_9"));
/* 103 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 104 */         if (!_ap.m_8193_())
/* 105 */           for (String criteria : _ap.m_8219_()) {
/* 106 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 109 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade05Entity)
/* 110 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 111 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_10"));
/* 112 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 113 */         if (!_ap.m_8193_())
/* 114 */           for (String criteria : _ap.m_8219_()) {
/* 115 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 118 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade013Entity)
/* 119 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 120 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_11"));
/* 121 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 122 */         if (!_ap.m_8193_()) {
/* 123 */           for (String criteria : _ap.m_8219_()) {
/* 124 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/*     */          }
/*     */ 
/*     */       
/*     */        }
/*     */     
/* 136 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade06Entity)
/* 137 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 138 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_13"));
/* 139 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 140 */         if (!_ap.m_8193_()) {
/* 141 */           for (String criteria : _ap.m_8219_()) {
/* 142 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */         
/*     */         }
/*     */          }
/*     */ 
/*     */       
/*     */        }
/*     */     
/* 154 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade03Entity)
/* 155 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 156 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_15"));
/* 157 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 158 */         if (!_ap.m_8193_())
/* 159 */           for (String criteria : _ap.m_8219_()) {
/* 160 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 163 */     else if ((entity instanceof net.mcreator.jujutsucraft.entity.RikaEntity || entity instanceof net.mcreator.jujutsucraft.entity.Rika2Entity) && 
/* 164 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 165 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_cursed_spirit_grade_special_16"));
/* 166 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 167 */       if (!_ap.m_8193_())
/* 168 */         for (String criteria : _ap.m_8219_())
/* 169 */           _player.m_8960_().m_135988_(_adv, criteria);   }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BeatSpecialGradeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */