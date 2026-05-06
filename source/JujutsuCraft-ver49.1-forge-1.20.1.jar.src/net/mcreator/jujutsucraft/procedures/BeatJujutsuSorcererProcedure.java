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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BeatJujutsuSorcererProcedure
/*     */ {
/*     */   public static void execute(Entity entity, Entity entityiterator) {
/*  47 */     if (entity == null || entityiterator == null)
/*     */       return; 
/*  49 */     Entity entity_a = null;
/*  50 */     entity_a = entityiterator;
/*  51 */     if (entity instanceof net.mcreator.jujutsucraft.entity.YoshinoJunpeiEntity && 
/*  52 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  53 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:junpei_yoshino"));
/*  54 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  55 */       if (!_ap.m_8193_()) {
/*  56 */         for (String criteria : _ap.m_8219_()) {
/*  57 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/*  61 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiEntity || entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShibuyaEntity || entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShinjukuEntity) {
/*  62 */       if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiEntity)
/*  63 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  64 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yuji_itadori"));
/*  65 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  66 */           if (!_ap.m_8193_())
/*  67 */             for (String criteria : _ap.m_8219_()) {
/*  68 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/*  71 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShibuyaEntity)
/*  72 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  73 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yuji_itadori_shibuya"));
/*  74 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  75 */           if (!_ap.m_8193_())
/*  76 */             for (String criteria : _ap.m_8219_()) {
/*  77 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/*  80 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShinjukuEntity && 
/*  81 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  82 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yuji_itadori_shinjuku"));
/*  83 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  84 */         if (!_ap.m_8193_()) {
/*  85 */           for (String criteria : _ap.m_8219_()) {
/*  86 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */     
/*  90 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiEntity || entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiShibuyaEntity) {
/*  91 */       if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiEntity)
/*  92 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/*  93 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_megumi_fushiguro"));
/*  94 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  95 */           if (!_ap.m_8193_())
/*  96 */             for (String criteria : _ap.m_8219_()) {
/*  97 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 100 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.FushiguroMegumiShibuyaEntity && 
/* 101 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 102 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_megumi_fushiguro_shibuya"));
/* 103 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 104 */         if (!_ap.m_8193_()) {
/* 105 */           for (String criteria : _ap.m_8219_()) {
/* 106 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */     
/* 110 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.NobaraKugisakiEntity) {
/* 111 */       if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 112 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_nobara_kugisaki"));
/* 113 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 114 */         if (!_ap.m_8193_())
/* 115 */           for (String criteria : _ap.m_8219_()) {
/* 116 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */     
/* 119 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.YagaMasamichiEntity) {
/* 120 */       if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 121 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_masamichi_yaga"));
/* 122 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 123 */         if (!_ap.m_8193_())
/* 124 */           for (String criteria : _ap.m_8219_()) {
/* 125 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */     
/* 128 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.PandaNormalEntity) {
/* 129 */       if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 130 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_panda"));
/* 131 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 132 */         if (!_ap.m_8193_())
/* 133 */           for (String criteria : _ap.m_8219_()) {
/* 134 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */     
/* 137 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninMakiEntity || entity instanceof net.mcreator.jujutsucraft.entity.ZeninMakiCullingGameEntity) {
/* 138 */       if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninMakiEntity)
/* 139 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 140 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_maki_zenin"));
/* 141 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 142 */           if (!_ap.m_8193_())
/* 143 */             for (String criteria : _ap.m_8219_()) {
/* 144 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 147 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninMakiCullingGameEntity && 
/* 148 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 149 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_maki_zenin_2"));
/* 150 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 151 */         if (!_ap.m_8193_()) {
/* 152 */           for (String criteria : _ap.m_8219_()) {
/* 153 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */     
/* 157 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.InumakiTogeEntity) {
/* 158 */       if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 159 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_toge_inumaki"));
/* 160 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 161 */         if (!_ap.m_8193_())
/* 162 */           for (String criteria : _ap.m_8219_()) {
/* 163 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */     
/* 166 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaEntity || entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaCullingGameEntity) {
/* 167 */       if (entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaEntity)
/* 168 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 169 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yuta_okkotsu"));
/* 170 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 171 */           if (!_ap.m_8193_())
/* 172 */             for (String criteria : _ap.m_8219_()) {
/* 173 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 176 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaCullingGameEntity && 
/* 177 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 178 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yuta_okkotsu_2"));
/* 179 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 180 */         if (!_ap.m_8193_()) {
/* 181 */           for (String criteria : _ap.m_8219_()) {
/* 182 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */     
/*     */     } else {
/* 187 */       if (entity instanceof net.mcreator.jujutsucraft.entity.HakariKinjiEntity)
/* 188 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 189 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_kinji_hakari"));
/* 190 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 191 */           if (!_ap.m_8193_())
/* 192 */             for (String criteria : _ap.m_8219_()) {
/* 193 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 196 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.HoshiKiraraEntity && 
/* 197 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 198 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_kirara_hoshi"));
/* 199 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 200 */         if (!_ap.m_8193_()) {
/* 201 */           for (String criteria : _ap.m_8219_()) {
/* 202 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */       
/* 206 */       if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninOgiEntity)
/* 207 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 208 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_ogi_zenin"));
/* 209 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 210 */           if (!_ap.m_8193_())
/* 211 */             for (String criteria : _ap.m_8219_()) {
/* 212 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 215 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninChojuroEntity)
/* 216 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 217 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_chojuro_zenin"));
/* 218 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 219 */           if (!_ap.m_8193_())
/* 220 */             for (String criteria : _ap.m_8219_()) {
/* 221 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 224 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninJinichiEntity)
/* 225 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 226 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_jinichi_zenin"));
/* 227 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 228 */           if (!_ap.m_8193_())
/* 229 */             for (String criteria : _ap.m_8219_()) {
/* 230 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 233 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninNaoyaEntity)
/* 234 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 235 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_naoya_zenin"));
/* 236 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 237 */           if (!_ap.m_8193_())
/* 238 */             for (String criteria : _ap.m_8219_()) {
/* 239 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 242 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.ZeninNaobitoEntity && 
/* 243 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 244 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_naobito_zenin"));
/* 245 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 246 */         if (!_ap.m_8193_()) {
/* 247 */           for (String criteria : _ap.m_8219_()) {
/* 248 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */       
/* 252 */       if (entity instanceof net.mcreator.jujutsucraft.entity.MiwaKasumiEntity)
/* 253 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 254 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_kasumi_miwa"));
/* 255 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 256 */           if (!_ap.m_8193_())
/* 257 */             for (String criteria : _ap.m_8219_()) {
/* 258 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 261 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.NishimiyaMomoEntity)
/* 262 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 263 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_momo_nishimiya"));
/* 264 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 265 */           if (!_ap.m_8193_())
/* 266 */             for (String criteria : _ap.m_8219_()) {
/* 267 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 270 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.KamoNoritoshiEntity)
/* 271 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 272 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_noritoshi_kamo"));
/* 273 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 274 */           if (!_ap.m_8193_())
/* 275 */             for (String criteria : _ap.m_8219_()) {
/* 276 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 279 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.MechamaruEntity)
/* 280 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 281 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_mechamaru"));
/* 282 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 283 */           if (!_ap.m_8193_())
/* 284 */             for (String criteria : _ap.m_8219_()) {
/* 285 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 288 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.TodoAoiEntity)
/* 289 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 290 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_aoi_todo"));
/* 291 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 292 */           if (!_ap.m_8193_())
/* 293 */             for (String criteria : _ap.m_8219_()) {
/* 294 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 297 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.KusakabeAtsuyaEntity && 
/* 298 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 299 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_atsuya_kusakabe"));
/* 300 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 301 */         if (!_ap.m_8193_()) {
/* 302 */           for (String criteria : _ap.m_8219_()) {
/* 303 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */       
/* 307 */       if (entity instanceof net.mcreator.jujutsucraft.entity.MeiMeiEntity)
/* 308 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 309 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_mei_mei"));
/* 310 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 311 */           if (!_ap.m_8193_())
/* 312 */             for (String criteria : _ap.m_8219_()) {
/* 313 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 316 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.InoTakumaEntity)
/* 317 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 318 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_takuma_ino"));
/* 319 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 320 */           if (!_ap.m_8193_())
/* 321 */             for (String criteria : _ap.m_8219_()) {
/* 322 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 325 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.NanamiKentoEntity)
/* 326 */       { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 327 */           Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_kento_nanami"));
/* 328 */           AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 329 */           if (!_ap.m_8193_())
/* 330 */             for (String criteria : _ap.m_8219_()) {
/* 331 */               _player.m_8960_().m_135988_(_adv, criteria);
/*     */             }  }
/*     */          }
/* 334 */       else if (entity instanceof net.mcreator.jujutsucraft.entity.TsukumoYukiEntity && 
/* 335 */         entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 336 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_yuki_tsukumo"));
/* 337 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 338 */         if (!_ap.m_8193_()) {
/* 339 */           for (String criteria : _ap.m_8219_()) {
/* 340 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }
/*     */         } }
/*     */     
/*     */     } 
/* 345 */     if (entity instanceof net.mcreator.jujutsucraft.entity.GojoSatoruSchoolDaysEntity)
/* 346 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 347 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_satoru_gojo"));
/* 348 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 349 */         if (!_ap.m_8193_())
/* 350 */           for (String criteria : _ap.m_8219_()) {
/* 351 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 354 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.GojoSatoruEntity && 
/* 355 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 356 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_satoru_gojo_2"));
/* 357 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 358 */       if (!_ap.m_8193_()) {
/* 359 */         for (String criteria : _ap.m_8219_()) {
/* 360 */           _player.m_8960_().m_135988_(_adv, criteria);
/*     */         }
/*     */       } }
/*     */     
/* 364 */     if (entity instanceof net.mcreator.jujutsucraft.entity.GetoSuguruEntity)
/* 365 */     { if (entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 366 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_suguru_geto"));
/* 367 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 368 */         if (!_ap.m_8193_())
/* 369 */           for (String criteria : _ap.m_8219_()) {
/* 370 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */        }
/* 373 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.GetoSuguruCurseUserEntity && 
/* 374 */       entity_a instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity_a;
/* 375 */       Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_suguru_geto_2"));
/* 376 */       AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 377 */       if (!_ap.m_8193_())
/* 378 */         for (String criteria : _ap.m_8219_())
/* 379 */           _player.m_8960_().m_135988_(_adv, criteria);   }
/*     */   
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BeatJujutsuSorcererProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */