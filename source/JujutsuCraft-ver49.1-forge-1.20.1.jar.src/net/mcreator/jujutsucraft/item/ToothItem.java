/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.entity.BulletToothEntity;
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
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class ToothItem
/*    */   extends Item
/*    */ {
/*    */   public ToothItem() {
/* 21 */     super((new Item.Properties()).m_41487_(64).m_41497_(Rarity.COMMON));
/*    */   }
/*    */ 
/*    */   
/*    */   public float m_8102_(ItemStack par1ItemStack, BlockState par2Block) {
/* 26 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 31 */     InteractionResultHolder<ItemStack> ar = InteractionResultHolder.m_19100_(entity.m_21120_(hand));
/* 32 */     if ((entity.m_150110_()).f_35937_ || findAmmo(entity) != ItemStack.f_41583_) {
/* 33 */       ar = InteractionResultHolder.m_19090_(entity.m_21120_(hand));
/* 34 */       entity.m_6672_(hand);
/*    */     } 
/* 36 */     return ar;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5551_(ItemStack itemstack, Level world, LivingEntity entity, int time) {
/* 41 */     if (!world.m_5776_() && entity instanceof ServerPlayer) { ServerPlayer player = (ServerPlayer)entity;
/* 42 */       ItemStack stack = findAmmo((Player)player);
/* 43 */       if ((player.m_150110_()).f_35937_ || stack != ItemStack.f_41583_) {
/* 44 */         BulletToothEntity projectile = BulletToothEntity.shoot(world, entity, world.m_213780_());
/* 45 */         if ((player.m_150110_()).f_35937_) {
/* 46 */           projectile.f_36705_ = AbstractArrow.Pickup.CREATIVE_ONLY;
/*    */         }
/* 48 */         else if (stack.m_41763_()) {
/* 49 */           if (stack.m_220157_(1, world.m_213780_(), player)) {
/* 50 */             stack.m_41774_(1);
/* 51 */             stack.m_41721_(0);
/* 52 */             if (stack.m_41619_())
/* 53 */               player.m_150109_().m_36057_(stack); 
/*    */           } 
/*    */         } else {
/* 56 */           stack.m_41774_(1);
/* 57 */           if (stack.m_41619_()) {
/* 58 */             player.m_150109_().m_36057_(stack);
/*    */           }
/*    */         } 
/*    */       }  }
/*    */   
/*    */   }
/*    */   
/*    */   private ItemStack findAmmo(Player player) {
/* 66 */     ItemStack stack = ProjectileWeaponItem.m_43010_((LivingEntity)player, e -> (e.m_41720_() == BulletToothEntity.PROJECTILE_ITEM.m_41720_()));
/* 67 */     if (stack == ItemStack.f_41583_) {
/* 68 */       for (int i = 0; i < (player.m_150109_()).f_35974_.size(); i++) {
/* 69 */         ItemStack teststack = (ItemStack)(player.m_150109_()).f_35974_.get(i);
/* 70 */         if (teststack != null && teststack.m_41720_() == BulletToothEntity.PROJECTILE_ITEM.m_41720_()) {
/* 71 */           stack = teststack;
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 76 */     return stack;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ToothItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */