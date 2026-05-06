/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.core.particles.ParticleOptions;
/*     */ import net.minecraft.core.particles.ParticleTypes;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceKey;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class GetoCancelTechniqueProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  22 */     if (entity == null)
/*     */       return; 
/*  24 */     boolean logic_a = false;
/*  25 */     double z_pos = 0.0D;
/*  26 */     double y_pos = 0.0D;
/*  27 */     double x_pos = 0.0D;
/*  28 */     double y_power = 0.0D;
/*  29 */     double x_power = 0.0D;
/*  30 */     double dis = 0.0D;
/*  31 */     double yaw = 0.0D;
/*  32 */     double pitch = 0.0D;
/*  33 */     double yaw_cal = 0.0D;
/*  34 */     double pitch_cal = 0.0D;
/*  35 */     double z_power = 0.0D;
/*  36 */     double NUM1 = 0.0D;
/*  37 */     String STR1 = "";
/*  38 */     String entity_name = "";
/*  39 */     if (entity.getPersistentData().m_128459_("friend_num") != 0.0D && entity.m_9236_().m_46472_() != ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension"))) {
/*  40 */       x_pos = 0.0D;
/*  41 */       z_pos = 0.0D;
/*     */       
/*  43 */       Entity _ent = entity;
/*  44 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  45 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent
/*  46 */               .m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent
/*  47 */               .m_9236_().m_7654_(), _ent), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run forceload add " + 
/*  48 */             Math.round(x_pos) + " " + Math.round(z_pos) + " " + Math.round(x_pos) + " " + Math.round(z_pos));
/*     */       }
/*     */       
/*  51 */       logic_a = false;
/*     */       
/*  53 */       Vec3 _center = new Vec3(x, y, z);
/*  54 */       List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(128.0D), e -> true);
/*  55 */       for (Entity entityiterator : _entfound) {
/*  56 */         if (entity != entityiterator && 
/*  57 */           entityiterator.getPersistentData().m_128471_("CursedSpirit") && 
/*  58 */           !(entityiterator instanceof net.minecraft.world.entity.player.Player) && entityiterator.m_6084_() && entity.getPersistentData().m_128459_("friend_num") == entityiterator.getPersistentData().m_128459_("friend_num_worker") && entityiterator
/*  59 */           .getPersistentData().m_128461_("OWNER_UUID").equals(entity.m_20149_()) && entityiterator.getPersistentData().m_128459_("select") == 0.0D) {
/*  60 */           entity_name = entityiterator.m_5446_().getString();
/*  61 */           logic_a = true;
/*  62 */           NUM1 = 0.0D;
/*  63 */           for (int index0 = 0; index0 < 10000; index0++) {
/*  64 */             NUM1++;
/*  65 */             STR1 = "data_cursed_spirit_manipulation" + Math.round(NUM1);
/*  66 */             if (entity.getPersistentData().m_128461_(STR1 + "_name").equals(entityiterator.m_5446_().getString())) {
/*  67 */               y_pos = entity.getPersistentData().m_128459_(STR1); break;
/*     */             } 
/*  69 */             if (entity.getPersistentData().m_128459_(STR1) == 0.0D) {
/*  70 */               y_pos = 64.0D + 64.0D * Math.random();
/*  71 */               entity.getPersistentData().m_128347_(STR1, y_pos);
/*  72 */               entity.getPersistentData().m_128359_(STR1 + "_name", entityiterator.m_5446_().getString());
/*     */               break;
/*     */             } 
/*     */           } 
/*  76 */           if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  77 */             _level.m_8767_((ParticleOptions)ParticleTypes.f_123765_, entityiterator.m_20185_(), entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D, entityiterator.m_20189_(), 20, 0.5D, 0.5D, 0.5D, 0.0D); }
/*     */           
/*  79 */           Entity entity1 = entityiterator;
/*  80 */           if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  81 */             entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/*  82 */                   (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "data merge entity @s {Invulnerable:1b,PersistenceRequired:1b,NoAI:1b}");
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*  87 */           entity1 = entityiterator;
/*  88 */           if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  89 */             entity1.m_20194_().m_129892_()
/*  90 */               .m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1
/*  91 */                   .m_20182_(), entity1.m_20155_(), (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1
/*  92 */                   .m_5446_(), entity1.m_9236_().m_7654_(), entity1), "execute in jujutsucraft:cursed_spirit_manipulation_dimension run tp @s " + x_pos + " " + y_pos + " " + z_pos);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 102 */       if (logic_a) {
/* 103 */         LevelAccessor levelAccessor; entity.getPersistentData().m_128347_(STR1 + "_num", 0.0D);
/* 104 */         if (world instanceof ServerLevel) { ServerLevel _origLevel = (ServerLevel)world;
/* 105 */           LevelAccessor _worldorig = world;
/* 106 */           ServerLevel serverLevel1 = _origLevel.m_7654_().m_129880_(ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation("jujutsucraft:cursed_spirit_manipulation_dimension")));
/* 107 */           if (serverLevel1 != null) {
/*     */             
/* 109 */             Vec3 vec3 = new Vec3(x_pos, y_pos, z_pos);
/* 110 */             List<Entity> list = serverLevel1.m_6443_(Entity.class, (new AABB(vec3, vec3)).m_82400_(0.5D), e -> true);
/* 111 */             for (Entity entityiterator : list) {
/* 112 */               if (entity_name.equals(entityiterator.m_5446_().getString()) && entityiterator.m_6084_() && entity.getPersistentData().m_128459_("friend_num") == entityiterator.getPersistentData().m_128459_("friend_num")) {
/* 113 */                 entity.getPersistentData().m_128347_(STR1 + "_num", entity.getPersistentData().m_128459_(STR1 + "_num") + 1.0D);
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 118 */           levelAccessor = _worldorig; }
/*     */ 
/*     */         
/* 121 */         boolean _setval = true;
/* 122 */         entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */               capability.noChangeTechnique = _setval;
/*     */               
/*     */               capability.syncPlayerVariables(entity);
/*     */             });
/* 127 */         KeyChangeTechniqueOnKeyPressedProcedure.execute(levelAccessor, x, y, z, entity);
/*     */       } else {
/* 129 */         entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       } 
/*     */     } else {
/* 132 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */     } 
/* 134 */     if (!entity.getPersistentData().m_128471_("PRESS_Z"))
/* 135 */       entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetoCancelTechniqueProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */