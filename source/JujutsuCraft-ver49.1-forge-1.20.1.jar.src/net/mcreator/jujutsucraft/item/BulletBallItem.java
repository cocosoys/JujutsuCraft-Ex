/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.BulletBallProjectileEntity;
/*    */ import net.mcreator.jujutsucraft.procedures.BulletBallCanUseRangedItemProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.BulletBallRangedItemUsedProcedure;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.entity.projectile.AbstractArrow;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.ProjectileWeaponItem;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class BulletBallItem
/*    */   extends Item
/*    */ {
/*    */   public BulletBallItem() {
/* 24 */     super((new Item.Properties()).m_41487_(4).m_41497_(Rarity.COMMON));
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6473_() {
/* 29 */     return -50;
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack par1ItemStack, BlockState par2Block) {
/* 34 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 39 */     InteractionResultHolder<ItemStack> ar = InteractionResultHolder.m_19100_(entity.m_21120_(hand));
/* 40 */     if ((entity.m_150110_()).f_35937_ || findAmmo(entity) != ItemStack.f_41583_) {
/* 41 */       ar = InteractionResultHolder.m_19090_(entity.m_21120_(hand));
/* 42 */       entity.m_6672_(hand);
/*    */     } 
/* 44 */     BulletBallRangedItemUsedProcedure.execute((Entity)entity, (ItemStack)ar.m_19095_());
/* 45 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 50 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 51 */     BulletBallCanUseRangedItemProcedure.execute(entity, itemstack);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5551_(ItemStack itemstack, Level world, LivingEntity entity, int time) {
/* 56 */     if (!world.m_5776_() && entity instanceof ServerPlayer) { ServerPlayer player = (ServerPlayer)entity;
/* 57 */       ItemStack stack = findAmmo((Player)player);
/* 58 */       if ((player.m_150110_()).f_35937_ || stack != ItemStack.f_41583_) {
/* 59 */         BulletBallProjectileEntity projectile = BulletBallProjectileEntity.shoot(world, entity, world.m_213780_());
/* 60 */         if ((player.m_150110_()).f_35937_) {
/* 61 */           projectile.f_36705_ = AbstractArrow.Pickup.CREATIVE_ONLY;
/*    */         }
/* 63 */         else if (stack.m_41763_()) {
/* 64 */           if (stack.m_220157_(1, world.m_213780_(), player)) {
/* 65 */             stack.m_41774_(1);
/* 66 */             stack.m_41721_(0);
/* 67 */             if (stack.m_41619_())
/* 68 */               player.m_150109_().m_36057_(stack); 
/*    */           } 
/*    */         } else {
/* 71 */           stack.m_41774_(1);
/* 72 */           if (stack.m_41619_()) {
/* 73 */             player.m_150109_().m_36057_(stack);
/*    */           }
/*    */         } 
/*    */       }  }
/*    */   
/*    */   }
/*    */   
/*    */   private ItemStack findAmmo(Player player) {
/* 81 */     ItemStack stack = ProjectileWeaponItem.m_43010_((LivingEntity)player, e -> (e.m_41720_() == BulletBallProjectileEntity.PROJECTILE_ITEM.m_41720_()));
/* 82 */     if (stack == ItemStack.f_41583_) {
/* 83 */       for (int i = 0; i < (player.m_150109_()).f_35974_.size(); i++) {
/* 84 */         ItemStack teststack = (ItemStack)(player.m_150109_()).f_35974_.get(i);
/* 85 */         if (teststack != null && teststack.m_41720_() == BulletBallProjectileEntity.PROJECTILE_ITEM.m_41720_()) {
/* 86 */           stack = teststack;
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 91 */     return stack;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\BulletBallItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */