/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.advancements.Advancement;
/*     */ import net.minecraft.advancements.AdvancementProgress;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraftforge.event.entity.player.AdvancementEvent;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class AdvancementOtherProcedure
/*     */ {
/*     */   @SubscribeEvent
/*     */   public static void onAdvancement(AdvancementEvent event) {
/*  23 */     execute((Event)event, (Entity)event.getEntity());
/*     */   }
/*     */   
/*     */   public static void execute(Entity entity) {
/*  27 */     execute(null, entity);
/*     */   }
/*     */   
/*     */   private static void execute(@Nullable Event event, Entity entity) {
/*  31 */     if (entity == null)
/*     */       return; 
/*  33 */     double t1 = 0.0D;
/*  34 */     double t2 = 0.0D;
/*  35 */     t1 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique;
/*  36 */     t2 = ((JujutsucraftModVariables.PlayerVariables)entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new JujutsucraftModVariables.PlayerVariables())).PlayerCurseTechnique2;
/*  37 */     if (t1 == 1.0D || t2 == 1.0D) {
/*  38 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  39 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_sukuna"));
/*  40 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  41 */         if (!_ap.m_8193_())
/*  42 */           for (String criteria : _ap.m_8219_()) {
/*  43 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/*  46 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr1 = (ServerPlayer)entity; if (_plr1.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr1.m_8960_().m_135996_(_plr1.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_sukuna"))).m_8193_()) {
/*  47 */           if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  48 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_dismantle"));
/*  49 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  50 */             if (!_ap.m_8193_())
/*  51 */               for (String criteria : _ap.m_8219_()) {
/*  52 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */           
/*  55 */           if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  56 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_cleave"));
/*  57 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  58 */             if (!_ap.m_8193_())
/*  59 */               for (String criteria : _ap.m_8219_()) {
/*  60 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */           
/*  63 */           if (entity instanceof ServerPlayer) { ServerPlayer _plr4 = (ServerPlayer)entity; if (_plr4.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr4
/*  64 */               .m_8960_().m_135996_(_plr4.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1_semi"))).m_8193_() && 
/*  65 */               entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  66 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_open"));
/*  67 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  68 */               if (!_ap.m_8193_())
/*  69 */                 for (String criteria : _ap.m_8219_())
/*  70 */                   _player.m_8960_().m_135988_(_adv, criteria);   }
/*     */              }
/*     */         
/*     */         }  }
/*     */     
/*     */     } 
/*  76 */     if (t1 == 8.0D || t2 == 8.0D) {
/*  77 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  78 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_dagon"));
/*  79 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  80 */         if (!_ap.m_8193_())
/*  81 */           for (String criteria : _ap.m_8219_()) {
/*  82 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/*  85 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr7 = (ServerPlayer)entity; if (_plr7.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr7.m_8960_().m_135996_(_plr7.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_dagon"))).m_8193_() && 
/*  86 */           entity instanceof ServerPlayer) { ServerPlayer _plr8 = (ServerPlayer)entity; if (_plr8.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr8
/*  87 */             .m_8960_().m_135996_(_plr8.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_3"))).m_8193_()) {
/*  88 */             if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  89 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_bathynomus_giganteus"));
/*  90 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/*  91 */               if (!_ap.m_8193_())
/*  92 */                 for (String criteria : _ap.m_8219_()) {
/*  93 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */             
/*  96 */             if (entity instanceof ServerPlayer) { ServerPlayer _plr10 = (ServerPlayer)entity; if (_plr10.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr10
/*  97 */                 .m_8960_().m_135996_(_plr10.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2_semi"))).m_8193_() && 
/*  98 */                 entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/*  99 */                 Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_death_swarm"));
/* 100 */                 AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 101 */                 if (!_ap.m_8193_())
/* 102 */                   for (String criteria : _ap.m_8219_())
/* 103 */                     _player.m_8960_().m_135988_(_adv, criteria);   }
/*     */                }
/*     */           
/*     */           }  }
/*     */          }
/*     */     
/*     */     } 
/* 110 */     if (t1 == 11.0D || t2 == 11.0D) {
/* 111 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 112 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_black_bird_manipulation"));
/* 113 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 114 */         if (!_ap.m_8193_())
/* 115 */           for (String criteria : _ap.m_8219_()) {
/* 116 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 119 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr13 = (ServerPlayer)entity; if (_plr13.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr13
/* 120 */           .m_8960_().m_135996_(_plr13.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_black_bird_manipulation"))).m_8193_() && 
/* 121 */           entity instanceof ServerPlayer) { ServerPlayer _plr14 = (ServerPlayer)entity; if (_plr14.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr14
/* 122 */             .m_8960_().m_135996_(_plr14.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_() && 
/* 123 */             entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 124 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_bird_strike"));
/* 125 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 126 */             if (!_ap.m_8193_())
/* 127 */               for (String criteria : _ap.m_8219_()) {
/* 128 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */            }
/*     */          }
/*     */     
/*     */     } 
/* 134 */     if (t1 == 13.0D || t2 == 13.0D) {
/* 135 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 136 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_nanami"));
/* 137 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 138 */         if (!_ap.m_8193_())
/* 139 */           for (String criteria : _ap.m_8219_()) {
/* 140 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 143 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr17 = (ServerPlayer)entity; if (_plr17.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr17
/* 144 */           .m_8960_().m_135996_(_plr17.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_nanami"))).m_8193_() && 
/* 145 */           entity instanceof ServerPlayer) { ServerPlayer _plr18 = (ServerPlayer)entity; if (_plr18.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr18
/* 146 */             .m_8960_().m_135996_(_plr18.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_() && 
/* 147 */             entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 148 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_collapse"));
/* 149 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 150 */             if (!_ap.m_8193_())
/* 151 */               for (String criteria : _ap.m_8219_()) {
/* 152 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */            }
/*     */          }
/*     */     
/*     */     } 
/* 158 */     if (t1 == 14.0D || t2 == 14.0D) {
/* 159 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 160 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_hanami"));
/* 161 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 162 */         if (!_ap.m_8193_())
/* 163 */           for (String criteria : _ap.m_8219_()) {
/* 164 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 167 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr21 = (ServerPlayer)entity; if (_plr21.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr21
/* 168 */           .m_8960_().m_135996_(_plr21.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_hanami"))).m_8193_() && 
/* 169 */           entity instanceof ServerPlayer) { ServerPlayer _plr22 = (ServerPlayer)entity; if (_plr22.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr22
/* 170 */             .m_8960_().m_135996_(_plr22.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_() && 
/* 171 */             entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 172 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_huge_roots"));
/* 173 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 174 */             if (!_ap.m_8193_())
/* 175 */               for (String criteria : _ap.m_8219_()) {
/* 176 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */            }
/*     */          }
/*     */     
/*     */     } 
/* 182 */     if (t1 == 18.0D || t2 == 18.0D) {
/* 183 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 184 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_geto"));
/* 185 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 186 */         if (!_ap.m_8193_())
/* 187 */           for (String criteria : _ap.m_8219_()) {
/* 188 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 191 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr25 = (ServerPlayer)entity; if (_plr25.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr25.m_8960_().m_135996_(_plr25.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_geto"))).m_8193_() && 
/* 192 */           entity instanceof ServerPlayer) { ServerPlayer _plr26 = (ServerPlayer)entity; if (_plr26.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr26
/* 193 */             .m_8960_().m_135996_(_plr26.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_1"))).m_8193_() && 
/* 194 */             entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 195 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_maximum_uzumaki"));
/* 196 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 197 */             if (!_ap.m_8193_())
/* 198 */               for (String criteria : _ap.m_8219_()) {
/* 199 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */            }
/*     */          }
/*     */     
/*     */     } 
/* 205 */     if (t1 == 19.0D || t2 == 19.0D) {
/* 206 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 207 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_naoya"));
/* 208 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 209 */         if (!_ap.m_8193_())
/* 210 */           for (String criteria : _ap.m_8219_()) {
/* 211 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 214 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr29 = (ServerPlayer)entity; if (_plr29.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr29
/* 215 */           .m_8960_().m_135996_(_plr29.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_naoya"))).m_8193_() && 
/* 216 */           entity instanceof ServerPlayer) { ServerPlayer _plr30 = (ServerPlayer)entity; if (_plr30.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr30
/* 217 */             .m_8960_().m_135996_(_plr30.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2"))).m_8193_() && 
/* 218 */             entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 219 */             Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_explodethe_air"));
/* 220 */             AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 221 */             if (!_ap.m_8193_())
/* 222 */               for (String criteria : _ap.m_8219_()) {
/* 223 */                 _player.m_8960_().m_135988_(_adv, criteria);
/*     */               }  }
/*     */            }
/*     */          }
/*     */     
/*     */     } 
/* 229 */     if (t1 == 24.0D || t2 == 24.0D) {
/* 230 */       if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 231 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_uraume"));
/* 232 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 233 */         if (!_ap.m_8193_())
/* 234 */           for (String criteria : _ap.m_8219_()) {
/* 235 */             _player.m_8960_().m_135988_(_adv, criteria);
/*     */           }  }
/*     */       
/* 238 */       if (entity instanceof ServerPlayer) { ServerPlayer _plr33 = (ServerPlayer)entity; if (_plr33.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr33
/* 239 */           .m_8960_().m_135996_(_plr33.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_uraume"))).m_8193_() && 
/* 240 */           entity instanceof ServerPlayer) { ServerPlayer _plr34 = (ServerPlayer)entity; if (_plr34.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr34
/* 241 */             .m_8960_().m_135996_(_plr34.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_3"))).m_8193_()) {
/* 242 */             if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 243 */               Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_frost_calm"));
/* 244 */               AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 245 */               if (!_ap.m_8193_())
/* 246 */                 for (String criteria : _ap.m_8219_()) {
/* 247 */                   _player.m_8960_().m_135988_(_adv, criteria);
/*     */                 }  }
/*     */             
/* 250 */             if (entity instanceof ServerPlayer) { ServerPlayer _plr36 = (ServerPlayer)entity; if (_plr36.m_9236_() instanceof net.minecraft.server.level.ServerLevel && _plr36
/* 251 */                 .m_8960_().m_135996_(_plr36.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:sorcerer_grade_2_semi"))).m_8193_() && 
/* 252 */                 entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 253 */                 Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:skill_icefall"));
/* 254 */                 AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 255 */                 if (!_ap.m_8193_())
/* 256 */                   for (String criteria : _ap.m_8219_())
/* 257 */                     _player.m_8960_().m_135988_(_adv, criteria);   }
/*     */                }
/*     */           
/*     */           }  }
/*     */          }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AdvancementOtherProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */