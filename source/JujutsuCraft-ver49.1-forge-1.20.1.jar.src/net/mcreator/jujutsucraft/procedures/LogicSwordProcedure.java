/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.core.registries.Registries;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.ItemTags;
/*    */ import net.minecraft.tags.TagKey;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LogicSwordProcedure
/*    */ {
/*    */   public static boolean execute(Entity entity) {
/* 21 */     if (entity == null)
/* 22 */       return false; 
/* 23 */     ItemStack mainHandItem = ItemStack.f_41583_;
/* 24 */     LivingEntity _livEnt = (LivingEntity)entity; mainHandItem = ((entity instanceof LivingEntity) ? _livEnt.m_21205_() : ItemStack.f_41583_).m_41777_();
/* 25 */     if (mainHandItem.m_41720_() instanceof net.minecraft.world.item.SwordItem || mainHandItem.m_41720_() instanceof net.minecraft.world.item.AxeItem || mainHandItem.m_41720_() instanceof net.minecraft.world.item.PickaxeItem || mainHandItem.m_41720_() instanceof net.minecraft.world.item.ShovelItem || mainHandItem.m_41720_() instanceof net.minecraft.world.item.HoeItem || mainHandItem
/* 26 */       .m_204117_(ItemTags.create(new ResourceLocation("forge:sword"))) || mainHandItem.m_204117_(ItemTags.create(new ResourceLocation("forge:whip"))) || (mainHandItem
/* 27 */       .m_204117_(ItemTags.create(new ResourceLocation("forge:metallic"))) && mainHandItem.m_204117_(ItemTags.create(new ResourceLocation("minecraft:pickaxes"))))) {
/* 28 */       return true;
/*    */     }
/* 30 */     if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:have_claws")))) {
/* 31 */       return true;
/*    */     }
/* 33 */     if (entity.m_6095_().m_204039_(TagKey.m_203882_(Registries.f_256939_, new ResourceLocation("forge:iron_body")))) {
/* 34 */       return true;
/*    */     }
/* 36 */     LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.CHEST) : ItemStack.f_41583_).m_41720_() == JujutsucraftModItems.ARMOR_INSTANT_SPIRIT_BODYOF_DISTORTED_KILLING_CHESTPLATE.get()) {
/* 37 */       return true;
/*    */     }
/* 39 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicSwordProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */