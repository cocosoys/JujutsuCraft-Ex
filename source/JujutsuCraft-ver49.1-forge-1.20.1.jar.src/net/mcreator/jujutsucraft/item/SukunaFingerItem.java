/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.SukunaFingerFoodEatenProcedure;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.food.FoodProperties;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class SukunaFingerItem extends Item {
/*    */   public SukunaFingerItem() {
/* 16 */     super((new Item.Properties()).m_41487_(20).m_41486_().m_41497_(Rarity.EPIC).m_41489_((new FoodProperties.Builder()).m_38760_(2).m_38758_(0.3F).m_38765_().m_38767_()));
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_8105_(ItemStack itemstack) {
/* 21 */     return 16;
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack par1ItemStack, BlockState par2Block) {
/* 26 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack m_5922_(ItemStack itemstack, Level world, LivingEntity entity) {
/* 31 */     ItemStack retval = super.m_5922_(itemstack, world, entity);
/* 32 */     double x = entity.m_20185_();
/* 33 */     double y = entity.m_20186_();
/* 34 */     double z = entity.m_20189_();
/* 35 */     SukunaFingerFoodEatenProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/* 36 */     return retval;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\SukunaFingerItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */