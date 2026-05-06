/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import java.util.Locale;
/*    */ import net.minecraft.nbt.CompoundTag;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraftforge.items.ItemHandlerHelper;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class ConfiscationRightclickedProcedure {
/*    */   public static void execute(Entity entity, ItemStack itemstack) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     ItemStack item_replace = ItemStack.f_41583_;
/* 19 */     item_replace = (new ItemStack((ItemLike)ForgeRegistries.ITEMS.getValue(new ResourceLocation(itemstack.m_41784_().m_128461_("confiscation_item").toLowerCase(Locale.ENGLISH))))).m_41777_().m_41777_();
/*    */     
/* 21 */     CompoundTag _nbtTag = itemstack.m_41783_();
/* 22 */     if (_nbtTag != null) {
/* 23 */       item_replace.m_41751_(_nbtTag.m_6426_());
/*    */     }
/* 25 */     item_replace.m_41784_().m_128347_("CursePower", itemstack.m_41784_().m_128459_("CursePower_"));
/* 26 */     item_replace.m_41784_().m_128347_("Power", itemstack.m_41784_().m_128459_("Power_"));
/* 27 */     item_replace.m_41784_().m_128347_("Reach", itemstack.m_41784_().m_128459_("Reach_"));
/* 28 */     item_replace.m_41784_().m_128347_("Range", itemstack.m_41784_().m_128459_("Range_"));
/* 29 */     item_replace.m_41784_().m_128347_("Knockback", itemstack.m_41784_().m_128459_("Knockback_"));
/* 30 */     item_replace.m_41784_().m_128473_("confiscation_item");
/* 31 */     item_replace.m_41784_().m_128473_("CursePower_");
/* 32 */     item_replace.m_41784_().m_128473_("Power_");
/* 33 */     item_replace.m_41784_().m_128473_("Reach_");
/* 34 */     item_replace.m_41784_().m_128473_("Range_");
/* 35 */     item_replace.m_41784_().m_128473_("Knockback_");
/* 36 */     LivingEntity _livEnt = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_())
/* 37 */     { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 38 */         ItemStack _setstack = item_replace.m_41777_();
/* 39 */         _setstack.m_41764_(item_replace.m_41613_());
/* 40 */         _entity.m_21008_(InteractionHand.MAIN_HAND, _setstack);
/* 41 */         if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 42 */           _player.m_150109_().m_6596_(); }  }
/*    */        }
/* 44 */     else { LivingEntity livingEntity = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? livingEntity.m_21206_() : ItemStack.f_41583_).m_41720_() == itemstack.m_41720_())
/* 45 */       { if (entity instanceof LivingEntity) { LivingEntity _entity = (LivingEntity)entity;
/* 46 */           ItemStack _setstack = item_replace.m_41777_();
/* 47 */           _setstack.m_41764_(item_replace.m_41613_());
/* 48 */           _entity.m_21008_(InteractionHand.OFF_HAND, _setstack);
/* 49 */           if (_entity instanceof Player) { Player _player = (Player)_entity;
/* 50 */             _player.m_150109_().m_6596_(); }
/*    */            }
/*    */          }
/* 53 */       else { if (entity instanceof Player) { Player _player = (Player)entity;
/* 54 */           ItemStack _setstack = item_replace.m_41777_();
/* 55 */           _setstack.m_41764_(item_replace.m_41613_());
/* 56 */           ItemHandlerHelper.giveItemToPlayer(_player, _setstack); }
/*    */         
/* 58 */         itemstack.m_41764_(0); }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ConfiscationRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */