/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.commands.arguments.EntityAnchorArgument;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.Mob;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class AIKillerProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     double rnd = 0.0D;
/* 19 */     double tick = 0.0D;
/* 20 */     double dis = 0.0D;
/* 21 */     double x_pos = 0.0D;
/* 22 */     double y_pos = 0.0D;
/* 23 */     double z_pos = 0.0D;
/* 24 */     Entity entity_a = null;
/* 25 */     Entity owner_uuid = null;
/* 26 */     if (entity.m_6084_()) {
/* 27 */       AIActiveProcedure.execute(world, x, y, z, entity);
/* 28 */       Mob _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/*    */         
/* 30 */         Mob mob1 = (Mob)entity;
/* 31 */         Mob mob2 = (Mob)entity; mob1 = (Mob)entity;
/* 32 */         mob1 = (Mob)entity; entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_(), ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D, ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_()));
/*    */       } 
/* 34 */       entity.getPersistentData().m_128347_("cnt_x2", entity.getPersistentData().m_128459_("cnt_x2") + 1.0D);
/* 35 */       if (entity.getPersistentData().m_128459_("cnt_x2") > 100.0D && 
/* 36 */         !entity.m_9236_().m_5776_()) {
/* 37 */         entity.m_146870_();
/*    */       }
/* 39 */       _mobEnt = (Mob)entity; if ((entity instanceof Mob) ? _mobEnt.m_5448_() : null instanceof net.minecraft.world.entity.LivingEntity) {
/* 40 */         entity.getPersistentData().m_128347_("cnt_x", entity.getPersistentData().m_128459_("cnt_x") + 1.0D);
/* 41 */         if (entity.getPersistentData().m_128459_("cnt_x") > 10.0D && entity.getPersistentData().m_128459_("skill") == 0.0D) {
/* 42 */           entity.getPersistentData().m_128347_("cnt_x", 0.0D);
/* 43 */           ResetCounterProcedure.execute(entity);
/* 44 */           CalculateAttackProcedure.execute(world, entity);
/*    */         } 
/* 46 */         Mob mob = (Mob)entity; entity.getPersistentData().m_128347_("x_pos", ((entity instanceof Mob) ? mob.m_5448_() : null).m_20185_());
/* 47 */         mob = (Mob)entity; entity.getPersistentData().m_128347_("y_pos", ((entity instanceof Mob) ? mob.m_5448_() : null).m_20186_());
/* 48 */         mob = (Mob)entity; entity.getPersistentData().m_128347_("z_pos", ((entity instanceof Mob) ? mob.m_5448_() : null).m_20189_());
/* 49 */         x_pos = entity.getPersistentData().m_128459_("x_pos") - x;
/* 50 */         y_pos = entity.getPersistentData().m_128459_("y_pos") - y;
/* 51 */         z_pos = entity.getPersistentData().m_128459_("z_pos") - z;
/* 52 */         dis = Math.sqrt(Math.pow(x_pos, 2.0D) + Math.pow(y_pos, 2.0D) + Math.pow(z_pos, 2.0D));
/* 53 */         if (dis > 3.0D) {
/* 54 */           x_pos = x_pos / dis * 0.2D;
/* 55 */           y_pos = y_pos / dis * 0.2D;
/* 56 */           z_pos = z_pos / dis * 0.2D;
/*    */           
/* 58 */           Entity _ent = entity;
/* 59 */           _ent.m_6021_(entity.m_20185_() + x_pos, entity.m_20186_() + y_pos, entity.m_20189_() + z_pos);
/* 60 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 61 */             _serverPlayer.f_8906_.m_9774_(entity.m_20185_() + x_pos, entity.m_20186_() + y_pos, entity.m_20189_() + z_pos, _ent.m_146908_(), _ent.m_146909_()); }
/*    */           
/* 63 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*    */           
/* 65 */           Mob mob1 = (Mob)entity;
/* 66 */           Mob mob2 = (Mob)entity; mob1 = (Mob)entity;
/* 67 */           mob1 = (Mob)entity; entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(((entity instanceof Mob) ? mob1.m_5448_() : null).m_20185_(), ((entity instanceof Mob) ? mob2.m_5448_() : null).m_20186_() + ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20206_() * 0.5D, ((entity instanceof Mob) ? mob1.m_5448_() : null).m_20189_()));
/*    */         } else {
/* 69 */           entity.m_20256_(new Vec3(0.0D, 0.0D, 0.0D));
/*    */         } 
/*    */       } else {
/* 72 */         entity.getPersistentData().m_128347_("cnt_x", 0.0D);
/*    */       } 
/*    */     } 
/* 75 */     if (entity.getPersistentData().m_128471_("Shikigami")) {
/* 76 */       owner_uuid = GetEntityFromUUIDProcedure.execute(world, entity.getPersistentData().m_128461_("OWNER_UUID"));
/* 77 */       if (owner_uuid instanceof net.minecraft.world.entity.LivingEntity) {
/* 78 */         if (!owner_uuid.m_6084_())
/*    */         {
/* 80 */           Entity _ent = entity;
/* 81 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 82 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 83 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*    */           }
/*    */         }
/*    */       
/*    */       } else {
/*    */         
/* 89 */         Entity _ent = entity;
/* 90 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null)
/* 91 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 92 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s"); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIKillerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */