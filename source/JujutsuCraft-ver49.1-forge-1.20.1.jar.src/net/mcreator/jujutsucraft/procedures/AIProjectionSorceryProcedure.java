/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.EntityProjectionSorceryEntity;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class AIProjectionSorceryProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  21 */     if (entity == null)
/*     */       return; 
/*  23 */     Entity entity_a = null;
/*  24 */     boolean logic_a = false;
/*  25 */     boolean owner_exist = false;
/*  26 */     boolean move_flag = false;
/*  27 */     boolean SUCCESS = false;
/*  28 */     String STR1 = "";
/*  29 */     double y_spawn = 0.0D;
/*  30 */     double x_spawn = 0.0D;
/*  31 */     double x_pos = 0.0D;
/*  32 */     double z_pos = 0.0D;
/*  33 */     double z_spawn = 0.0D;
/*  34 */     double yaw = 0.0D;
/*  35 */     double y_power = 0.0D;
/*  36 */     double z_power = 0.0D;
/*  37 */     double CNT5 = 0.0D;
/*  38 */     double x_power = 0.0D;
/*  39 */     double loop_num = 0.0D;
/*  40 */     double y_pos = 0.0D;
/*  41 */     double pitch = 0.0D;
/*  42 */     double dis = 0.0D;
/*  43 */     for (int index0 = 0; index0 < 2; index0++) {
/*  44 */       entity.m_6842_(true);
/*  45 */       EntityProjectionSorceryEntity _datEntI = (EntityProjectionSorceryEntity)entity; if (((entity instanceof EntityProjectionSorceryEntity) ? ((Integer)_datEntI.m_20088_().m_135370_(EntityProjectionSorceryEntity.DATA_cnt_skin)).intValue() : 0) < 3)
/*  46 */       { if (entity instanceof EntityProjectionSorceryEntity) { EntityProjectionSorceryEntity _datEntSetI = (EntityProjectionSorceryEntity)entity;
/*  47 */           EntityProjectionSorceryEntity entityProjectionSorceryEntity1 = (EntityProjectionSorceryEntity)entity; _datEntSetI.m_20088_().m_135381_(EntityProjectionSorceryEntity.DATA_cnt_skin, Integer.valueOf(((entity instanceof EntityProjectionSorceryEntity) ? ((Integer)entityProjectionSorceryEntity1.m_20088_().m_135370_(EntityProjectionSorceryEntity.DATA_cnt_skin)).intValue() : 0) + 1)); }
/*     */          }
/*  49 */       else if (entity instanceof EntityProjectionSorceryEntity) { EntityProjectionSorceryEntity animatable = (EntityProjectionSorceryEntity)entity;
/*  50 */         animatable.setTexture("entity_projection_sorcery"); }
/*     */       
/*  52 */       owner_exist = LogicOwnerExistProcedure.execute(world, entity);
/*  53 */       if (owner_exist) {
/*  54 */         entity_a = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/*  55 */         if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D && entity.getPersistentData().m_128459_("NameRanged_ranged") == entity_a.getPersistentData().m_128459_("NameRanged")) {
/*  56 */           owner_exist = true;
/*     */         } else {
/*  58 */           owner_exist = false;
/*     */         } 
/*     */       } 
/*  61 */       if (entity.getPersistentData().m_128459_("NameRanged_ranged") != 0.0D) {
/*  62 */         entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  63 */         if (entity.getPersistentData().m_128459_("cnt1") <= 1.0D) {
/*  64 */           if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  65 */             entity.getPersistentData().m_128347_("x_pos2", (entity.getPersistentData().m_128459_("x_pos") - entity.m_20185_()) * 1.0D);
/*  66 */             entity.getPersistentData().m_128347_("y_pos2", (entity.getPersistentData().m_128459_("y_pos") - entity.m_20186_()) * 1.0D);
/*  67 */             entity.getPersistentData().m_128347_("z_pos2", (entity.getPersistentData().m_128459_("z_pos") - entity.m_20189_()) * 1.0D);
/*  68 */             entity.getPersistentData().m_128347_("speed", 
/*  69 */                 Math.sqrt(Math.pow(entity.getPersistentData().m_128459_("x_pos2"), 2.0D) + Math.pow(entity.getPersistentData().m_128459_("y_pos2"), 2.0D) + Math.pow(entity.getPersistentData().m_128459_("z_pos2"), 2.0D)));
/*     */           } 
/*  71 */           if (entity.getPersistentData().m_128459_("speed") > 0.0D) {
/*  72 */             if (entity.getPersistentData().m_128459_("speed") >= 1.0D) {
/*  73 */               x_power = entity.getPersistentData().m_128459_("x_pos2") / entity.getPersistentData().m_128459_("speed") * 0.2D;
/*  74 */               y_power = entity.getPersistentData().m_128459_("y_pos2") / entity.getPersistentData().m_128459_("speed") * 0.2D;
/*  75 */               z_power = entity.getPersistentData().m_128459_("z_pos2") / entity.getPersistentData().m_128459_("speed") * 0.2D;
/*     */             } else {
/*  77 */               x_power = entity.getPersistentData().m_128459_("x_pos2") * 0.2D;
/*  78 */               y_power = entity.getPersistentData().m_128459_("y_pos2") * 0.2D;
/*  79 */               z_power = entity.getPersistentData().m_128459_("z_pos2") * 0.2D;
/*     */             } 
/*  81 */             for (int index1 = 0; index1 < (int)Math.round(Math.max(entity.getPersistentData().m_128459_("speed"), 1.0D) * 5.0D) && 
/*  82 */               !world.m_8055_(BlockPos.m_274561_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power)).m_60815_(); index1++) {
/*     */ 
/*     */ 
/*     */               
/*  86 */               Entity _ent = entity;
/*  87 */               _ent.m_6021_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power);
/*  88 */               if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/*  89 */                 _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_power, entity.m_20186_() + y_power, entity.m_20189_() + z_power, _ent.m_146908_(), _ent.m_146909_()); }
/*     */             
/*     */             } 
/*     */           } 
/*     */         } 
/*  94 */         if (entity.getPersistentData().m_128459_("cnt1") % 20.0D == 19.0D) {
/*  95 */           logic_a = false;
/*  96 */           if (owner_exist && 
/*  97 */             entity_a.getPersistentData().m_128459_("skill") > 0.0D) {
/*  98 */             logic_a = true;
/*     */           }
/*     */           
/* 101 */           if (!logic_a) {
/* 102 */             if (!entity.m_9236_().m_5776_())
/* 103 */               entity.m_146870_(); 
/*     */             break;
/*     */           } 
/*     */         } 
/* 107 */         if (entity.getPersistentData().m_128459_("cnt2") == 0.0D) {
/* 108 */           entity.getPersistentData().m_128347_("cnt2", 1.0D);
/* 109 */           if (entity.getPersistentData().m_128459_("cnt5") < 20.0D) {
/* 110 */             logic_a = false;
/* 111 */             if (owner_exist) {
/* 112 */               logic_a = true;
/* 113 */               if (entity_a.getPersistentData().m_128459_("cnt3") != 0.0D) {
/* 114 */                 logic_a = false;
/*     */               }
/* 116 */               x_pos = entity_a.getPersistentData().m_128459_("x_pos");
/* 117 */               y_pos = entity_a.getPersistentData().m_128459_("y_pos");
/* 118 */               z_pos = entity_a.getPersistentData().m_128459_("z_pos");
/*     */             } 
/* 120 */             if (logic_a) {
/* 121 */               RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/* 122 */               yaw = entity.m_146908_();
/* 123 */               pitch = entity.m_146909_();
/* 124 */               loop_num = 0.0D;
/* 125 */               x_spawn = entity.m_20185_();
/* 126 */               y_spawn = entity.m_20186_();
/* 127 */               z_spawn = entity.m_20189_();
/* 128 */               CNT5 = entity.getPersistentData().m_128459_("cnt5") + 1.0D + loop_num;
/* 129 */               if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 130 */                 _level.m_7654_().m_129892_()
/* 131 */                   .m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(x_spawn, y_spawn, z_spawn), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "summon jujutsucraft:entity_projection_sorcery ~ ~ ~ {Invulnerable:1b,Team:\"" + entity
/* 132 */                     .getPersistentData().m_128461_("owner_name") + "\",NoAI:1b,Rotation:[" + yaw + "F," + pitch + "F],CustomName:'{\"text\":\"FRAME" + 
/* 133 */                     Math.round(CNT5) + "\"}',ActiveEffects:[{Id:14b,Amplifier:0b,Duration:100000,ShowParticles:0b}]}"); }
/*     */ 
/*     */               
/* 136 */               Vec3 _center = new Vec3(x_spawn, y_spawn, z_spawn);
/* 137 */               List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 138 */               for (Entity entityiterator : _entfound) {
/* 139 */                 if (entityiterator instanceof EntityProjectionSorceryEntity && 
/* 140 */                   entityiterator.getPersistentData().m_128459_("NameRanged_ranged") == 0.0D) {
/* 141 */                   entityiterator.getPersistentData().m_128347_("NameRanged_ranged", entity.getPersistentData().m_128459_("NameRanged_ranged"));
/* 142 */                   entityiterator.getPersistentData().m_128347_("cnt5", Math.round(CNT5));
/* 143 */                   entityiterator.getPersistentData().m_128347_("x_pos", x_pos);
/* 144 */                   entityiterator.getPersistentData().m_128347_("y_pos", y_pos);
/* 145 */                   entityiterator.getPersistentData().m_128347_("z_pos", z_pos);
/* 146 */                   entityiterator.getPersistentData().m_128359_("owner_name", entity.getPersistentData().m_128461_("owner_name"));
/* 147 */                   entityiterator.getPersistentData().m_128359_("OWNER_UUID", entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 148 */                   entityiterator.m_6842_(true);
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */               
/* 154 */               loop_num++;
/*     */             } else {
/* 156 */               if (!entity.m_9236_().m_5776_()) {
/* 157 */                 entity.m_146870_();
/*     */               }
/*     */               break;
/*     */             } 
/*     */           } 
/* 162 */         } else if (owner_exist && 
/* 163 */           entity_a.getPersistentData().m_128459_("cnt3") > 0.0D && 
/* 164 */           entity.getPersistentData().m_128459_("cnt5") <= entity_a.getPersistentData().m_128459_("cnt5")) {
/* 165 */           x_power = entity.m_20185_() - entity_a.m_20185_();
/* 166 */           y_power = entity.m_20186_() - entity_a.m_20186_();
/* 167 */           z_power = entity.m_20189_() - entity_a.m_20189_();
/* 168 */           dis = Math.sqrt(Math.pow(x_power, 2.0D) + Math.pow(y_power, 2.0D) + Math.pow(z_power, 2.0D));
/* 169 */           if (dis < entity.getPersistentData().m_128459_("cnt4") * 4.0D + 16.0D) {
/*     */             
/* 171 */             Entity _ent = entity_a;
/* 172 */             _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
/* 173 */             if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 174 */               _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_()); }
/*     */           
/*     */           } else {
/* 177 */             entity_a.getPersistentData().m_128347_("cnt7", 1.0D);
/*     */           } 
/* 179 */           if (!entity.m_9236_().m_5776_()) {
/* 180 */             entity.m_146870_();
/*     */           }
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */       } else {
/* 187 */         if (!entity.m_9236_().m_5776_())
/* 188 */           entity.m_146870_(); 
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIProjectionSorceryProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */