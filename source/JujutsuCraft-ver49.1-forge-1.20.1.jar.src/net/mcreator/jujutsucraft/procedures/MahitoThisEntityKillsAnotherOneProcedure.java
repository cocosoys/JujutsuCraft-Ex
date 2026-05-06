/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.TransfiguredHumanEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModAttributes;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.fml.ModList;
/*    */ 
/*    */ public class MahitoThisEntityKillsAnotherOneProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
/* 23 */     if (entity == null || sourceentity == null)
/*    */       return; 
/* 25 */     boolean logic_a = false;
/* 26 */     double x_pos = 0.0D;
/* 27 */     double y_pos = 0.0D;
/* 28 */     double z_pos = 0.0D;
/* 29 */     double size = 0.0D;
/* 30 */     double NUM1 = 0.0D;
/* 31 */     if (!entity.m_6084_() && 
/* 32 */       entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:human")))) {
/* 33 */       if (sourceentity.getPersistentData().m_128459_("friend_num") == 0.0D) {
/* 34 */         sourceentity.getPersistentData().m_128347_("friend_num", Math.random());
/*    */       }
/* 36 */       x_pos = entity.m_20185_();
/* 37 */       y_pos = entity.m_20186_();
/* 38 */       z_pos = entity.m_20189_();
/* 39 */       size = 0.75D + Math.random();
/* 40 */       NUM1 = Math.round(Math.ceil(Math.random() * 3.0D));
/* 41 */       if (world instanceof ServerLevel) { ServerLevel _serverLevel = (ServerLevel)world;
/* 42 */         Entity entityinstance = ((EntityType)JujutsucraftModEntities.TRANSFIGURED_HUMAN.get()).m_262451_(_serverLevel, null, null, BlockPos.m_274561_(x_pos, y_pos, z_pos), MobSpawnType.MOB_SUMMONED, false, false);
/* 43 */         if (entityinstance != null) {
/* 44 */           entityinstance.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/* 45 */           entityinstance.getPersistentData().m_128359_("OWNER_UUID", sourceentity.m_20149_());
/* 46 */           entityinstance.getPersistentData().m_128347_("friend_num", sourceentity.getPersistentData().m_128459_("friend_num"));
/* 47 */           entityinstance.getPersistentData().m_128347_("friend_num_worker", sourceentity.getPersistentData().m_128459_("friend_num"));
/*    */           
/* 49 */           Entity _ent = entityinstance;
/* 50 */           _ent.m_146922_(entity.m_146908_());
/* 51 */           _ent.m_146926_(entity.m_146909_());
/* 52 */           _ent.m_5618_(_ent.m_146908_());
/* 53 */           _ent.m_5616_(_ent.m_146908_());
/* 54 */           _ent.f_19859_ = _ent.m_146908_();
/* 55 */           _ent.f_19860_ = _ent.m_146909_();
/* 56 */           if (_ent instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)_ent;
/* 57 */             _entity.f_20884_ = _entity.m_146908_();
/* 58 */             _entity.f_20886_ = _entity.m_146908_(); }
/*    */ 
/*    */           
/* 61 */           if (ModList.get().isLoaded("pehkui"))
/*    */           
/* 63 */           { _ent = entityinstance;
/* 64 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 65 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 66 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale set pehkui:height " + size + " @s");
/*    */             }
/*    */ 
/*    */             
/* 70 */             _ent = entityinstance;
/* 71 */             if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 72 */               _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 73 */                     .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "scale set pehkui:width " + size + " @s");
/*    */             
/*    */             } }
/*    */           
/* 77 */           else if (entityinstance instanceof LivingEntity) { LivingEntity _livingEntity26 = (LivingEntity)entityinstance; if (_livingEntity26.m_21204_().m_22171_((Attribute)JujutsucraftModAttributes.SIZE.get()))
/* 78 */               _livingEntity26.m_21051_((Attribute)JujutsucraftModAttributes.SIZE.get()).m_22100_(size);  }
/*    */           
/* 80 */           if (entityinstance instanceof TransfiguredHumanEntity) { TransfiguredHumanEntity animatable = (TransfiguredHumanEntity)entityinstance;
/* 81 */             animatable.setTexture("idle_transfiguration" + Math.round(NUM1) + "_skin"); }
/* 82 */            _serverLevel.m_7967_(entityinstance);
/*    */         }  }
/*    */       
/* 85 */       if (!entity.m_9236_().m_5776_())
/* 86 */         entity.m_146870_(); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\MahitoThisEntityKillsAnotherOneProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */