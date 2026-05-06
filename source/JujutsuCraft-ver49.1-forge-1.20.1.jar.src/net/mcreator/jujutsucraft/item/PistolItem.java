/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMultimap;
/*    */ import com.google.common.collect.Multimap;
/*    */ import java.util.List;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ 
/*    */ public class PistolItem
/*    */   extends Item
/*    */ {
/*    */   public PistolItem() {
/* 24 */     super((new Item.Properties()).m_41503_(0));
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack itemstack, BlockState blockstate) {
/* 29 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6813_(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
/* 34 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 35 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/* 40 */     itemstack.m_41622_(2, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 41 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6473_() {
/* 46 */     return 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 51 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 52 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 53 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 54 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Tool modifier", -1.0D, AttributeModifier.Operation.ADDITION));
/* 55 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Tool modifier", -2.0D, AttributeModifier.Operation.ADDITION));
/* 56 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*    */     } 
/* 58 */     return super.m_7167_(equipmentSlot);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 63 */     super.m_7373_(itemstack, level, list, flag);
/* 64 */     list.add(Component.m_237115_("item.jujutsucraft.pistol.description_0"));
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\PistolItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */