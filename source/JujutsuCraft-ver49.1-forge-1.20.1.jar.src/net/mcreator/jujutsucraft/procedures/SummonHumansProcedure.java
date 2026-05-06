/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.TransfiguredHumanEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.fml.ModList;
/*    */ 
/*    */ public class SummonHumansProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 24 */     if (entity == null)
/*    */       return; 
/* 26 */     double size = 0.0D;
/* 27 */     double x_pos = 0.0D;
/* 28 */     double y_pos = 0.0D;
/* 29 */     double z_pos = 0.0D;
/* 30 */     double NUM1 = 0.0D;
/* 31 */     double picth = 0.0D;
/* 32 */     double yaw = 0.0D;
/* 33 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HUMAN_STOCK.get())
/* 34 */     { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 35 */         _entity.m_21011_(InteractionHand.MAIN_HAND, true); }  }
/* 36 */     else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.HUMAN_STOCK.get() && 
/* 37 */         entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 38 */         _entity.m_21011_(InteractionHand.OFF_HAND, true); }
/*    */        }
/* 40 */      if (entity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/* 41 */       entity.getPersistentData().m_128347_("friend_num", Math.random());
/*    */     }
/* 43 */     x_pos = x;
/* 44 */     y_pos = y;
/* 45 */     z_pos = z;
/* 46 */     size = 0.75D + Math.random();
/* 47 */     NUM1 = Math.round(Math.ceil(Math.random() * 3.0D));
/* 48 */     if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 49 */       Entity entityinstance = ((EntityType)JujutsucraftModEntities.TRANSFIGURED_HUMAN.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 50 */       if (entityinstance != null) {
/* 51 */         entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 52 */         entityinstance.getPersistentData().m_128359_("OWNER_UUID", entity.m_20149_());
/* 53 */         entityinstance.getPersistentData().m_128347_("friend_num", entity.getPersistentData().m_128459_("friend_num"));
/* 54 */         entityinstance.getPersistentData().m_128347_("friend_num_worker", entity.getPersistentData().m_128459_("friend_num"));
/*    */         
/* 56 */         Entity _ent = entityinstance;
/* 57 */         _ent.m_146922_(entity.m_146908_());
/* 58 */         _ent.m_146926_(entity.m_146909_());
/* 59 */         _ent.m_5618_(_ent.m_146908_());
/* 60 */         _ent.m_5616_(_ent.m_146908_());
/* 61 */         _ent.f_19859_ = _ent.m_146908_();
/* 62 */         _ent.f_19860_ = _ent.m_146909_();
/* 63 */         if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 64 */           _entity.f_20884_ = _entity.m_146908_();
/* 65 */           _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */         
/* 68 */         if (ModList.get().isLoaded("pehkui"))
/*    */         
/* 70 */         { _ent = entityinstance;
/* 71 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 72 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 73 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale set pehkui:height " + size + " @s");
/*    */           }
/*    */ 
/*    */           
/* 77 */           _ent = entityinstance;
/* 78 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 79 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 80 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale set pehkui:width " + size + " @s");
/*    */           
/*    */           } }
/*    */         
/* 84 */         else if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity27 = (LivingEntity)entityinstance; if (_livingEntity27.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 85 */             _livingEntity27.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(size);  }
/*    */         
/* 87 */         entityinstance.getPersistentData().m_128379_("explode", entity.m_6144_());
/* 88 */         entityinstance.getPersistentData().m_128379_("Player", (entity instanceof net.minecraft.world.entity.player.Player || entity.getPersistentData().m_128471_("Player")));
/* 89 */         entityinstance.getPersistentData().m_128379_("JujutsuSorcerer", entity.getPersistentData().m_128471_("JujutsuSorcerer"));
/* 90 */         entityinstance.getPersistentData().m_128379_("CurseUser", entity.getPersistentData().m_128471_("CurseUser"));
/* 91 */         if (!(entity instanceof net.minecraft.world.entity.player.Player)) {
/* 92 */           entityinstance.getPersistentData().m_128379_("explode", (Math.random() < 0.1D));
/*    */         }
/* 94 */         if (entityinstance instanceof TransfiguredHumanEntity) { TransfiguredHumanEntity animatable = (TransfiguredHumanEntity)entityinstance;
/* 95 */           animatable.setTexture("idle_transfiguration" + Math.round(NUM1) + "_skin"); }
/* 96 */          _serverLevel.m_7967_(entityinstance);
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonHumansProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */