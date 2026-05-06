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
/*     */ public class ReceiptKitchenKnifeProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*  25 */     if (entity == null)
/*     */       return; 
/*  27 */     boolean SUCCESS = false;
/*  28 */     double distance = 0.0D;
/*  29 */     double picth = 0.0D;
/*  30 */     double z_center = 0.0D;
/*  31 */     double HP = 0.0D;
/*  32 */     double x_pos = 0.0D;
/*  33 */     double z_pos = 0.0D;
/*  34 */     double y_center = 0.0D;
/*  35 */     double yaw = 0.0D;
/*  36 */     double dis = 0.0D;
/*  37 */     double NUM1 = 0.0D;
/*  38 */     double x_center = 0.0D;
/*  39 */     double size = 0.0D;
/*  40 */     double y_pos = 0.0D;
/*  41 */     double pitch = 0.0D;
/*  42 */     double damage = 0.0D;
/*  43 */     double yaw_1 = 0.0D;
/*  44 */     double pitch_1 = 0.0D;
/*  45 */     entity.getPersistentData().m_128347_("cnt1", entity.getPersistentData().m_128459_("cnt1") + 1.0D);
/*  46 */     entity.getPersistentData().m_128347_("cnt2", entity.getPersistentData().m_128459_("cnt2") + 1.0D);
/*  47 */     Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof LivingEntity) {
/*  48 */       if (entity.getPersistentData().m_128459_("cnt2") % 10.0D == 1.0D) {
/*  49 */         Mob mob1 = (Mob)entity;
/*  50 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity;
/*  51 */         mob1 = (Mob)entity; RotateEntityProcedure.execute(((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_(), ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D, ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_(), entity);
/*  52 */         entity.getPersistentData().m_128347_("yaw", entity.m_146908_());
/*  53 */         entity.getPersistentData().m_128347_("pitch", entity.m_146909_());
/*     */       } 
/*     */       
/*  56 */       Entity _ent = entity;
/*  57 */       _ent.m_146922_((float)entity.getPersistentData().m_128459_("yaw"));
/*  58 */       _ent.m_146926_((float)entity.getPersistentData().m_128459_("pitch"));
/*  59 */       _ent.m_5618_(_ent.m_146908_());
/*  60 */       _ent.m_5616_(_ent.m_146908_());
/*  61 */       _ent.f_19859_ = _ent.m_146908_();
/*  62 */       _ent.f_19860_ = _ent.m_146909_();
/*  63 */       if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/*  64 */         _entity.f_20884_ = _entity.m_146908_();
/*  65 */         _entity.f_20886_ = _entity.m_146908_(); }
/*     */     
/*     */     } 
/*     */     
/*  69 */     size = ReturnEntitySizeProcedure.execute(entity);
/*  70 */     yaw = Math.toRadians((entity.m_146908_() + 90.0F));
/*  71 */     picth = Math.toRadians(entity.m_146909_());
/*  72 */     distance = (1.0F + entity.m_20205_());
/*  73 */     x_pos = entity.m_20185_() + Math.cos(yaw) * Math.cos(picth) * distance;
/*  74 */     y_pos = entity.m_20186_() + entity.m_20206_() * 0.75D + Math.sin(picth) * -1.0D * distance;
/*  75 */     z_pos = entity.m_20189_() + Math.sin(yaw) * Math.cos(picth) * distance;
/*  76 */     if (entity.getPersistentData().m_128459_("cnt1") < 4.0D) {
/*  77 */       if (entity.getPersistentData().m_128459_("cnt1") == 1.0D) {
/*  78 */         if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/*  79 */           _entity.m_21011_(InteractionHand.MAIN_HAND, true); }
/*  80 */          dis = 6.0D;
/*  81 */         for (int index0 = 0; index0 < 8; index0++) {
/*  82 */           x_center = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
/*  83 */           y_center = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
/*  84 */           z_center = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0F), entity.m_20299_(1.0F).m_82549_(entity.m_20252_(1.0F).m_82490_(dis)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
/*     */           
/*  86 */           Vec3 _center = new Vec3(x_center, y_center, z_center);
/*  87 */           List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(6.0D), e -> true);
/*  88 */           for (Entity entityiterator : _entfound) {
/*  89 */             if (entity != entityiterator && 
/*  90 */               LogicAttackProcedure.execute(world, entity, entityiterator) && !entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:ranged_ammo")))) {
/*  91 */               SUCCESS = true;
/*  92 */               x_center = entityiterator.m_20185_();
/*  93 */               y_center = entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D;
/*  94 */               z_center = entityiterator.m_20189_();
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */           
/* 100 */           if (SUCCESS) {
/*     */             break;
/*     */           }
/* 103 */           dis += 6.0D;
/*     */         } 
/* 105 */         entity.getPersistentData().m_128347_("x_pos", x_center);
/* 106 */         entity.getPersistentData().m_128347_("y_pos", y_center);
/* 107 */         entity.getPersistentData().m_128347_("z_pos", z_center);
/* 108 */         yaw_1 = entity.m_146908_();
/* 109 */         pitch_1 = entity.m_146909_();
/* 110 */         RotateEntityProcedure.execute(entity.getPersistentData().m_128459_("x_pos"), entity.getPersistentData().m_128459_("y_pos"), entity.getPersistentData().m_128459_("z_pos"), entity);
/* 111 */         distance = 6.0D * size * 0.5D;
/* 112 */         NUM1 = 0.0D;
/* 113 */         for (int index1 = 0; index1 < 5; index1++) {
/* 114 */           if (NUM1 == 4.0D) {
/* 115 */             x_center = x_pos;
/* 116 */             y_center = y_pos;
/* 117 */             z_center = z_pos;
/*     */           } else {
/* 119 */             if (NUM1 == 2.0D) {
/* 120 */               yaw += Math.toRadians(180.0D);
/*     */             }
/* 122 */             pitch = (NUM1 >= 1.0D && NUM1 <= 2.0D) ? -45.0D : 0.0D;
/* 123 */             x_center = x_pos + Math.cos(yaw + Math.toRadians(90.0D)) * Math.cos(picth) * distance;
/* 124 */             y_center = y_pos + Math.sin(pitch) * -1.0D * distance;
/* 125 */             z_center = z_pos + Math.sin(yaw + Math.toRadians(90.0D)) * Math.cos(picth) * distance;
/*     */           } 
/* 127 */           if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 128 */             Entity entityinstance = ((EntityType)JujutsucraftModEntities.ENTITY_RECEIPT.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_center, y_center, z_center), MobSpawnType.MOB_SUMMONED, false, false);
/* 129 */             if (entityinstance != null) {
/* 130 */               entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 131 */               SetRangedAmmoProcedure.execute(entity, entityinstance);
/*     */               
/* 133 */               Entity entity1 = entityinstance;
/* 134 */               entity1.m_146922_(entity.m_146908_());
/* 135 */               entity1.m_146926_(entity.m_146909_());
/* 136 */               entity1.m_5618_(entity1.m_146908_());
/* 137 */               entity1.m_5616_(entity1.m_146908_());
/* 138 */               entity1.f_19859_ = entity1.m_146908_();
/* 139 */               entity1.f_19860_ = entity1.m_146909_();
/* 140 */               if (entity1 instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity1;
/* 141 */                 _entity.f_20884_ = _entity.m_146908_();
/* 142 */                 _entity.f_20886_ = _entity.m_146908_(); }
/*     */ 
/*     */               
/* 145 */               if (entityinstance instanceof EntityReceiptEntity) { EntityReceiptEntity _datEntSetI = (EntityReceiptEntity)entityinstance;
/* 146 */                 _datEntSetI.m_20088_().m_135381_(EntityReceiptEntity.DATA_mode, Integer.valueOf(1)); }
/* 147 */                _serverLevel.m_7967_(entityinstance);
/*     */             }  }
/*     */           
/* 150 */           NUM1++;
/*     */         } 
/*     */         
/* 153 */         Entity _ent = entity;
/* 154 */         _ent.m_146922_((float)yaw_1);
/* 155 */         _ent.m_146926_((float)pitch_1);
/* 156 */         _ent.m_5618_(_ent.m_146908_());
/* 157 */         _ent.m_5616_(_ent.m_146908_());
/* 158 */         _ent.f_19859_ = _ent.m_146908_();
/* 159 */         _ent.f_19860_ = _ent.m_146909_();
/* 160 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 161 */           _entity.f_20884_ = _entity.m_146908_();
/* 162 */           _entity.f_20886_ = _entity.m_146908_(); }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 167 */       entity.getPersistentData().m_128347_("cnt3", entity.getPersistentData().m_128459_("cnt3") + 1.0D);
/* 168 */       if (entity.getPersistentData().m_128459_("cnt3") > 0.0D)
/* 169 */         entity.getPersistentData().m_128347_("skill", 0.0D); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ReceiptKitchenKnifeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */