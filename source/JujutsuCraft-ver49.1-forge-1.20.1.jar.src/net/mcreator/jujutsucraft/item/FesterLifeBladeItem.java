/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.List;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.tags.BlockTags;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Tier;
/*     */ import net.minecraft.world.item.TieredItem;
/*     */ import net.minecraft.world.item.TooltipFlag;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.common.ToolAction;
/*     */ import net.minecraftforge.common.ToolActions;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FesterLifeBladeItem
/*     */   extends TieredItem
/*     */ {
/*     */   public FesterLifeBladeItem() {
/*  31 */     super(new Tier() {
/*     */           public int m_6609_() {
/*  33 */             return 1200;
/*     */           }
/*     */           
/*     */           public float m_6624_() {
/*  37 */             return 4.0F;
/*     */           }
/*     */           
/*     */           public float m_6631_() {
/*  41 */             return 3.0F;
/*     */           }
/*     */           
/*     */           public int m_6604_() {
/*  45 */             return 1;
/*     */           }
/*     */           
/*     */           public int m_6601_() {
/*  49 */             return 2;
/*     */           }
/*     */           
/*     */           public Ingredient m_6282_() {
/*  53 */             return Ingredient.m_151265_();
/*     */           }
/*     */         },  new Item.Properties());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8096_(BlockState blockstate) {
/*  60 */     return (!blockstate.m_204336_(BlockTags.f_144285_) && !blockstate.m_204336_(BlockTags.f_144284_));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
/*  65 */     return (ToolActions.DEFAULT_AXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_HOE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SWORD_ACTIONS
/*  66 */       .contains(toolAction));
/*     */   }
/*     */ 
/*     */   
/*     */   public float m_8102_(ItemStack itemstack, BlockState blockstate) {
/*  71 */     return 4.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/*  76 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/*  77 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/*  78 */       builder.putAll(super.m_7167_(equipmentSlot));
/*  79 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Tool modifier", 4.0D, AttributeModifier.Operation.ADDITION));
/*  80 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Tool modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/*  81 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/*  83 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6813_(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
/*  88 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/*  89 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/*  94 */     itemstack.m_41622_(2, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/*  95 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 100 */     super.m_7373_(itemstack, level, list, flag);
/* 101 */     list.add(Component.m_237115_("item.jujutsucraft.fester_life_blade.description_0"));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\FesterLifeBladeItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */