/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.advancements.Advancement;
/*    */ import net.minecraft.advancements.AdvancementProgress;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EntityType;
/*    */ import net.minecraft.world.entity.MobSpawnType;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ 
/*    */ public class ItemInsectRightClickedInAirProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
/* 26 */     if (entity == null)
/*    */       return; 
/* 28 */     double num1 = 0.0D;
/* 29 */     boolean consume = false;
/* 30 */     consume = true;
/* 31 */     if (entity instanceof ServerPlayer) { ServerPlayer _plr0 = (ServerPlayer)entity; if (_plr0.m_9236_() instanceof ServerLevel && _plr0.m_8960_().m_135996_(_plr0.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:advancement_insect"))).m_8193_())
/* 32 */         consume = false;  }
/*    */     
/* 34 */     num1 = -200.0D - Math.random() * 20.0D;
/* 35 */     if (consume && 
/* 36 */       world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 37 */       Entity entityToSpawn = EntityType.f_20549_.m_262496_(_level, BlockPos.m_274561_(entity.m_20185_(), num1, entity.m_20189_()), MobSpawnType.MOB_SUMMONED);
/* 38 */       if (entityToSpawn != null) {
/* 39 */         entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0F);
/*    */       } }
/*    */ 
/*    */     
/* 43 */     consume = false;
/*    */     
/* 45 */     Vec3 _center = new Vec3(entity.m_20185_(), num1, entity.m_20189_());
/* 46 */     List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(0.5D), e -> true);
/* 47 */     for (Entity entityiterator : _entfound) {
/* 48 */       if (entityiterator instanceof net.minecraft.world.entity.ambient.Bat && 
/* 49 */         entityiterator.m_6084_()) {
/* 50 */         consume = true;
/*    */         
/* 52 */         Entity _ent = entityiterator;
/* 53 */         if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 54 */           _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 55 */                 .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "kill @s");
/*    */         }
/*    */         
/* 58 */         if (!entityiterator.m_9236_().m_5776_()) {
/* 59 */           entityiterator.m_146870_();
/*    */         }
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 65 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 66 */       _player.m_36335_().m_41524_(itemstack.m_41720_(), 10); }
/* 67 */      if (consume)
/* 68 */     { if (entity instanceof ServerPlayer) { ServerPlayer _player = (ServerPlayer)entity;
/* 69 */         Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("jujutsucraft:advancement_insect"));
/* 70 */         AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
/* 71 */         if (!_ap.m_8193_())
/* 72 */           for (String criteria : _ap.m_8219_()) {
/* 73 */             _player.m_8960_().m_135988_(_adv, criteria);
/*    */           }  }
/*    */       
/* 76 */       itemstack.m_41774_(1); }
/*    */     
/* 78 */     else if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 79 */         _player.m_5661_((Component)Component.m_237113_(Component.m_237115_("jujutsu.message.dont_use").getString()), false);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ItemInsectRightClickedInAirProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */