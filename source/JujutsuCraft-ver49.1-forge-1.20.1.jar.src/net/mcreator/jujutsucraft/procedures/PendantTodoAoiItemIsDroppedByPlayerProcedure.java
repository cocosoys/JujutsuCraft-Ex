/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.effect.MobEffects;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.AABB;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.fluids.FluidType;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.IForgeRegistry;
/*    */ 
/*    */ 
/*    */ public class PendantTodoAoiItemIsDroppedByPlayerProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 28 */     if (entity == null) {
/*    */       return;
/*    */     }
/* 31 */     Vec3 _center = new Vec3(x, y, z);
/* 32 */     List<Entity> _entfound = world.m_6443_(Entity.class, (new AABB(_center, _center)).m_82400_(8.0D), e -> true);
/* 33 */     for (Entity entityiterator : _entfound) {
/* 34 */       if (entity != entityiterator) {
/* 35 */         if (entityiterator instanceof Player) { Player _plr = (Player)entityiterator; if ((_plr.m_150110_()).f_35937_)
/* 36 */             continue;  }  if (!(entityiterator instanceof net.mcreator.jujutsucraft.entity.TodoAoiEntity) && !entityiterator.getPersistentData().m_128471_("flag_pendant")) {
/* 37 */           if (entityiterator.getPersistentData().m_128459_("select") == 0.0D) {
/* 38 */             if (entityiterator.getPersistentData().m_128459_("skill") != -999.0D && 
/* 39 */               entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator;
/* 40 */               _entity.m_21195_((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get()); }
/*    */             
/* 42 */             entityiterator.getPersistentData().m_128347_("skill", -999.0D);
/* 43 */             if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 44 */                 _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.CURSED_TECHNIQUE.get(), 40, 1, false, false));  }
/* 45 */              entityiterator.getPersistentData().m_128347_("skill", -999.0D);
/*    */           } 
/* 47 */           if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 48 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 40, 99, false, false));  }
/* 49 */            if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 50 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 20, 99, false, false));  }
/* 51 */            if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 52 */               _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME.get(), 40, 0, false, false));  }
/* 53 */            if (entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_())
/* 54 */               _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT.get(), 40, 0, false, false));  }
/* 55 */            if (!entityiterator.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("jujutsucraft:tag_ranged_ammo"))) && 
/* 56 */             entityiterator instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entityiterator; if (!_entity.m_9236_().m_5776_()) {
/* 57 */               _entity.m_7292_(new MobEffectInstance(MobEffects.f_19613_, 40, 99, false, false));
/*    */             } }
/*    */           
/* 60 */           Entity _ent = entityiterator;
/* 61 */           if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 62 */             _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 63 */                   .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "particle minecraft:enchant ~ ~" + (new Object() {
/*    */                   public double getSubmergedHeight(Entity _entity) {
/* 65 */                     for (FluidType fluidType : ((IForgeRegistry)ForgeRegistries.FLUID_TYPES.get()).getValues()) {
/* 66 */                       if (_entity.m_9236_().m_6425_(_entity.m_20183_()).getFluidType() == fluidType)
/* 67 */                         return _entity.getFluidTypeHeight(fluidType); 
/*    */                     } 
/* 69 */                     return 0.0D;
/*    */                   }
/* 71 */                 }).getSubmergedHeight(entityiterator) + " ~ 0.5 0.5 0.5 0 200 normal @s");
/*    */           }
/*    */           
/* 74 */           entityiterator.getPersistentData().m_128379_("flag_pendant", true);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PendantTodoAoiItemIsDroppedByPlayerProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */