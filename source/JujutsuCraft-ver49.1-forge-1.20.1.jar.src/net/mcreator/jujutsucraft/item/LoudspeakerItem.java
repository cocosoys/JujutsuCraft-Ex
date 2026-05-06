/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMultimap;
/*    */ import com.google.common.collect.Multimap;
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.LoudspeakerRightclickedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.LoudspeakerToolInInventoryTickProcedure;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ 
/*    */ public class LoudspeakerItem
/*    */   extends Item
/*    */ {
/*    */   public LoudspeakerItem() {
/* 31 */     super((new Item.Properties()).m_41503_(20));
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack itemstack, BlockState blockstate) {
/* 36 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_6813_(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
/* 41 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 42 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/* 47 */     itemstack.m_41622_(2, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 48 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 53 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 54 */     LoudspeakerRightclickedProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity, (ItemStack)ar.m_19095_());
/* 55 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6473_() {
/* 60 */     return 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 65 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 66 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 67 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 68 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Tool modifier", 0.0D, AttributeModifier.Operation.ADDITION));
/* 69 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Tool modifier", -3.0D, AttributeModifier.Operation.ADDITION));
/* 70 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*    */     } 
/* 72 */     return super.m_7167_(equipmentSlot);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 77 */     super.m_7373_(itemstack, level, list, flag);
/* 78 */     list.add(Component.m_237115_("item.jujutsucraft.loudspeaker.description_0"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 83 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 84 */     LoudspeakerToolInInventoryTickProcedure.execute((LevelAccessor)world, itemstack);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\LoudspeakerItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */