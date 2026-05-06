/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.commands.arguments.EntityAnchorArgument;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceKey;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ 
/*     */ 
/*     */ public class AICursedSpiritsFlyingAttack2Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  26 */     if (entity == null)
/*     */       return; 
/*  28 */     double z_pos = 0.0D;
/*  29 */     double y_pos = 0.0D;
/*  30 */     double x_pos = 0.0D;
/*  31 */     double y_power = 0.0D;
/*  32 */     double x_power = 0.0D;
/*  33 */     double dis = 0.0D;
/*  34 */     double yaw = 0.0D;
/*  35 */     double pitch = 0.0D;
/*  36 */     double yaw_cal = 0.0D;
/*  37 */     double pitch_cal = 0.0D;
/*  38 */     double z_power = 0.0D;
/*  39 */     double NUM1 = 0.0D;
/*  40 */     String STR1 = "";
/*  41 */     Entity owner_entity = null;
/*  42 */     boolean logic_a = false;
/*  43 */     boolean ownerExist = false;
/*  44 */     boolean teleported = false;
/*  45 */     if (LogicOwnerExistProcedure.execute(world, entity)) {
/*  46 */       ownerExist = true;
/*  47 */       owner_entity = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*     */     } 
/*  49 */     if (entity.m_9236_().m_46472_() != ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension")) && 
/*  50 */       entity.m_6084_()) {
/*  51 */       entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  52 */       if (entity.getPersistentData().m_128459_("modement_mode") == 0.0D) {
/*  53 */         if (entity.getPersistentData().m_128459_("cnt1") > 0.0D) {
/*  54 */           entity.getPersistentData().m_128347_("cnt1", -5.0D);
/*  55 */           if (ownerExist && 
/*  56 */             entity.getPersistentData().m_128459_("friend_num_worker") != 0.0D && 
/*  57 */             entity.getPersistentData().m_128459_("friend_num_worker") == owner_entity.getPersistentData().m_128459_("friend_num") && entity
/*  58 */             .getPersistentData().m_128459_("friend_num_worker") != owner_entity.getPersistentData().m_128459_("friend_num_worker")) {
/*     */             
/*  60 */             Entity _ent = entity;
/*  61 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  62 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/*  63 */                     (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {NoAI:1b}");
/*     */             }
/*     */             
/*  66 */             entity.getPersistentData().m_128347_("modement_mode", 1.0D);
/*  67 */             entity.getPersistentData().m_128347_("cnt1", 0.0D);
/*  68 */             Mob _mobEnt = (Mob)owner_entity; if ((owner_entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*  69 */               Mob mob2 = (Mob)owner_entity, mob1 = (Mob)owner_entity; x_pos = ((owner_entity instanceof Mob) ? mob2.m_5448_() : null).m_20185_() + ((owner_entity instanceof Mob) ? mob1.m_5448_() : null).m_20205_() * (Math.random() - 0.5D);
/*  70 */               mob2 = (Mob)owner_entity; mob1 = (Mob)owner_entity; y_pos = ((owner_entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((owner_entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * Math.random();
/*  71 */               mob2 = (Mob)owner_entity; mob1 = (Mob)owner_entity; z_pos = ((owner_entity instanceof Mob) ? mob2.m_5448_() : null).m_20189_() + ((owner_entity instanceof Mob) ? mob1.m_5448_() : null).m_20205_() * (Math.random() - 0.5D);
/*     */             }
/*     */             else {
/*     */               
/*  75 */               x_pos = owner_entity.m_9236_().m_45547_(new ClipContext(owner_entity.m_20299_(1.0F), owner_entity.m_20299_(1.0F).m_82549_(owner_entity.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, owner_entity)).m_82425_().m_123341_();
/*     */ 
/*     */               
/*  78 */               y_pos = owner_entity.m_9236_().m_45547_(new ClipContext(owner_entity.m_20299_(1.0F), owner_entity.m_20299_(1.0F).m_82549_(owner_entity.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, owner_entity)).m_82425_().m_123342_();
/*     */ 
/*     */               
/*  81 */               z_pos = owner_entity.m_9236_().m_45547_(new ClipContext(owner_entity.m_20299_(1.0F), owner_entity.m_20299_(1.0F).m_82549_(owner_entity.m_20252_(1.0F).m_82490_(64.0D)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, owner_entity)).m_82425_().m_123343_();
/*     */             } 
/*  83 */             x_pos += (Math.random() - 0.5D) * 2.0D;
/*  84 */             y_pos += (Math.random() - 0.5D) * 2.0D;
/*  85 */             z_pos += (Math.random() - 0.5D) * 2.0D;
/*  86 */             entity.getPersistentData().m_128379_("free", true);
/*  87 */             GetPowerForwardProcedure.execute(x_pos, y_pos, z_pos, entity);
/*  88 */             entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(x_pos, y_pos, z_pos));
/*  89 */             if (world instanceof Level) { Level _level = (Level)world;
/*  90 */               if (!_level.m_5776_()) {
/*  91 */                 _level.m_5594_(null, BlockPos.m_274561_(x, y, z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")), SoundSource.NEUTRAL, 0.5F, 1.25F);
/*     */               } else {
/*  93 */                 _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")), SoundSource.NEUTRAL, 0.5F, 1.25F, false);
/*     */               }  }
/*     */             
/*  96 */             if (entity.getPersistentData().m_128471_("Stop")) {
/*  97 */               entity.getPersistentData().m_128379_("Stop", false);
/*  98 */               entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */             }
/*     */           
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 105 */         entity.getPersistentData().m_128347_("cnt_settarget", 0.0D);
/* 106 */         if (!world.m_8055_(BlockPos.m_274561_(entity.m_20185_(), entity.m_20186_() + entity.m_20206_() * 0.5D, entity.m_20189_())).m_60815_()) {
/* 107 */           x_power = entity.getPersistentData().m_128459_("x_power") * 1.2D;
/* 108 */           y_power = entity.getPersistentData().m_128459_("y_power") * 1.2D;
/* 109 */           z_power = entity.getPersistentData().m_128459_("z_power") * 1.2D;
/* 110 */           entity.m_20256_(new Vec3(x_power, y_power, z_power));
/* 111 */           dis = Math.sqrt(x_power * x_power + y_power * y_power + z_power * z_power);
/* 112 */           dis *= 2.0D;
/* 113 */           if (dis > 1.0D) {
/* 114 */             x_power /= dis;
/* 115 */             y_power /= dis;
/* 116 */             z_power /= dis;
/*     */           } 
/* 118 */           for (int index0 = 0; index0 < (int)Math.max(Math.floor(dis), 1.0D); index0++) {
/*     */             
/* 120 */             Entity _ent = entity;
/* 121 */             _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power);
/* 122 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 123 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/* 125 */             x_pos = entity.m_20185_();
/* 126 */             y_pos = entity.m_20186_() + entity.m_20206_() * 0.5D;
/* 127 */             z_pos = entity.m_20189_();
/* 128 */             entity.getPersistentData().m_128347_("Damage", 9.0D);
/* 129 */             entity.getPersistentData().m_128347_("knockback", Math.random() * 1.0D);
/* 130 */             entity.getPersistentData().m_128347_("Range", (entity.m_20205_() * 2.0F));
/* 131 */             entity.getPersistentData().m_128347_("effect", 1.0D);
/* 132 */             RangeAttackProcedure.execute(world, x_pos, y_pos, z_pos, entity);
/* 133 */             if (world.m_8055_(BlockPos.m_274561_(x_pos, y_pos, z_pos)).m_60815_()) {
/* 134 */               entity.getPersistentData().m_128347_("cnt1", Math.max(entity.getPersistentData().m_128459_("cnt1"), 20.0D));
/* 135 */               if (world instanceof Level) { Level _level = (Level)world;
/* 136 */                 if (!_level.m_5776_()) {
/* 137 */                   _level.m_5594_(null, BlockPos.m_274561_(x_pos, y_pos, z_pos), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.hit")), SoundSource.NEUTRAL, 1.0F, 1.0F); break;
/*     */                 } 
/* 139 */                 _level.m_7785_(x_pos, y_pos, z_pos, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.hit")), SoundSource.NEUTRAL, 1.0F, 1.0F, false); }
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/* 144 */             if (entity.getPersistentData().m_128471_("Stop")) {
/* 145 */               entity.getPersistentData().m_128379_("Stop", false);
/* 146 */               entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         } else {
/* 151 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*     */         } 
/* 153 */         if (entity.getPersistentData().m_128459_("cnt1") >= 40.0D) {
/* 154 */           teleported = false;
/* 155 */           entity.getPersistentData().m_128347_("cnt1", 0.0D);
/* 156 */           entity.getPersistentData().m_128347_("cnt2", 0.0D);
/* 157 */           entity.getPersistentData().m_128347_("modement_mode", 0.0D);
/* 158 */           if (ownerExist && 
/* 159 */             entity.getPersistentData().m_128459_("friend_num_worker") != 0.0D && 
/* 160 */             owner_entity instanceof net.minecraft.world.entity.player.Player) {
/* 161 */             teleported = true;
/* 162 */             x_pos = 0.0D;
/* 163 */             y_pos = 64.0D + Math.random();
/* 164 */             z_pos = 0.0D;
/*     */             
/* 166 */             Entity entity1 = entity;
/* 167 */             if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/* 168 */               entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1
/* 169 */                     .m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1
/* 170 */                     .m_5446_(), entity1.m_9236_().m_7654_(), entity1), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run forceload add " + 
/* 171 */                   Math.round(x_pos) + " " + Math.round(z_pos) + " " + 
/* 172 */                   Math.round(x_pos) + " " + Math.round(z_pos));
/*     */             }
/*     */             
/* 175 */             NUM1 = 0.0D;
/* 176 */             for (int index1 = 0; index1 < 10000; index1++) {
/* 177 */               NUM1++;
/* 178 */               STR1 = "data_cursed_spirit_manipulation" + Math.round(NUM1);
/* 179 */               if (owner_entity.getPersistentData().m_128461_(STR1 + "_name").equals(entity.m_5446_().getString())) {
/* 180 */                 y_pos = owner_entity.getPersistentData().m_128459_(STR1); break;
/*     */               } 
/* 182 */               if (owner_entity.getPersistentData().m_128459_(STR1) == 0.0D) {
/* 183 */                 owner_entity.getPersistentData().m_128347_(STR1, y_pos);
/* 184 */                 owner_entity.getPersistentData().m_128359_(STR1 + "_name", entity.m_5446_().getString());
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/* 189 */             Entity _ent = entity;
/* 190 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 191 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), 
/* 192 */                     (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "data merge entity @s {Invulnerable:1b,PersistenceRequired:1b,NoAI:1b}");
/*     */             }
/*     */ 
/*     */ 
/*     */             
/* 197 */             _ent = entity;
/* 198 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 199 */               _ent.m_20194_().m_129892_()
/* 200 */                 .m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/* 201 */                     .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent
/* 202 */                     .m_5446_(), _ent.m_9236_().m_7654_(), _ent), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run tp @s " + x_pos + " " + y_pos + " " + z_pos);
/*     */             }
/*     */ 
/*     */             
/* 206 */             owner_entity.getPersistentData().m_128347_(STR1 + "_num", owner_entity.getPersistentData().m_128459_(STR1 + "_num") + 1.0D);
/* 207 */             owner_entity.getPersistentData().m_128379_("UpdateSkills", true);
/*     */           } 
/*     */ 
/*     */           
/* 211 */           if (!teleported && 
/* 212 */             !entity.m_9236_().m_5776_())
/* 213 */             entity.m_146870_(); 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritsFlyingAttack2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */