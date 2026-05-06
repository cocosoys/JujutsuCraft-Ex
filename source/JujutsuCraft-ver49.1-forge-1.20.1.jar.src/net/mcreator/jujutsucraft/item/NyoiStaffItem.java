/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.procedures.NyoiStaffRightclickedOnBlockProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.tags.BlockTags;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.entity.Entity;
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
/*     */ import net.minecraft.world.item.context.UseOnContext;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.common.ToolAction;
/*     */ import net.minecraftforge.common.ToolActions;
/*     */ 
/*     */ 
/*     */ public class NyoiStaffItem
/*     */   extends TieredItem
/*     */ {
/*     */   public NyoiStaffItem() {
/*  35 */     super(new Tier() {
/*     */           public int m_6609_() {
/*  37 */             return 800;
/*     */           }
/*     */           
/*     */           public float m_6624_() {
/*  41 */             return 4.0F;
/*     */           }
/*     */           
/*     */           public float m_6631_() {
/*  45 */             return 4.0F;
/*     */           }
/*     */           
/*     */           public int m_6604_() {
/*  49 */             return 1;
/*     */           }
/*     */           
/*     */           public int m_6601_() {
/*  53 */             return 2;
/*     */           }
/*     */           
/*     */           public Ingredient m_6282_() {
/*  57 */             return Ingredient.m_151265_();
/*     */           }
/*     */         },  new Item.Properties());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8096_(BlockState blockstate) {
/*  64 */     return (!blockstate.m_204336_(BlockTags.f_144285_) && !blockstate.m_204336_(BlockTags.f_144284_));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
/*  69 */     return (ToolActions.DEFAULT_AXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_HOE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SWORD_ACTIONS
/*  70 */       .contains(toolAction));
/*     */   }
/*     */ 
/*     */   
/*     */   public float m_8102_(ItemStack itemstack, BlockState blockstate) {
/*  75 */     return 4.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/*  80 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/*  81 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/*  82 */       builder.putAll(super.m_7167_(equipmentSlot));
/*  83 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Tool modifier", 5.0D, AttributeModifier.Operation.ADDITION));
/*  84 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Tool modifier", -2.2D, AttributeModifier.Operation.ADDITION));
/*  85 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/*  87 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6813_(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
/*  92 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/*  93 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/*  98 */     itemstack.m_41622_(2, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/*  99 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 104 */     super.m_7373_(itemstack, level, list, flag);
/* 105 */     list.add(Component.m_237115_("item.jujutsucraft.nyoi_staff.description_0"));
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6225_(UseOnContext context) {
/* 110 */     super.m_6225_(context);
/* 111 */     NyoiStaffRightclickedOnBlockProcedure.execute((LevelAccessor)context.m_43725_(), context.m_8083_().m_123341_(), context.m_8083_().m_123342_(), context.m_8083_().m_123343_(), context.m_43719_(), (Entity)context.m_43723_(), context.m_43722_());
/* 112 */     return InteractionResult.SUCCESS;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\NyoiStaffItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */