/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.atomic.AtomicReference;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.ItemTags;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Items;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.common.capabilities.ForgeCapabilities;
/*    */ import net.minecraftforge.items.IItemHandler;
/*    */ 
/*    */ public class LogicRifleProcedure
/*    */ {
/*    */   public static boolean execute(LevelAccessor world, Entity entity) {
/* 22 */     if (entity == null)
/* 23 */       return false; 
/* 24 */     boolean logic_a = false;
/* 25 */     boolean logic_have_bullet = false;
/* 26 */     double distance = 0.0D;
/* 27 */     ItemStack item_a = ItemStack.f_41583_;
/* 28 */     LivingEntity _livEnt = (LivingEntity)entity; item_a = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 29 */     if (item_a.m_204117_(ItemTags.create(new ResourceLocation("forge:rifle"))) || item_a.m_204117_(ItemTags.create(new ResourceLocation("forge:bow")))) {
/* 30 */       if (entity instanceof Player) {
/* 31 */         if (entity instanceof Player) { Player _plr = (Player)entity; if ((_plr.m_150110_()).f_35937_)
/* 32 */             return true;  }
/*    */         
/* 34 */         if (item_a.m_204117_(ItemTags.create(new ResourceLocation("forge:rifle")))) {
/*    */           
/* 36 */           AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 37 */           Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 38 */           if (_iitemhandlerref.get() != null) {
/* 39 */             for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 40 */               ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 41 */               if (itemstackiterator.m_41720_() == JujutsucraftModItems.ITEM_BULLET.get()) {
/* 42 */                 logic_have_bullet = true;
/*    */                 
/*    */                 break;
/*    */               } 
/*    */             } 
/*    */           }
/* 48 */           if (logic_have_bullet) {
/* 49 */             return true;
/*    */           }
/*    */         } 
/* 52 */         if (item_a.m_204117_(ItemTags.create(new ResourceLocation("forge:bow")))) {
/*    */           
/* 54 */           AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
/* 55 */           Objects.requireNonNull(_iitemhandlerref); entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
/* 56 */           if (_iitemhandlerref.get() != null) {
/* 57 */             for (int _idx = 0; _idx < ((IItemHandler)_iitemhandlerref.get()).getSlots(); _idx++) {
/* 58 */               ItemStack itemstackiterator = ((IItemHandler)_iitemhandlerref.get()).getStackInSlot(_idx).m_41777_();
/* 59 */               if (itemstackiterator.m_41720_() == Items.f_42412_) {
/* 60 */                 logic_have_bullet = true;
/*    */                 
/*    */                 break;
/*    */               } 
/*    */             } 
/*    */           }
/* 66 */           if (logic_have_bullet) {
/* 67 */             return true;
/*    */           }
/*    */         } 
/*    */       } else {
/* 71 */         if (entity instanceof LivingEntity) { LivingEntity _livEnt13 = (LivingEntity)entity; if (_livEnt13.m_21023_((MobEffect)JujutsucraftModMobEffects.DAMAGE_EFFECT.get()))
/* 72 */             return false;  }
/*    */         
/* 74 */         distance = GetDistanceProcedure.execute(entity);
/* 75 */         if (distance < 8.0D) {
/* 76 */           return false;
/*    */         }
/* 78 */         if (distance > 24.0D) {
/* 79 */           return false;
/*    */         }
/* 81 */         return true;
/*    */       } 
/*    */     }
/* 84 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicRifleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */