/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.BulletFlameProjectileEntity;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.InteractionHand;
/*    */ import net.minecraft.world.InteractionResultHolder;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.entity.projectile.AbstractArrow;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.ProjectileWeaponItem;
/*    */ import net.minecraft.world.item.Rarity;
/*    */ import net.minecraft.world.item.UseAnim;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class BulletFlameItem
/*    */   extends Item
/*    */ {
/*    */   public BulletFlameItem() {
/* 22 */     super((new Item.Properties()).m_41487_(1).m_41497_(Rarity.COMMON));
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAnim m_6164_(ItemStack itemstack) {
/* 27 */     return UseAnim.BOW;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_8105_(ItemStack itemstack) {
/* 32 */     return 72000;
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack par1ItemStack, BlockState par2Block) {
/* 37 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 42 */     InteractionResultHolder<ItemStack> ar = InteractionResultHolder.m_19100_(entity.m_21120_(hand));
/* 43 */     if ((entity.m_150110_()).f_35937_ || findAmmo(entity) != ItemStack.f_41583_) {
/* 44 */       ar = InteractionResultHolder.m_19090_(entity.m_21120_(hand));
/* 45 */       entity.m_6672_(hand);
/*    */     } 
/* 47 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5551_(ItemStack itemstack, Level world, LivingEntity entity, int time) {
/* 52 */     if (!world.m_5776_() && entity instanceof ServerPlayer) { ServerPlayer player = (ServerPlayer)entity;
/* 53 */       ItemStack stack = findAmmo((Player)player);
/* 54 */       if ((player.m_150110_()).f_35937_ || stack != ItemStack.f_41583_) {
/* 55 */         BulletFlameProjectileEntity projectile = BulletFlameProjectileEntity.shoot(world, entity, world.m_213780_());
/* 56 */         if ((player.m_150110_()).f_35937_) {
/* 57 */           projectile.f_36705_ = AbstractArrow.Pickup.CREATIVE_ONLY;
/*    */         }
/* 59 */         else if (stack.m_41763_()) {
/* 60 */           if (stack.m_220157_(1, world.m_213780_(), player)) {
/* 61 */             stack.m_41774_(1);
/* 62 */             stack.m_41721_(0);
/* 63 */             if (stack.m_41619_())
/* 64 */               player.m_150109_().m_36057_(stack); 
/*    */           } 
/*    */         } else {
/* 67 */           stack.m_41774_(1);
/* 68 */           if (stack.m_41619_()) {
/* 69 */             player.m_150109_().m_36057_(stack);
/*    */           }
/*    */         } 
/*    */       }  }
/*    */   
/*    */   }
/*    */   
/*    */   private ItemStack findAmmo(Player player) {
/* 77 */     ItemStack stack = ProjectileWeaponItem.m_43010_((LivingEntity)player, e -> (e.m_41720_() == BulletFlameProjectileEntity.PROJECTILE_ITEM.m_41720_()));
/* 78 */     if (stack == ItemStack.f_41583_) {
/* 79 */       for (int i = 0; i < (player.m_150109_()).f_35974_.size(); i++) {
/* 80 */         ItemStack teststack = (ItemStack)(player.m_150109_()).f_35974_.get(i);
/* 81 */         if (teststack != null && teststack.m_41720_() == BulletFlameProjectileEntity.PROJECTILE_ITEM.m_41720_()) {
/* 82 */           stack = teststack;
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 87 */     return stack;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\BulletFlameItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */