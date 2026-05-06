/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.List;
/*     */ import net.mcreator.jujutsucraft.procedures.DaitenguFanRightclickedProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.tags.BlockTags;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResultHolder;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Tier;
/*     */ import net.minecraft.world.item.TieredItem;
/*     */ import net.minecraft.world.item.TooltipFlag;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraftforge.common.ToolAction;
/*     */ import net.minecraftforge.common.ToolActions;
/*     */ 
/*     */ 
/*     */ public class DaitenguFanItem
/*     */   extends TieredItem
/*     */ {
/*     */   public DaitenguFanItem() {
/*  36 */     super(new Tier() {
/*     */           public int m_6609_() {
/*  38 */             return 1200;
/*     */           }
/*     */           
/*     */           public float m_6624_() {
/*  42 */             return 4.0F;
/*     */           }
/*     */           
/*     */           public float m_6631_() {
/*  46 */             return 3.0F;
/*     */           }
/*     */           
/*     */           public int m_6604_() {
/*  50 */             return 1;
/*     */           }
/*     */           
/*     */           public int m_6601_() {
/*  54 */             return 2;
/*     */           }
/*     */           
/*     */           public Ingredient m_6282_() {
/*  58 */             return Ingredient.m_151265_();
/*     */           }
/*     */         },  new Item.Properties());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8096_(BlockState blockstate) {
/*  65 */     return (!blockstate.m_204336_(BlockTags.f_144285_) && !blockstate.m_204336_(BlockTags.f_144284_));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
/*  70 */     return (ToolActions.DEFAULT_AXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_HOE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SWORD_ACTIONS
/*  71 */       .contains(toolAction));
/*     */   }
/*     */ 
/*     */   
/*     */   public float m_8102_(ItemStack itemstack, BlockState blockstate) {
/*  76 */     return 4.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/*  81 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/*  82 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/*  83 */       builder.putAll(super.m_7167_(equipmentSlot));
/*  84 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Tool modifier", 4.0D, AttributeModifier.Operation.ADDITION));
/*  85 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Tool modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/*  86 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/*  88 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6813_(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
/*  93 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/*  94 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/*  99 */     itemstack.m_41622_(2, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/* 100 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 105 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 106 */     DaitenguFanRightclickedProcedure.execute((LevelAccessor)world, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (Entity)entity);
/* 107 */     return ar;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 112 */     super.m_7373_(itemstack, level, list, flag);
/* 113 */     list.add(Component.m_237115_("item.jujutsucraft.daitengu_fan.description_0"));
/* 114 */     list.add(Component.m_237115_("item.jujutsucraft.daitengu_fan.description_1"));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\DaitenguFanItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */