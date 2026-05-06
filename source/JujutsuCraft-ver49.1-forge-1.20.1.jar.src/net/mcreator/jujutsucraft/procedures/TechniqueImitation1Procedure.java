/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.nbt.CompoundTag;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.effect.MobEffects;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TechniqueImitation1Procedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*  24 */     if (entity == null)
/*     */       return; 
/*  26 */     double dis = 0.0D;
/*  27 */     double x_pos = 0.0D;
/*  28 */     double y_pos = 0.0D;
/*  29 */     double z_pos = 0.0D;
/*  30 */     double yaw = 0.0D;
/*  31 */     double picth = 0.0D;
/*  32 */     double yaw2 = 0.0D;
/*  33 */     double pitch2 = 0.0D;
/*  34 */     double HP = 0.0D;
/*  35 */     boolean logic_a = false;
/*  36 */     boolean pitch = false;
/*  37 */     boolean StrongEnemy = false;
/*  38 */     if (entity instanceof net.minecraft.world.entity.player.Player) {
/*     */       
/*  40 */       Entity _ent = entity;
/*  41 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  42 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  43 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "give @s jujutsucraft:loudspeaker");
/*     */       }
/*     */       
/*  46 */       entity.getPersistentData().m_128347_("skill", 0.0D);
/*     */       
/*  48 */       boolean _setval = true;
/*  49 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*     */             capability.noChangeTechnique = _setval;
/*     */             
/*     */             capability.syncPlayerVariables(entity);
/*     */           });
/*  54 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*     */     } else {
/*  56 */       entity.getPersistentData().m_128347_("cnt4", entity.getPersistentData().m_128459_("cnt4") + 1.0D);
/*  57 */       if (entity.getPersistentData().m_128459_("cnt4") == 1.0D) {
/*  58 */         LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() != JujutsucraftModItems.LOUDSPEAKER.get()) {
/*  59 */           if (entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaEntity || entity instanceof net.mcreator.jujutsucraft.entity.OkkotsuYutaCullingGameEntity) {
/*  60 */             LivingEntity livingEntity1 = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity1.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.SWORD_OKKOTSU_YUTA.get()) {
/*  61 */               LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41720_() == ItemStack.f_41583_.m_41720_()) {
/*     */                 
/*  63 */                 Entity entity1 = entity;
/*  64 */                 if (!entity1.m_9236_().m_5776_() && entity1.m_20194_() != null) {
/*  65 */                   entity1.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, entity1.m_20182_(), entity1.m_20155_(), 
/*  66 */                         (entity1.m_9236_() instanceof ServerLevel) ? (ServerLevel)entity1.m_9236_() : null, 4, entity1.m_7755_().getString(), entity1.m_5446_(), entity1.m_9236_().m_7654_(), entity1), "item replace entity @s armor.head with jujutsucraft:sword_okkotsu_yuta");
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/*  71 */                 LivingEntity livingEntity2 = (LivingEntity)entity; CompoundTag _nbtTag = ((entity instanceof LivingEntity) ? livingEntity2.m_21205_() : ItemStack.f_41583_).m_41783_();
/*  72 */                 if (_nbtTag != null) {
/*  73 */                   LivingEntity livingEntity3 = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity3.m_6844_(EquipmentSlot.HEAD) : ItemStack.f_41583_).m_41751_(_nbtTag.m_6426_());
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/*  79 */           Entity _ent = entity;
/*  80 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/*  81 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/*  82 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "item replace entity @s weapon.mainhand with jujutsucraft:loudspeaker");
/*     */           }
/*     */           
/*  85 */           LivingEntity livingEntity = (LivingEntity)entity; ((entity instanceof LivingEntity) ? livingEntity.m_21205_() : ItemStack.f_41583_).m_41784_().m_128379_("Used", true);
/*     */         } 
/*     */       } 
/*  88 */       if (entity.getPersistentData().m_128459_("cnt4") < 4.0D && 
/*  89 */         GetDistanceProcedure.execute(entity) < 16.0D) {
/*  90 */         Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  91 */           Mob mob1 = (Mob)entity; x_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_();
/*  92 */           Mob mob2 = (Mob)entity; mob1 = (Mob)entity; y_pos = ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D;
/*  93 */           mob1 = (Mob)entity; z_pos = ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_();
/*  94 */           RotateEntityProcedure.execute(x_pos, y_pos, z_pos, entity);
/*     */         } 
/*  96 */         entity.getPersistentData().m_128347_("x_power", (entity.m_20154_()).f_82479_ * 3.0D);
/*  97 */         entity.getPersistentData().m_128347_("y_power", (entity.m_20154_()).f_82480_ * 3.0D);
/*  98 */         entity.getPersistentData().m_128347_("z_power", (entity.m_20154_()).f_82481_ * 3.0D);
/*  99 */         GetPowerFixProcedure.execute(entity);
/* 100 */         entity.m_20256_(new Vec3(entity.getPersistentData().m_128459_("x_power") * -0.4D, 0.4D, entity.getPersistentData().m_128459_("z_power") * -0.4D));
/* 101 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 102 */           _entity.m_21195_(MobEffects.f_19596_); }
/*     */       
/*     */       } 
/* 105 */       if (entity.getPersistentData().m_128459_("cnt4") > 10.0D && 
/* 106 */         entity.getPersistentData().m_128459_("cnt5") == 0.0D) {
/* 107 */         entity.getPersistentData().m_128347_("cnt5", 1.0D);
/* 108 */         for (int index0 = 0; index0 < 128; ) {
/* 109 */           entity.getPersistentData().m_128347_("skill", (305L + Math.round(Math.random() * 4.0D)));
/* 110 */           if (entity.getPersistentData().m_128459_("skill") == 307.0D && 
/* 111 */             Math.random() < 0.9D)
/*     */             index0++; 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueImitation1Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */