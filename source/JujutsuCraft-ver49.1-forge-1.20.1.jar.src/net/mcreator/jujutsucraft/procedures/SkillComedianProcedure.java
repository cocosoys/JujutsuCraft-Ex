/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.atomic.AtomicReference;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.effect.MobEffectInstance;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.common.capabilities.ForgeCapabilities;
/*    */ import net.minecraftforge.items.IItemHandler;
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ 
/*    */ public class SkillComedianProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 22 */     if (entity == null)
/*    */       return; 
/* 24 */     boolean logic_a = false;
/* 25 */     if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity; if (!_entity.m_9236_().m_5776_())
/* 26 */         _entity.m_7292_(new MobEffectInstance((MobEffect)JujutsucraftModMobEffects.COMEDIAN.get(), 6000, 4));  }
/* 27 */      if (entity instanceof Player) {
/* 28 */       logic_a = true;
/*    */       
/* 30 */       AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 31 */       Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 32 */       if (_iitemhandlerref.get() != null) {
/* 33 */         for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 34 */           ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 35 */           if (itemstackiterator.m_41720_() == JujutsucraftModItems.HARISEN.get()) {
/* 36 */             logic_a = false;
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/*    */       }
/* 42 */       if (logic_a && 
/* 43 */         entity instanceof Player) { Player _player = (Player)entity;
/* 44 */         ItemStack _setstack = (new ItemStack((ItemLike)JujutsucraftModItems.HARISEN.get())).m_41777_();
/* 45 */         _setstack.m_41764_(1);
/* 46 */         ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */     
/*    */     } 
/*    */     
/* 50 */     if (entity instanceof Player) {
/*    */       
/* 52 */       boolean _setval = true;
/* 53 */       entity.getCapability(JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
/*    */             capability.noChangeTechnique = _setval;
/*    */             
/*    */             capability.syncPlayerVariables(entity);
/*    */           });
/* 58 */       KeyChangeTechniqueOnKeyPressedProcedure.execute(world, x, y, z, entity);
/*    */     } 
/* 60 */     entity.getPersistentData().m_128347_("skill", 0.0D);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillComedianProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */