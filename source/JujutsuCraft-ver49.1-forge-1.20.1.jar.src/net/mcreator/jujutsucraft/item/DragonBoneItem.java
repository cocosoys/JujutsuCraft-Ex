/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.mcreator.jujutsucraft.procedures.DragonBoneRightclickedProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.DragonBoneToolInHandTickProcedure;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.SwordItem;
/*    */ import net.minecraft.world.item.Tier;
/*    */ import net.minecraft.world.item.TooltipFlag;
/*    */ import net.minecraft.world.item.crafting.Ingredient;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class DragonBoneItem
/*    */   extends SwordItem
/*    */ {
/*    */   public DragonBoneItem() {
/* 24 */     super(new Tier() {
/*    */           public int m_6609_() {
/* 26 */             return 660;
/*    */           }
/*    */           
/*    */           public float m_6624_() {
/* 30 */             return 4.0F;
/*    */           }
/*    */           
/*    */           public float m_6631_() {
/* 34 */             return 1.0F;
/*    */           }
/*    */           
/*    */           public int m_6604_() {
/* 38 */             return 1;
/*    */           }
/*    */           
/*    */           public int m_6601_() {
/* 42 */             return 2;
/*    */           }
/*    */           
/*    */           public Ingredient m_6282_() {
/* 46 */             return Ingredient.m_151265_();
/*    */           }
/*    */         },  3, -2.6F, new Item.Properties());
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 53 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 54 */     DragonBoneRightclickedProcedure.execute((LevelAccessor)world, (Entity)entity);
/* 55 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 60 */     super.m_7373_(itemstack, level, list, flag);
/* 61 */     list.add(Component.m_237115_("item.jujutsucraft.dragon_bone.description_0"));
/* 62 */     list.add(Component.m_237115_("item.jujutsucraft.dragon_bone.description_1"));
/* 63 */     list.add(Component.m_237115_("item.jujutsucraft.dragon_bone.description_2"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 68 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 69 */     if (selected)
/* 70 */       DragonBoneToolInHandTickProcedure.execute((LevelAccessor)world, entity, itemstack); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\DragonBoneItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */