/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMultimap;
/*    */ import com.google.common.collect.Multimap;
/*    */ import net.mcreator.jujutsucraft.procedures.HarisenEntitySwingsItemProcedure;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class HarisenItem
/*    */   extends Item {
/*    */   public HarisenItem() {
/* 22 */     super((new Item.Properties()).m_41503_(220));
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack itemstack, BlockState blockstate) {
/* 27 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6813_(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
/* 32 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 33 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/* 38 */     itemstack.m_41622_(2, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 39 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6473_() {
/* 44 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 49 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 50 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 51 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 52 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Tool modifier", 0.0D, AttributeModifier.Operation.ADDITION));
/* 53 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Tool modifier", -2.2D, AttributeModifier.Operation.ADDITION));
/* 54 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*    */     } 
/* 56 */     return super.m_7167_(equipmentSlot);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onEntitySwing(ItemStack itemstack, LivingEntity entity) {
/* 61 */     boolean retval = super.onEntitySwing(itemstack, entity);
/* 62 */     HarisenEntitySwingsItemProcedure.execute((LevelAccessor)entity.m_9236_(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity);
/* 63 */     return retval;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\HarisenItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */