/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.entity.EntityReceiptEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.registries.Registries;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.tags.TagKey;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.entity.MobSpawnType;
/*     */ import net.minecraft.world.level.ClipContext;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.AABB;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ public class ReceiptHouseProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     boolean SUCCESS = false;
/*  28 */     double distance = 0.0D;
/*  29 */     double picth = 0.0D;
/*  30 */     double HP = 0.0D;
/*  31 */     double x_pos = 0.0D;
/*  32 */     double z_pos = 0.0D;
/*  33 */     double yaw = 0.0D;
/*  34 */     double dis = 0.0D;
/*  35 */     double NUM1 = 0.0D;
/*  36 */     double CNT6 = 0.0D;
/*  37 */     double size = 0.0D;
/*  38 */     double y_pos = 0.0D;
/*  39 */     double pitch = 0.0D;
/*  40 */     double damage = 0.0D;
/*  41 */     double x_center = 0.0D;
/*  42 */     double y_center = 0.0D;
/*  43 */     double z_center = 0.0D;
/*  44 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  45 */     entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  46 */     Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  47 */       if (entity.getPersistentData().m_128459_("cnt2") % 10.0D == 1.0D) {
/*  48 */         Mob mob1 = (Mob)entity;
/*  49 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity;
/*  50 */         mob1 = (Mob)entity; RotateEntityProcedure.execute(((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_(), ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D, ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_(), entity);
/*  51 */         entity.getPersistentData().m_128347_("yaw", entity.m_146908_());
/*  52 */         entity.getPersistentData().m_128347_("pitch", entity.m_146909_());
/*     */       } 
/*     */       
/*  55 */       Entity _ent = entity;
/*  56 */       _ent.m_146922_((float)entity.getPersistentData().m_128459_("yaw"));
/*  57 */       _ent.m_146926_((float)entity.getPersistentData().m_128459_("pitch"));
/*  58 */       _ent.m_5618_(_ent.m_146908_());
/*  59 */       _ent.m_5616_(_ent.m_146908_());
/*  60 */       _ent.f_19859_ = _ent.m_146908_();
/*  61 */       _ent.f_19860_ = _ent.m_146909_();
/*  62 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  63 */         _entity.f_20884_ = _entity.m_146908_();
/*  64 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */     
/*  68 */     size = ReturnEntitySizeProcedure.execute(entity);
/*  69 */     if (entity.getPersistentData().m_128459_("cnt1") < 4.0D) {
/*  70 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  71 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  72 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  73 */          dis = 6.0D;
/*  74 */         for (int index0 = 0; index0 < 8; index0++) {
/*  75 */           x_center = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  76 */           y_center = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  77 */           z_center = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*     */           
/*  79 */           Vec3 _center = new Vec3(x_center, y_center, z_center);
/*  80 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(6.0D), e -> true);
/*  81 */           for (Entity entityiterator : _entfound) {
/*  82 */             if (entity != entityiterator && 
/*  83 */               LogicAttackProcedure.execute(world, entity, entityiterator) && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/*  84 */               SUCCESS = true;
/*  85 */               x_center = entityiterator.m_20185_();
/*  86 */               y_center = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/*  87 */               z_center = entityiterator.m_20189_();
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */           
/*  93 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/*  96 */           dis += 6.0D;
/*     */         } 
/*  98 */         entity.getPersistentData().m_128347_("x_pos", x_center);
/*  99 */         entity.getPersistentData().m_128347_("y_pos", y_center);
/* 100 */         entity.getPersistentData().m_128347_("z_pos", z_center);
/* 101 */         yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/* 102 */         pitch = Math.toRadians(entity.m_146909_());
/* 103 */         distance = 3.0D * size;
/* 104 */         x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(pitch) * distance;
/* 105 */         y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(pitch) * -1.0D * distance;
/* 106 */         z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(pitch) * distance;
/* 107 */         if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 108 */           Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_RECEIPT.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 109 */           if (entityinstance != null) {
/* 110 */             entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 111 */             SetRangedAmmoProcedure.execute(entity, entityinstance);
/* 112 */             RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entityinstance);
/* 113 */             entityinstance.getPersistentData().m_128347_("x_pos", entity.getPersistentData().m_128459_("x_pos"));
/* 114 */             entityinstance.getPersistentData().m_128347_("y_pos", entity.getPersistentData().m_128459_("y_pos"));
/* 115 */             entityinstance.getPersistentData().m_128347_("z_pos", entity.getPersistentData().m_128459_("z_pos"));
/* 116 */             if (entityinstance instanceof EntityReceiptEntity) { EntityReceiptEntity _datEntSetI = (EntityReceiptEntity)entityinstance;
/* 117 */               _datEntSetI.m_20088_().m_135381_(EntityReceiptEntity.DATA_mode, Integer.valueOf(15)); }
/* 118 */              _serverLevel.m_7967_(entityinstance);
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } else {
/* 123 */       entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 124 */       if (entity.getPersistentData().m_128459_("cnt3") > 0.0D)
/* 125 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReceiptHouseProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */