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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BeatOtherProcedure
/*     */ {
/*     */   public static void execute(Entity entity, Entity entityiterator) {
/*  41 */     if (entity == null || entityiterator == null)
/*     */       return; 
/*  43 */     Entity entity_a = null;
/*  44 */     entity_a = entityiterator;
/*  45 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ChosoEntity)
/*  46 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  47 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_choso"));
/*  48 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  49 */         if (!_ap.m_8193_())
/*  50 */           for (String criteria : _ap.m_8219_()) {
/*  51 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  54 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.EsoEntity)
/*  55 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  56 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_eso"));
/*  57 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  58 */         if (!_ap.m_8193_())
/*  59 */           for (String criteria : _ap.m_8219_()) {
/*  60 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  63 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.KechizuEntity && 
/*  64 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  65 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_kechizu"));
/*  66 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  67 */       if (!_ap.m_8193_()) {
/*  68 */         for (String criteria : _ap.m_8219_()) {
/*  69 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/*  73 */     if (entity instanceof net.mcreator.jujutsucraft.entity.MimikoEntity || entity instanceof net.mcreator.jujutsucraft.entity.NanakoEntity)
/*  74 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  75 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_mimiko_nanako"));
/*  76 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  77 */         if (!_ap.m_8193_())
/*  78 */           for (String criteria : _ap.m_8219_()) {
/*  79 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  82 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.NegiToshihisaEntity)
/*  83 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  84 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_toshihisa_negi"));
/*  85 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  86 */         if (!_ap.m_8193_())
/*  87 */           for (String criteria : _ap.m_8219_()) {
/*  88 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/*  91 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.LarueEntity)
/*  92 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  93 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_larue"));
/*  94 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  95 */         if (!_ap.m_8193_())
/*  96 */           for (String criteria : _ap.m_8219_()) {
/*  97 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 100 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.MiguelEntity)
/* 101 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 102 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_miguel_1"));
/* 103 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 104 */         if (!_ap.m_8193_())
/* 105 */           for (String criteria : _ap.m_8219_()) {
/* 106 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 109 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.MiguelDancerEntity && 
/* 110 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 111 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_miguel_2"));
/* 112 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 113 */       if (!_ap.m_8193_()) {
/* 114 */         for (String criteria : _ap.m_8219_()) {
/* 115 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 119 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ShigemoHarutaEntity)
/* 120 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 121 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_haruta_shigemo"));
/* 122 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 123 */         if (!_ap.m_8193_())
/* 124 */           for (String criteria : _ap.m_8219_()) {
/* 125 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 128 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.KumiyaJuzoEntity)
/* 129 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 130 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_juzo_kumiya"));
/* 131 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 132 */         if (!_ap.m_8193_())
/* 133 */           for (String criteria : _ap.m_8219_()) {
/* 134 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 137 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.OgamiEntity)
/* 138 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 139 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_ogami"));
/* 140 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 141 */         if (!_ap.m_8193_())
/* 142 */           for (String criteria : _ap.m_8219_()) {
/* 143 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 146 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.AwasakaJiroEntity && 
/* 147 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 148 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_jiro_awasaka"));
/* 149 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 150 */       if (!_ap.m_8193_()) {
/* 151 */         for (String criteria : _ap.m_8219_()) {
/* 152 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 156 */     if (entity instanceof net.mcreator.jujutsucraft.entity.TakabaFumihikoEntity)
/* 157 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 158 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_fumihiko_takaba"));
/* 159 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 160 */         if (!_ap.m_8193_())
/* 161 */           for (String criteria : _ap.m_8219_()) {
/* 162 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 165 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.KurusuHanaEntity)
/* 166 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 167 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hana_kurusu"));
/* 168 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 169 */         if (!_ap.m_8193_())
/* 170 */           for (String criteria : _ap.m_8219_()) {
/* 171 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 174 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.HazenokiEntity)
/* 175 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 176 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_iori_hazenoki"));
/* 177 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 178 */         if (!_ap.m_8193_())
/* 179 */           for (String criteria : _ap.m_8219_()) {
/* 180 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 183 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.ReggieStarEntity)
/* 184 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 185 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_reggie_star"));
/* 186 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 187 */         if (!_ap.m_8193_())
/* 188 */           for (String criteria : _ap.m_8219_()) {
/* 189 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 192 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.DaidoHaganeEntity)
/* 193 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 194 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hagane_daido"));
/* 195 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 196 */         if (!_ap.m_8193_())
/* 197 */           for (String criteria : _ap.m_8219_()) {
/* 198 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 201 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.MiyoRokujushiEntity && 
/* 202 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 203 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_rokujushi_miyo"));
/* 204 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 205 */       if (!_ap.m_8193_()) {
/* 206 */         for (String criteria : _ap.m_8219_()) {
/* 207 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 211 */     if (entity instanceof net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity)
/* 212 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 213 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hiromi_higuruma"));
/* 214 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 215 */         if (!_ap.m_8193_())
/* 216 */           for (String criteria : _ap.m_8219_()) {
/* 217 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 220 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.DhruvLakdawallaEntity)
/* 221 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 222 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_dhruv_lakdawalla"));
/* 223 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 224 */         if (!_ap.m_8193_())
/* 225 */           for (String criteria : _ap.m_8219_()) {
/* 226 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 229 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.UroTakakoEntity)
/* 230 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 231 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_takako_uro"));
/* 232 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 233 */         if (!_ap.m_8193_())
/* 234 */           for (String criteria : _ap.m_8219_()) {
/* 235 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 238 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.IshigoriRyuEntity)
/* 239 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 240 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_ryu_ishigori"));
/* 241 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 242 */         if (!_ap.m_8193_())
/* 243 */           for (String criteria : _ap.m_8219_()) {
/* 244 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 247 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.CharlesBernardEntity)
/* 248 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 249 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_charles_bernard"));
/* 250 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 251 */         if (!_ap.m_8193_())
/* 252 */           for (String criteria : _ap.m_8219_()) {
/* 253 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 256 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.KashimoHajimeEntity)
/* 257 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 258 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hajime_kashimo"));
/* 259 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 260 */         if (!_ap.m_8193_())
/* 261 */           for (String criteria : _ap.m_8219_()) {
/* 262 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 265 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.YorozuEntity)
/* 266 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 267 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yorozu"));
/* 268 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 269 */         if (!_ap.m_8193_())
/* 270 */           for (String criteria : _ap.m_8219_()) {
/* 271 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 274 */     else if ((entity instanceof net.mcreator.jujutsucraft.entity.FushiguroTojiEntity || entity instanceof net.mcreator.jujutsucraft.entity.FushiguroTojiBugEntity) && 
/* 275 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 276 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_toji_fushiguro"));
/* 277 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 278 */       if (!_ap.m_8193_()) {
/* 279 */         for (String criteria : _ap.m_8219_()) {
/* 280 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 284 */     if (entity instanceof net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity && 
/* 285 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 286 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_mahoraga"));
/* 287 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 288 */       if (!_ap.m_8193_())
/* 289 */         for (String criteria : _ap.m_8219_())
/* 290 */           _player.m_8960_().m_135988_(_adv, criteria);   }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BeatOtherProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */