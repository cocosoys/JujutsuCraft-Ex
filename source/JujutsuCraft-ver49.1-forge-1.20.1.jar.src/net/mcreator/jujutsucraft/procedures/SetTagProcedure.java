/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*     */ import net.mcreator.jujutsucraft.entity.CarEntity;
/*     */ import net.mcreator.jujutsucraft.entity.CurseUserEntity;
/*     */ import net.mcreator.jujutsucraft.entity.JujutsuSorcererEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.effect.MobEffectInstance;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Items;
/*     */ import net.minecraft.world.level.ItemLike;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SetTagProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  77 */     if (entity == null)
/*     */       return; 
/*  79 */     double NUM2 = 0.0D;
/*  80 */     double NUM1 = 0.0D;
/*  81 */     String registry_name = "";
/*  82 */     String place = "";
/*  83 */     String date = "";
/*  84 */     String guilt = "";
/*  85 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21233_() : -1.0F) >= 200.0F || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade16Entity) {
/*     */       
/*  87 */       Entity _ent = entity;
/*  88 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  89 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  90 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {LeftHanded:0b,Attributes:[{Name:generic.follow_range,Base:96}]}");
/*     */       }
/*     */     } else {
/*  93 */       LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21233_() : -1.0F) >= 100.0F || entity instanceof net.mcreator.jujutsucraft.entity.NishimiyaMomoEntity || entity instanceof net.mcreator.jujutsucraft.entity.PolymorphicSoulIsomerEntity) {
/*     */         
/*  95 */         Entity _ent = entity;
/*  96 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  97 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  98 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {LeftHanded:0b,Attributes:[{Name:generic.follow_range,Base:48}]}");
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/* 103 */         Entity _ent = entity;
/* 104 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 105 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 106 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {LeftHanded:0b,Attributes:[{Name:generic.follow_range,Base:24}]}");
/*     */         }
/*     */       } 
/*     */     } 
/* 110 */     entity.getPersistentData().m_128347_("cnt_target", 1.0D);
/* 111 */     entity.getPersistentData().m_128379_("jjkChara", true);
/* 112 */     entity.getPersistentData().m_128379_("UseCursedTechnique", true);
/* 113 */     if (entity instanceof net.mcreator.jujutsucraft.entity.GojoSatoruEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity || entity instanceof net.mcreator.jujutsucraft.entity.ZeninNaoyaCursedSpiritEntity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade13Entity || entity instanceof net.mcreator.jujutsucraft.entity.ShikigamiPterosaurEntity) {
/*     */ 
/*     */       
/* 116 */       Entity _ent = entity;
/* 117 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 118 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 119 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Attributes:[{Name:generic.follow_range,Base:200}]}");
/*     */       }
/*     */     } 
/*     */     
/* 123 */     if (entity instanceof net.mcreator.jujutsucraft.entity.GojoSatoruEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity)
/* 124 */     { if (entity instanceof LivingEntity) { LivingEntity _livingEntity23 = (LivingEntity)entity; if (_livingEntity23.m_21204_().m_22171_(Attributes.f_22285_))
/* 125 */           _livingEntity23.m_21051_(Attributes.f_22285_).m_22100_(20.0D);  }  }
/* 126 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShinjukuEntity && 
/* 127 */       entity instanceof LivingEntity) { LivingEntity _livingEntity25 = (LivingEntity)entity; if (_livingEntity25.m_21204_().m_22171_(Attributes.f_22285_))
/* 128 */         _livingEntity25.m_21051_(Attributes.f_22285_).m_22100_(10.0D);  }
/*     */     
/* 130 */     if (entity instanceof net.mcreator.jujutsucraft.entity.EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity && 
/* 131 */       entity instanceof LivingEntity) { LivingEntity _livingEntity27 = (LivingEntity)entity; if (_livingEntity27.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 132 */         _livingEntity27.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(2.0D);  }
/*     */     
/* 134 */     if (entity instanceof CarEntity && 
/* 135 */       entity instanceof CarEntity) { CarEntity animatable = (CarEntity)entity;
/* 136 */       animatable.setTexture("car" + Math.round(Mth.m_216271_(RandomSource.m_216327_(), 1, 4))); }
/*     */     
/* 138 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 139 */         _entity.m_7292_(new MobEffectInstance(MobEffects.f_19606_, 5, 9, false, false));  }
/* 140 */      for (Entity entityiterator : new ArrayList(world.m_6907_())) {
/* 141 */       if (entity instanceof net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity) {
/* 142 */         if (entityiterator instanceof ServerPlayer) { ServerPlayer _plr33 = (ServerPlayer)entityiterator; if (_plr33.m_9236_() instanceof ServerLevel && _plr33
/* 143 */             .m_8960_().m_135996_(_plr33.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hiromi_higuruma"))).m_8193_()) {
/* 144 */             entity.getPersistentData().m_128379_("JujutsuSorcerer", true); break;
/*     */           }  }
/*     */          continue;
/* 147 */       }  if (entity instanceof net.mcreator.jujutsucraft.entity.KashimoHajimeEntity) {
/* 148 */         if (entityiterator instanceof ServerPlayer) { ServerPlayer _plr36 = (ServerPlayer)entityiterator; if (_plr36.m_9236_() instanceof ServerLevel && _plr36
/* 149 */             .m_8960_().m_135996_(_plr36.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_hajime_kashimo"))).m_8193_()) {
/* 150 */             entity.getPersistentData().m_128379_("JujutsuSorcerer", true); break;
/*     */           }  }
/*     */          continue;
/* 153 */       }  if (entity instanceof net.mcreator.jujutsucraft.entity.IshigoriRyuEntity) {
/* 154 */         if (entityiterator instanceof ServerPlayer) { ServerPlayer _plr39 = (ServerPlayer)entityiterator; if (_plr39.m_9236_() instanceof ServerLevel && _plr39
/* 155 */             .m_8960_().m_135996_(_plr39.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_ryu_ishigori"))).m_8193_()) {
/* 156 */             entity.getPersistentData().m_128379_("JujutsuSorcerer", true); break;
/*     */           }  }
/*     */          continue;
/* 159 */       }  if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:death_painting")))) {
/* 160 */         if (entityiterator instanceof ServerPlayer) { ServerPlayer _plr42 = (ServerPlayer)entityiterator; if (_plr42.m_9236_() instanceof ServerLevel && _plr42
/* 161 */             .m_8960_().m_135996_(_plr42.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_choso"))).m_8193_()) {
/* 162 */             entity.getPersistentData().m_128379_("JujutsuSorcerer", true); break;
/*     */           }  }
/*     */          continue;
/* 165 */       }  if (entity instanceof net.mcreator.jujutsucraft.entity.MiguelEntity || entity instanceof net.mcreator.jujutsucraft.entity.LarueEntity) {
/* 166 */         if (entityiterator instanceof ServerPlayer) { ServerPlayer _plr46 = (ServerPlayer)entityiterator; if (_plr46.m_9236_() instanceof ServerLevel && _plr46
/* 167 */             .m_8960_().m_135996_(_plr46.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:battle_suguru_geto"))).m_8193_()) {
/* 168 */             entity.getPersistentData().m_128379_("JujutsuSorcerer", true);
/* 169 */             entity.getPersistentData().m_128379_("CurseUser", false);
/*     */             
/*     */             break;
/*     */           }  }
/*     */       
/*     */       }
/*     */     } 
/* 176 */     if (entity instanceof JujutsuSorcererEntity || entity instanceof CurseUserEntity) {
/* 177 */       NUM1 = Math.round(10.0D * Math.random() * Math.random());
/* 178 */       if (entity instanceof JujutsuSorcererEntity)
/* 179 */       { if (entity instanceof JujutsuSorcererEntity) { JujutsuSorcererEntity _datEntSetI = (JujutsuSorcererEntity)entity;
/* 180 */           _datEntSetI.m_20088_().m_135381_(JujutsuSorcererEntity.DATA_power, Integer.valueOf((int)NUM1)); }  }
/* 181 */       else if (entity instanceof CurseUserEntity && 
/* 182 */         entity instanceof CurseUserEntity) { CurseUserEntity _datEntSetI = (CurseUserEntity)entity;
/* 183 */         _datEntSetI.m_20088_().m_135381_(CurseUserEntity.DATA_power, Integer.valueOf((int)NUM1)); }
/*     */       
/* 185 */       if (entity instanceof LivingEntity) { LivingEntity _livingEntity56 = (LivingEntity)entity; if (_livingEntity56.m_21204_().m_22171_(Attributes.f_22276_))
/* 186 */           _livingEntity56.m_21051_(Attributes.f_22276_).m_22100_(40.0D + NUM1 * 12.0D);  }
/* 187 */        if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 188 */         LivingEntity livingEntity1 = (LivingEntity)entity; _entity.m_21153_((entity instanceof LivingEntity) ? livingEntity1.m_21233_() : -1.0F); }
/* 189 */        if (Math.random() < 0.25D) {
/* 190 */         NUM2 = Math.round(Math.random() * 10.0D);
/* 191 */         if (NUM2 == 0.0D) {
/*     */           
/* 193 */           Entity _entity = entity;
/* 194 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 195 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KIRARA_HELMET.get()));
/* 196 */             _player.m_150109_().m_6596_(); }
/* 197 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 198 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KIRARA_HELMET.get())); }
/*     */ 
/*     */         
/* 201 */         } else if (NUM2 == 1.0D) {
/*     */           
/* 203 */           Entity _entity = entity;
/* 204 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 205 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ISHIGORI_HELMET.get()));
/* 206 */             _player.m_150109_().m_6596_(); }
/* 207 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 208 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ISHIGORI_HELMET.get())); }
/*     */ 
/*     */         
/* 211 */         } else if (NUM2 == 2.0D) {
/*     */           
/* 213 */           Entity _entity = entity;
/* 214 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 215 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.HAIR_FUSHIGURO_MEGUMI_HELMET.get()));
/* 216 */             _player.m_150109_().m_6596_(); }
/* 217 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 218 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.HAIR_FUSHIGURO_MEGUMI_HELMET.get())); }
/*     */ 
/*     */         
/* 221 */         } else if (NUM2 == 3.0D) {
/*     */           
/* 223 */           Entity _entity = entity;
/* 224 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 225 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_GETO_HELMET.get()));
/* 226 */             _player.m_150109_().m_6596_(); }
/* 227 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 228 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_GETO_HELMET.get())); }
/*     */ 
/*     */         
/* 231 */         } else if (NUM2 == 4.0D) {
/*     */           
/* 233 */           Entity _entity = entity;
/* 234 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 235 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.SUNGLASSES_HELMET.get()));
/* 236 */             _player.m_150109_().m_6596_(); }
/* 237 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 238 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.SUNGLASSES_HELMET.get())); }
/*     */ 
/*     */         
/* 241 */         } else if (NUM2 == 5.0D) {
/*     */           
/* 243 */           Entity _entity = entity;
/* 244 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 245 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_JOGO_HELMET.get()));
/* 246 */             _player.m_150109_().m_6596_(); }
/* 247 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 248 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_JOGO_HELMET.get())); }
/*     */ 
/*     */         
/* 251 */         } else if (NUM2 == 6.0D) {
/*     */           
/* 253 */           Entity _entity = entity;
/* 254 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 255 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_NANAMI_HELMET.get()));
/* 256 */             _player.m_150109_().m_6596_(); }
/* 257 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 258 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_NANAMI_HELMET.get())); }
/*     */ 
/*     */         
/* 261 */         } else if (NUM2 == 7.0D) {
/*     */           
/* 263 */           Entity _entity = entity;
/* 264 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 265 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_CHOSO_HELMET.get()));
/* 266 */             _player.m_150109_().m_6596_(); }
/* 267 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 268 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_CHOSO_HELMET.get())); }
/*     */ 
/*     */         
/* 271 */         } else if (NUM2 == 8.0D) {
/*     */           
/* 273 */           Entity _entity = entity;
/* 274 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 275 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_HELMET.get()));
/* 276 */             _player.m_150109_().m_6596_(); }
/* 277 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 278 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_HELMET.get())); }
/*     */ 
/*     */         
/* 281 */         } else if (NUM2 == 9.0D) {
/*     */           
/* 283 */           Entity _entity = entity;
/* 284 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 285 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.COSTUME_TAKABA_HELMET.get()));
/* 286 */             _player.m_150109_().m_6596_(); }
/* 287 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 288 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.COSTUME_TAKABA_HELMET.get())); }
/*     */ 
/*     */         
/* 291 */         } else if (NUM2 == 10.0D) {
/*     */           
/* 293 */           Entity _entity = entity;
/* 294 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 295 */             (_player.m_150109_()).f_35975_.set(3, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_HELMET.get()));
/* 296 */             _player.m_150109_().m_6596_(); }
/* 297 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 298 */             _living.m_8061_(EquipmentSlot.HEAD, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_HELMET.get())); }
/*     */         
/*     */         } 
/*     */       } 
/*     */       
/* 303 */       if (Math.random() < 0.25D) {
/* 304 */         NUM2 = Math.round(Math.random() * 10.0D);
/* 305 */         if (NUM2 == 0.0D) {
/*     */           
/* 307 */           Entity _entity = entity;
/* 308 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 309 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_CHESTPLATE.get()));
/* 310 */             _player.m_150109_().m_6596_(); }
/* 311 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 312 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 316 */           _entity = entity;
/* 317 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 318 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_LEGGINGS.get()));
/* 319 */             _player.m_150109_().m_6596_(); }
/* 320 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 321 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 325 */           _entity = entity;
/* 326 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 327 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_BOOTS.get()));
/* 328 */             _player.m_150109_().m_6596_(); }
/* 329 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 330 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_KASHIMO_HAJIME_BOOTS.get())); }
/*     */ 
/*     */         
/* 333 */         } else if (NUM2 == 1.0D) {
/*     */           
/* 335 */           Entity _entity = entity;
/* 336 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 337 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.GLASSES_MAKI_CHESTPLATE.get()));
/* 338 */             _player.m_150109_().m_6596_(); }
/* 339 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 340 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.GLASSES_MAKI_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 344 */           _entity = entity;
/* 345 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 346 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.GLASSES_MAKI_LEGGINGS.get()));
/* 347 */             _player.m_150109_().m_6596_(); }
/* 348 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 349 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.GLASSES_MAKI_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 353 */           _entity = entity;
/* 354 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 355 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()));
/* 356 */             _player.m_150109_().m_6596_(); }
/* 357 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 358 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get())); }
/*     */ 
/*     */         
/* 361 */         } else if (NUM2 == 2.0D) {
/*     */           
/* 363 */           Entity _entity = entity;
/* 364 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 365 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_CHESTPLATE.get()));
/* 366 */             _player.m_150109_().m_6596_(); }
/* 367 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 368 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 372 */           _entity = entity;
/* 373 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 374 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_LEGGINGS.get()));
/* 375 */             _player.m_150109_().m_6596_(); }
/* 376 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 377 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 381 */           _entity = entity;
/* 382 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 383 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()));
/* 384 */             _player.m_150109_().m_6596_(); }
/* 385 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 386 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get())); }
/*     */ 
/*     */         
/* 389 */         } else if (NUM2 == 3.0D) {
/*     */           
/* 391 */           Entity _entity = entity;
/* 392 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 393 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_CHESTPLATE.get()));
/* 394 */             _player.m_150109_().m_6596_(); }
/* 395 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 396 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 400 */           _entity = entity;
/* 401 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 402 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_LEGGINGS.get()));
/* 403 */             _player.m_150109_().m_6596_(); }
/* 404 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 405 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 409 */           _entity = entity;
/* 410 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 411 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()));
/* 412 */             _player.m_150109_().m_6596_(); }
/* 413 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 414 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get())); }
/*     */ 
/*     */         
/* 417 */         } else if (NUM2 == 4.0D) {
/* 418 */           if (Math.random() < 0.5D) {
/*     */             
/* 420 */             Entity entity1 = entity;
/* 421 */             if (entity1 instanceof Player) { Player _player = (Player)entity1;
/* 422 */               (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_CHESTPLATE.get()));
/* 423 */               _player.m_150109_().m_6596_(); }
/* 424 */             else if (entity1 instanceof LivingEntity) { LivingEntity _living = (LivingEntity)entity1;
/* 425 */               _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */             
/* 429 */             entity1 = entity;
/* 430 */             if (entity1 instanceof Player) { Player _player = (Player)entity1;
/* 431 */               (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_LEGGINGS.get()));
/* 432 */               _player.m_150109_().m_6596_(); }
/* 433 */             else if (entity1 instanceof LivingEntity) { LivingEntity _living = (LivingEntity)entity1;
/* 434 */               _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_LEGGINGS.get())); }
/*     */ 
/*     */           
/*     */           } else {
/*     */             
/* 439 */             Entity entity1 = entity;
/* 440 */             if (entity1 instanceof Player) { Player _player = (Player)entity1;
/* 441 */               (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_2_CHESTPLATE.get()));
/* 442 */               _player.m_150109_().m_6596_(); }
/* 443 */             else if (entity1 instanceof LivingEntity) { LivingEntity _living = (LivingEntity)entity1;
/* 444 */               _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_2_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */             
/* 448 */             entity1 = entity;
/* 449 */             if (entity1 instanceof Player) { Player _player = (Player)entity1;
/* 450 */               (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_2_LEGGINGS.get()));
/* 451 */               _player.m_150109_().m_6596_(); }
/* 452 */             else if (entity1 instanceof LivingEntity) { LivingEntity _living = (LivingEntity)entity1;
/* 453 */               _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_2_LEGGINGS.get())); }
/*     */           
/*     */           } 
/*     */ 
/*     */           
/* 458 */           Entity _entity = entity;
/* 459 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 460 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_BOOTS.get()));
/* 461 */             _player.m_150109_().m_6596_(); }
/* 462 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 463 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_BOOTS.get())); }
/*     */ 
/*     */         
/* 466 */         } else if (NUM2 == 5.0D) {
/*     */           
/* 468 */           Entity _entity = entity;
/* 469 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 470 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.MUSCULAR_BODY_CHESTPLATE.get()));
/* 471 */             _player.m_150109_().m_6596_(); }
/* 472 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 473 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.MUSCULAR_BODY_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 477 */           _entity = entity;
/* 478 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 479 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_TODO_AOI_LEGGINGS.get()));
/* 480 */             _player.m_150109_().m_6596_(); }
/* 481 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 482 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_TODO_AOI_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 486 */           _entity = entity;
/* 487 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 488 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_BOOTS.get()));
/* 489 */             _player.m_150109_().m_6596_(); }
/* 490 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 491 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_BOOTS.get())); }
/*     */ 
/*     */         
/* 494 */         } else if (NUM2 == 6.0D) {
/*     */           
/* 496 */           Entity _entity = entity;
/* 497 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 498 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ISHIGORI_CHESTPLATE.get()));
/* 499 */             _player.m_150109_().m_6596_(); }
/* 500 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 501 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ISHIGORI_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 505 */           _entity = entity;
/* 506 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 507 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ISHIGORI_LEGGINGS.get()));
/* 508 */             _player.m_150109_().m_6596_(); }
/* 509 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 510 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ISHIGORI_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 514 */           _entity = entity;
/* 515 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 516 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_BOOTS.get()));
/* 517 */             _player.m_150109_().m_6596_(); }
/* 518 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 519 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_BOOTS.get())); }
/*     */ 
/*     */         
/* 522 */         } else if (NUM2 == 7.0D) {
/*     */           
/* 524 */           Entity _entity = entity;
/* 525 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 526 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_CHESTPLATE.get()));
/* 527 */             _player.m_150109_().m_6596_(); }
/* 528 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 529 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 533 */           _entity = entity;
/* 534 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 535 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_LEGGINGS.get()));
/* 536 */             _player.m_150109_().m_6596_(); }
/* 537 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 538 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 542 */           _entity = entity;
/* 543 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 544 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_BOOTS.get()));
/* 545 */             _player.m_150109_().m_6596_(); }
/* 546 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 547 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_MIGUEL_BOOTS.get())); }
/*     */ 
/*     */         
/* 550 */         } else if (NUM2 == 8.0D) {
/*     */           
/* 552 */           Entity _entity = entity;
/* 553 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 554 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_SUKUNA_FUSHIGURO_CHESTPLATE.get()));
/* 555 */             _player.m_150109_().m_6596_(); }
/* 556 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 557 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_SUKUNA_FUSHIGURO_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 561 */           _entity = entity;
/* 562 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 563 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_LEGGINGS.get()));
/* 564 */             _player.m_150109_().m_6596_(); }
/* 565 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 566 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 570 */           _entity = entity;
/* 571 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 572 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_BOOTS.get()));
/* 573 */             _player.m_150109_().m_6596_(); }
/* 574 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 575 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_ZENIN_BOOTS.get())); }
/*     */ 
/*     */         
/* 578 */         } else if (NUM2 == 9.0D) {
/*     */           
/* 580 */           Entity _entity = entity;
/* 581 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 582 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_CHESTPLATE.get()));
/* 583 */             _player.m_150109_().m_6596_(); }
/* 584 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 585 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 589 */           _entity = entity;
/* 590 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 591 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_LEGGINGS.get()));
/* 592 */             _player.m_150109_().m_6596_(); }
/* 593 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 594 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 598 */           _entity = entity;
/* 599 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 600 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_BOOTS.get()));
/* 601 */             _player.m_150109_().m_6596_(); }
/* 602 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 603 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_NORMAL_BOOTS.get())); }
/*     */ 
/*     */         
/* 606 */         } else if (NUM2 == 10.0D) {
/*     */           
/* 608 */           Entity _entity = entity;
/* 609 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 610 */             (_player.m_150109_()).f_35975_.set(2, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_CHESTPLATE.get()));
/* 611 */             _player.m_150109_().m_6596_(); }
/* 612 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 613 */             _living.m_8061_(EquipmentSlot.CHEST, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_CHESTPLATE.get())); }
/*     */ 
/*     */ 
/*     */           
/* 617 */           _entity = entity;
/* 618 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 619 */             (_player.m_150109_()).f_35975_.set(1, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_LEGGINGS.get()));
/* 620 */             _player.m_150109_().m_6596_(); }
/* 621 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 622 */             _living.m_8061_(EquipmentSlot.LEGS, new ItemStack((ItemLike)JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_LEGGINGS.get())); }
/*     */ 
/*     */ 
/*     */           
/* 626 */           _entity = entity;
/* 627 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 628 */             (_player.m_150109_()).f_35975_.set(0, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get()));
/* 629 */             _player.m_150109_().m_6596_(); }
/* 630 */           else if (_entity instanceof LivingEntity) { LivingEntity _living = (LivingEntity)_entity;
/* 631 */             _living.m_8061_(EquipmentSlot.FEET, new ItemStack((ItemLike)JujutsucraftModItems.UNIFORM_GOJO_BOOTS.get())); }
/*     */         
/*     */         } 
/*     */       } 
/*     */       
/* 636 */       if (Math.random() < 0.5D) {
/* 637 */         NUM2 = Math.round(Math.random() * 10.0D);
/* 638 */         if (NUM2 == 0.0D)
/* 639 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 640 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.SWORD_BLACK.get())).m_41777_();
/* 641 */             _setstack.m_41764_(1);
/* 642 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 643 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 644 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 646 */         else if (NUM2 == 1.0D)
/* 647 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 648 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.SLAUGHTER_DEMON.get())).m_41777_();
/* 649 */             _setstack.m_41764_(1);
/* 650 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 651 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 652 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 654 */         else if (NUM2 == 2.0D)
/* 655 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 656 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.NAGINATA.get())).m_41777_();
/* 657 */             _setstack.m_41764_(1);
/* 658 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 659 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 660 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 662 */         else if (NUM2 == 3.0D)
/* 663 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 664 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.NYOI_STAFF.get())).m_41777_();
/* 665 */             _setstack.m_41764_(1);
/* 666 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 667 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 668 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 670 */         else if (NUM2 == 4.0D)
/* 671 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 672 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.SICKLE.get())).m_41777_();
/* 673 */             _setstack.m_41764_(1);
/* 674 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 675 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 676 */               _player.m_150109_().m_6596_(); }
/*     */              }
/* 678 */            if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 679 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.SICKLE.get())).m_41777_();
/* 680 */             _setstack.m_41764_(1);
/* 681 */             _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 682 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 683 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 685 */         else if (NUM2 == 5.0D)
/* 686 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 687 */             ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.KNIFE.get())).m_41777_();
/* 688 */             _setstack.m_41764_(1);
/* 689 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 690 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 691 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 693 */         else if (NUM2 == 6.0D)
/* 694 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 695 */             ItemStack _setstack = (new ItemStack((ItemLike)Items.f_42574_)).m_41777_();
/* 696 */             _setstack.m_41764_(1);
/* 697 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 698 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 699 */               _player.m_150109_().m_6596_(); }
/*     */              }
/* 701 */            if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 702 */             ItemStack _setstack = (new ItemStack((ItemLike)Items.f_42574_)).m_41777_();
/* 703 */             _setstack.m_41764_(1);
/* 704 */             _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 705 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 706 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 708 */         else if (NUM2 == 7.0D)
/* 709 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 710 */             ItemStack _setstack = (new ItemStack((ItemLike)Items.f_42383_)).m_41777_();
/* 711 */             _setstack.m_41764_(1);
/* 712 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 713 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 714 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 716 */         else if (NUM2 == 8.0D)
/* 717 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 718 */             ItemStack _setstack = (new ItemStack((ItemLike)Items.f_42386_)).m_41777_();
/* 719 */             _setstack.m_41764_(1);
/* 720 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 721 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 722 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 724 */         else if (NUM2 == 9.0D)
/* 725 */         { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 726 */             ItemStack _setstack = (new ItemStack((ItemLike)Items.f_42385_)).m_41777_();
/* 727 */             _setstack.m_41764_(1);
/* 728 */             _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 729 */             if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 730 */               _player.m_150109_().m_6596_(); }  }
/*     */            }
/* 732 */         else if (NUM2 == 10.0D && 
/* 733 */           entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 734 */           ItemStack _setstack = (new ItemStack((ItemLike)Items.f_42387_)).m_41777_();
/* 735 */           _setstack.m_41764_(1);
/* 736 */           _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 737 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 738 */             _player.m_150109_().m_6596_(); }
/*     */            }
/*     */       
/*     */       } 
/*     */     } 
/* 743 */     if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShibuyaEntity || entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiShinjukuEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity || entity instanceof net.mcreator.jujutsucraft.entity.SukunaPerfectEntity || entity instanceof net.mcreator.jujutsucraft.entity.JogoEntity || entity instanceof net.mcreator.jujutsucraft.entity.JogoAshEntity || entity instanceof net.mcreator.jujutsucraft.entity.MahitoEntity || entity instanceof net.mcreator.jujutsucraft.entity.DagonEntity || entity instanceof net.mcreator.jujutsucraft.entity.HanamiEntity || entity instanceof net.mcreator.jujutsucraft.entity.ChosoEntity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade22Entity || entity instanceof net.mcreator.jujutsucraft.entity.ShigemoHarutaEntity) {
/*     */ 
/*     */       
/* 746 */       place = Component.m_237115_("text.shibuya").getString();
/* 747 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2018").replace("MM", GetMonthProcedure.execute("10")).replace("dd", "31");
/* 748 */       guilt = Component.m_237115_("jujutsu.message.higuruma15").getString();
/* 749 */       entity.getPersistentData().m_128347_("kill_count", 100.0D);
/* 750 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity) {
/* 751 */       place = Component.m_237115_("text.morioka").getString();
/* 752 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2016").replace("MM", GetMonthProcedure.execute("03")).replace("dd", "■■");
/* 753 */       guilt = Component.m_237115_("jujutsu.message.higuruma14").getString().replace("[entity]", "■■■■, ■■■■");
/* 754 */       entity.getPersistentData().m_128347_("kill_count", 2.0D);
/* 755 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.ItadoriYujiEntity || entity instanceof net.mcreator.jujutsucraft.entity.NobaraKugisakiEntity) {
/* 756 */       place = Component.m_237115_("text.saitama").getString();
/* 757 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2018").replace("MM", GetMonthProcedure.execute("06")).replace("dd", "9");
/* 758 */       guilt = Component.m_237115_("jujutsu.message.higuruma14").getString().replace("[entity]", Component.m_237115_("entity.jujutsucraft.eso").getString() + ", " + Component.m_237115_("entity.jujutsucraft.eso").getString());
/* 759 */       entity.getPersistentData().m_128347_("kill_count", 2.0D);
/* 760 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.GetoSuguruCurseUserEntity) {
/* 761 */       place = Component.m_237115_("text.unknown_village1").getString();
/* 762 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2007").replace("MM", GetMonthProcedure.execute("09")).replace("dd", "9");
/* 763 */       guilt = Component.m_237115_("jujutsu.message.higuruma15").getString();
/* 764 */       entity.getPersistentData().m_128347_("kill_count", 112.0D);
/* 765 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.KenjakuEntity || ((entity
/* 766 */       .m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:group_3"))) || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade08Entity) && !(entity instanceof net.mcreator.jujutsucraft.entity.MiguelEntity) && !(entity instanceof net.mcreator.jujutsucraft.entity.MiguelDancerEntity))) {
/* 767 */       if (entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade08Entity) {
/* 768 */         place = Component.m_237115_("text.kyoto").getString();
/*     */       } else {
/* 770 */         place = (entity instanceof net.mcreator.jujutsucraft.entity.KenjakuEntity) ? (Component.m_237115_("text.shinjuku").getString() + ", " + Component.m_237115_("text.shinjuku").getString()) : Component.m_237115_("text.shinjuku").getString();
/*     */       } 
/* 772 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2017").replace("MM", GetMonthProcedure.execute("12")).replace("dd", "24");
/* 773 */       guilt = Component.m_237115_("jujutsu.message.higuruma15").getString();
/* 774 */       entity.getPersistentData().m_128347_("kill_count", 200.0D);
/*     */     }
/* 776 */     else if (entity instanceof net.mcreator.jujutsucraft.entity.HigurumaHiromiEntity || entity instanceof net.mcreator.jujutsucraft.entity.KashimoHajimeEntity || entity instanceof net.mcreator.jujutsucraft.entity.ReggieStarEntity || entity instanceof net.mcreator.jujutsucraft.entity.HazenokiEntity || entity instanceof net.mcreator.jujutsucraft.entity.HabaEntity || entity instanceof net.mcreator.jujutsucraft.entity.HanyuEntity) {
/* 777 */       place = Component.m_237115_("text.tokyo").getString();
/*     */       
/* 779 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2018").replace("MM", "11").replace("dd", "1") + "-" + Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2018").replace("MM", "11").replace("dd", "1");
/* 780 */       guilt = Component.m_237115_("jujutsu.message.higuruma15").getString();
/* 781 */       entity.getPersistentData().m_128347_("kill_count", 20.0D);
/* 782 */     } else if (entity instanceof net.mcreator.jujutsucraft.entity.IshigoriRyuEntity || entity instanceof net.mcreator.jujutsucraft.entity.UroTakakoEntity || entity instanceof net.mcreator.jujutsucraft.entity.DhruvLakdawallaEntity || entity instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade04Entity) {
/* 783 */       place = Component.m_237115_("text.miyagi").getString();
/*     */       
/* 785 */       date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2018").replace("MM", "11").replace("dd", "1") + "-" + Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "2018").replace("MM", "11").replace("dd", "1");
/* 786 */       guilt = Component.m_237115_("jujutsu.message.higuruma15").getString();
/* 787 */       entity.getPersistentData().m_128347_("kill_count", 20.0D);
/*     */     } else {
/* 789 */       registry_name = ForgeRegistries.ENTITY_TYPES.getKey(entity.m_6095_()).toString();
/* 790 */       if (registry_name.contains("cursed_spirit_grade_0")) {
/* 791 */         entity.getPersistentData().m_128347_("kill_count", Mth.m_216271_(RandomSource.m_216327_(), 10, 20));
/* 792 */       } else if (registry_name.contains("cursed_spirit_grade_1")) {
/* 793 */         entity.getPersistentData().m_128347_("kill_count", Mth.m_216271_(RandomSource.m_216327_(), 5, 10));
/* 794 */       } else if (registry_name.contains("cursed_spirit_grade_2")) {
/* 795 */         entity.getPersistentData().m_128347_("kill_count", Mth.m_216271_(RandomSource.m_216327_(), 0, 3));
/* 796 */       } else if (registry_name.contains("cursed_spirit_grade_3")) {
/* 797 */         entity.getPersistentData().m_128347_("kill_count", Mth.m_216271_(RandomSource.m_216327_(), 0, 1));
/*     */       }
/* 799 */       else if (entity.getPersistentData().m_128471_("CurseUser") || !entity.getPersistentData().m_128471_("JujutsuSorcerer")) {
/* 800 */         entity.getPersistentData().m_128347_("kill_count", Mth.m_216271_(RandomSource.m_216327_(), 0, 1));
/*     */       } 
/*     */       
/* 803 */       if (entity.getPersistentData().m_128459_("kill_count") > 0.0D) {
/* 804 */         place = "■■";
/* 805 */         date = Component.m_237115_("jujutsu.message.higuruma_date").getString().replace("yyyy", "■■■■").replace("MM", "■■").replace("dd", "■■");
/*     */ 
/*     */         
/* 808 */         guilt = (entity.getPersistentData().m_128459_("kill_count") >= 3.0D) ? Component.m_237115_("jujutsu.message.higuruma15").getString() : Component.m_237115_("jujutsu.message.higuruma14").getString().replace("[entity]", "■■■■");
/*     */       } 
/*     */     } 
/*     */     
/* 812 */     if (entity.getPersistentData().m_128459_("kill_count") > 0.0D) {
/* 813 */       entity.getPersistentData().m_128359_("crime1", Component.m_237115_("jujutsu.message.higuruma10").getString().replace("[guilt]", guilt).replace("[date]", date).replace("[place]", place));
/*     */     }
/* 815 */     JujutsucraftMod.queueServerWork(1, () -> {
/*     */           if (entity.getPersistentData().m_128459_("friend_num") != 0.0D)
/*     */             entity.getPersistentData().m_128359_("crime1", ""); 
/*     */         });
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetTagProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */