/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.resources.ResourceKey;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GetoHappySetProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  30 */     if (entity == null)
/*     */       return; 
/*  32 */     ItemStack ITEM1 = ItemStack.f_41583_;
/*  33 */     String STR1 = "";
/*  34 */     String Name = "";
/*  35 */     Entity getEntity = null;
/*  36 */     boolean SUCCESS = false;
/*  37 */     boolean Friend = false;
/*  38 */     boolean logic_a = false;
/*  39 */     boolean break_loop = false;
/*  40 */     double x_pos = 0.0D;
/*  41 */     double y_pos = 0.0D;
/*  42 */     double z_pos = 0.0D;
/*  43 */     double NUM1 = 0.0D;
/*  44 */     double NUM2 = 0.0D;
/*  45 */     double NUM3 = 0.0D;
/*  46 */     double pitch = 0.0D;
/*  47 */     double yaw = 0.0D;
/*  48 */     double mode = 0.0D;
/*  49 */     double loop_num = 0.0D;
/*  50 */     if (entity instanceof net.minecraft.world.entity.player.Player && entity.m_9236_().m_46472_() != ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension"))) {
/*  51 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  52 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*     */         
/*  54 */         Entity _ent = entity;
/*  55 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  56 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  57 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run forceload add 0 0 0 0");
/*     */         }
/*     */ 
/*     */         
/*  61 */         if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/*  62 */           entity.getPersistentData().m_128347_("friend_num", Math.random());
/*     */         }
/*     */       } else {
/*  65 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  66 */         pitch = Math.toRadians(entity.m_146909_());
/*  67 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * (1.0F + entity.m_20205_());
/*  68 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * (1.0F + entity.m_20205_());
/*  69 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * (1.0F + entity.m_20205_());
/*  70 */         mode = entity.getPersistentData().m_128459_("skill") - 1816.0D;
/*  71 */         entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  72 */         if (entity.getPersistentData().m_128459_("cnt4") == 0.0D) {
/*     */           while (true) {
/*  74 */             loop_num = 0.0D;
/*  75 */             if (entity.getPersistentData().m_128459_("cnt3") == 6.0D && mode == 2.0D) {
/*  76 */               loop_num = 20.0D;
/*  77 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 8.0D && mode == 1.0D) {
/*  78 */               loop_num = 8.0D;
/*  79 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 10.0D && mode == 1.0D) {
/*  80 */               loop_num = 8.0D;
/*  81 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 11.0D && mode == 2.0D) {
/*  82 */               loop_num = 4.0D;
/*  83 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 12.0D && (mode == 1.0D || mode == 3.0D)) {
/*  84 */               loop_num = 4.0D;
/*  85 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 13.0D && (mode == 1.0D || mode == 2.0D)) {
/*  86 */               loop_num = 8.0D;
/*  87 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 14.0D && mode == 2.0D) {
/*  88 */               loop_num = 20.0D;
/*  89 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 15.0D && mode == 3.0D) {
/*  90 */               loop_num = 20.0D;
/*  91 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 17.0D && mode == 1.0D) {
/*  92 */               loop_num = 20.0D;
/*  93 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 18.0D && mode == 2.0D) {
/*  94 */               loop_num = 20.0D;
/*  95 */             } else if (entity.getPersistentData().m_128459_("cnt3") > 18.0D) {
/*  96 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/*  97 */               entity.getPersistentData().m_128347_("cnt3", 0.0D);
/*  98 */               entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*     */               break;
/*     */             } 
/* 101 */             if (entity.getPersistentData().m_128459_("cnt2") > loop_num) {
/* 102 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 103 */               entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D); continue;
/*     */             } 
/* 105 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 106 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 107 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_3" + 
/* 108 */                   Math.round(entity.getPersistentData().m_128459_("cnt3"))); }
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 113 */         if (entity.getPersistentData().m_128459_("cnt4") == 1.0D) {
/*     */           while (true) {
/* 115 */             loop_num = 0.0D;
/* 116 */             if (entity.getPersistentData().m_128459_("cnt3") == 3.0D && mode == 1.0D) {
/* 117 */               loop_num = 2.0D;
/* 118 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 4.0D && mode == 1.0D) {
/* 119 */               loop_num = 4.0D;
/* 120 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 5.0D && mode == 3.0D) {
/* 121 */               loop_num = 4.0D;
/* 122 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 9.0D && mode == 2.0D) {
/* 123 */               loop_num = 4.0D;
/* 124 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 10.0D && mode == 3.0D) {
/* 125 */               loop_num = 2.0D;
/* 126 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 11.0D && mode == 2.0D) {
/* 127 */               loop_num = 2.0D;
/* 128 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 12.0D && (mode == 1.0D || mode == 2.0D || mode == 3.0D)) {
/* 129 */               loop_num = 4.0D;
/* 130 */             } else if (entity.getPersistentData().m_128459_("cnt3") > 12.0D) {
/* 131 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 132 */               entity.getPersistentData().m_128347_("cnt3", 0.0D);
/* 133 */               entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*     */               break;
/*     */             } 
/* 136 */             if (entity.getPersistentData().m_128459_("cnt2") > loop_num) {
/* 137 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 138 */               entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D); continue;
/*     */             } 
/* 140 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 141 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 142 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_2" + 
/* 143 */                   Math.round(entity.getPersistentData().m_128459_("cnt3"))); }
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 148 */         if (entity.getPersistentData().m_128459_("cnt4") == 2.0D) {
/*     */           while (true) {
/* 150 */             loop_num = 0.0D;
/* 151 */             if (entity.getPersistentData().m_128459_("cnt3") == 1.0D && (mode == 1.0D || mode == 2.0D)) {
/* 152 */               loop_num = 1.0D;
/* 153 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 2.0D && mode == 2.0D) {
/* 154 */               loop_num = 1.0D;
/* 155 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 3.0D && mode == 1.0D) {
/* 156 */               loop_num = 1.0D;
/* 157 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 5.0D && (mode == 1.0D || mode == 2.0D)) {
/* 158 */               loop_num = 1.0D;
/* 159 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 6.0D && mode == 3.0D) {
/* 160 */               loop_num = 1.0D;
/* 161 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 8.0D && mode == 1.0D) {
/* 162 */               loop_num = 1.0D;
/* 163 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 9.0D && mode == 1.0D) {
/* 164 */               loop_num = 1.0D;
/* 165 */             } else if (entity.getPersistentData().m_128459_("cnt3") > 12.0D) {
/* 166 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 167 */               entity.getPersistentData().m_128347_("cnt3", 0.0D);
/* 168 */               entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*     */               break;
/*     */             } 
/* 171 */             if (entity.getPersistentData().m_128459_("cnt2") > loop_num) {
/* 172 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 173 */               entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D); continue;
/*     */             } 
/* 175 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 176 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 177 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_1" + 
/* 178 */                   Math.round(entity.getPersistentData().m_128459_("cnt3"))); }
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 183 */         if (entity.getPersistentData().m_128459_("cnt4") == 3.0D) {
/*     */           while (true) {
/* 185 */             loop_num = 0.0D;
/* 186 */             if (entity.getPersistentData().m_128459_("cnt3") == 3.0D && mode == 2.0D) {
/* 187 */               loop_num = 1.0D;
/* 188 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 4.0D && mode == 3.0D) {
/* 189 */               loop_num = 1.0D;
/* 190 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 5.0D && mode == 3.0D) {
/* 191 */               loop_num = 1.0D;
/* 192 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 6.0D && mode == 3.0D) {
/* 193 */               loop_num = 1.0D;
/* 194 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 7.0D && mode == 3.0D) {
/* 195 */               loop_num = 1.0D;
/* 196 */             } else if (entity.getPersistentData().m_128459_("cnt3") == 8.0D && mode == 2.0D) {
/* 197 */               loop_num = 1.0D;
/* 198 */             } else if (entity.getPersistentData().m_128459_("cnt3") > 12.0D) {
/* 199 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 200 */               entity.getPersistentData().m_128347_("cnt3", 0.0D);
/* 201 */               entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*     */               break;
/*     */             } 
/* 204 */             if (entity.getPersistentData().m_128459_("cnt2") > loop_num) {
/* 205 */               entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 206 */               entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D); continue;
/*     */             } 
/* 208 */             if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 209 */               _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_pos, y_pos, z_pos), Vec2.f_82462_, _level, 4, "", 
/* 210 */                     (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:cursed_spirit_grade_0" + 
/* 211 */                   Math.round(entity.getPersistentData().m_128459_("cnt3"))); }
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/* 217 */         Vec3 _center = new Vec3(x_pos, y_pos, z_pos);
/* 218 */         List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 219 */         for (Entity entityiterator : _entfound) {
/* 220 */           if (entity != entityiterator && 
/* 221 */             entityiterator.getPersistentData().m_128471_("CursedSpirit") && entityiterator.getPersistentData().m_128459_("friend_num") == 0.0D) {
/* 222 */             getEntity = entityiterator;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */         
/* 228 */         if (getEntity instanceof net.minecraft.world.entity.LivingEntity) {
/* 229 */           LevelAccessor levelAccessor; Name = getEntity.m_5446_().getString().equals("") ? "No Name" : getEntity.m_5446_().getString();
/* 230 */           y_pos = 64.0D + Math.random() * 64.0D;
/* 231 */           NUM1 = 0.0D;
/* 232 */           for (int index4 = 0; index4 < 10000; index4++) {
/* 233 */             NUM1++;
/* 234 */             STR1 = "data_cursed_spirit_manipulation" + Math.round(NUM1);
/* 235 */             if (entity.getPersistentData().m_128459_(STR1) == 0.0D)
/*     */               break; 
/* 237 */             if (entity.getPersistentData().m_128461_(STR1 + "_name").equals(Name)) {
/* 238 */               y_pos = entity.getPersistentData().m_128459_(STR1);
/*     */               break;
/*     */             } 
/*     */           } 
/* 242 */           entity.getPersistentData().m_128347_(STR1, y_pos);
/* 243 */           entity.getPersistentData().m_128359_(STR1 + "_name", Name);
/* 244 */           getEntity.getPersistentData().m_128359_("owner_name_data", entity.m_5446_().getString());
/* 245 */           getEntity.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 246 */           getEntity.getPersistentData().m_128347_("friend_num", entity.getPersistentData().m_128459_("friend_num"));
/* 247 */           getEntity.getPersistentData().m_128347_("friend_num_worker", entity.getPersistentData().m_128459_("friend_num"));
/*     */           
/* 249 */           Entity _ent = getEntity;
/* 250 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 251 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 252 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Invulnerable:1b,PersistenceRequired:1b,NoAI:1b}");
/*     */           }
/*     */ 
/*     */           
/* 256 */           _ent = getEntity;
/* 257 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 258 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 259 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run tp @s 0 " + y_pos + " 0");
/*     */           }
/*     */           
/* 262 */           if (world instanceof ServerLevel) { ServerLevel _origLevel = (ServerLevel)world;
/* 263 */             LevelAccessor _worldorig = world;
/* 264 */             ServerLevel serverLevel1 = _origLevel.m_7654_().m_129880_(ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension")));
/* 265 */             if (serverLevel1 != null) {
/* 266 */               entity.getPersistentData().m_128347_(STR1 + "_num", 0.0D);
/*     */               
/* 268 */               Vec3 vec3 = new Vec3(0.0D, y_pos, 0.0D);
/* 269 */               List<Entity> list = serverLevel1.m_6443_(Entity.class, (new AABB(vec3, vec3)).m_82400_(0.5D), e -> true);
/* 270 */               for (Entity entityiterator : list) {
/* 271 */                 if (entity != entityiterator && 
/* 272 */                   Name.equals(entityiterator.m_5446_().getString()) && entityiterator.m_6084_() && entity
/* 273 */                   .getPersistentData().m_128459_("friend_num") == entityiterator.getPersistentData().m_128459_("friend_num_worker")) {
/* 274 */                   entity.getPersistentData().m_128347_(STR1 + "_num", entity.getPersistentData().m_128459_(STR1 + "_num") + 1.0D);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */ 
/*     */             
/* 280 */             levelAccessor = _worldorig; }
/*     */ 
/*     */           
/* 283 */           boolean _setval = true;
/* 284 */           entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */                 capability.noChangeTechnique = _setval;
/*     */                 
/*     */                 capability.syncPlayerVariables(entity);
/*     */               });
/* 289 */           KeyChangeTechniqueOnKeyPressedProcedure.execute(levelAccessor, x, y, z, entity);
/* 290 */           if (levelAccessor instanceof Level) { Level _level = (Level)levelAccessor;
/* 291 */             if (!_level.m_5776_()) {
/* 292 */               _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.burp")), SoundSource.NEUTRAL, 1.0F, 0.5F);
/*     */             } else {
/* 294 */               _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.player.burp")), SoundSource.NEUTRAL, 1.0F, 0.5F, false);
/*     */             }  }
/*     */         
/*     */         } else {
/* 298 */           entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 302 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetoHappySetProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */