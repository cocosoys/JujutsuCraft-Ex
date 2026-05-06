/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import net.mcreator.jujutsucraft.entity.BulletKitchenKnifeEntity;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResultHolder;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.entity.projectile.AbstractArrow;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.ProjectileWeaponItem;
/*     */ import net.minecraft.world.item.Rarity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ 
/*     */ 
/*     */ public class KitchenKnifeItem
/*     */   extends Item
/*     */ {
/*     */   public KitchenKnifeItem() {
/*  28 */     super((new Item.Properties()).m_41503_(160).m_41497_(Rarity.COMMON));
/*     */   }
/*     */ 
/*     */   
/*     */   public int m_6473_() {
/*  33 */     return 4;
/*     */   }
/*     */ 
/*     */   
/*     */   public float m_8102_(ItemStack par1ItemStack, BlockState par2Block) {
/*  38 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/*  43 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/*  44 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/*  45 */       builder.putAll(super.m_7167_(equipmentSlot));
/*  46 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Item modifier", 4.0D, AttributeModifier.Operation.ADDITION));
/*  47 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Item modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/*  48 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/*  50 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/*  55 */     InteractionResultHolder<ItemStack> ar = InteractionResultHolder.m_19100_(entity.m_21120_(hand));
/*  56 */     if ((entity.m_150110_()).f_35937_ || findAmmo(entity) != ItemStack.f_41583_) {
/*  57 */       ar = InteractionResultHolder.m_19090_(entity.m_21120_(hand));
/*  58 */       entity.m_6672_(hand);
/*     */     } 
/*  60 */     return ar;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7579_(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
/*  65 */     itemstack.m_41622_(1, entity, i -> i.m_21166_(EquipmentSlot.MAINHAND));
/*  66 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_5551_(ItemStack itemstack, Level world, LivingEntity entity, int time) {
/*  71 */     if (!world.m_5776_() && entity instanceof ServerPlayer) { ServerPlayer player = (ServerPlayer)entity;
/*  72 */       ItemStack stack = findAmmo((Player)player);
/*  73 */       if ((player.m_150110_()).f_35937_ || stack != ItemStack.f_41583_) {
/*  74 */         BulletKitchenKnifeEntity projectile = BulletKitchenKnifeEntity.shoot(world, entity, world.m_213780_());
/*  75 */         itemstack.m_41622_(1, entity, e -> e.m_21190_(entity.m_7655_()));
/*  76 */         if ((player.m_150110_()).f_35937_) {
/*  77 */           projectile.f_36705_ = AbstractArrow.Pickup.CREATIVE_ONLY;
/*     */         }
/*  79 */         else if (stack.m_41763_()) {
/*  80 */           if (stack.m_220157_(1, world.m_213780_(), player)) {
/*  81 */             stack.m_41774_(1);
/*  82 */             stack.m_41721_(0);
/*  83 */             if (stack.m_41619_())
/*  84 */               player.m_150109_().m_36057_(stack); 
/*     */           } 
/*     */         } else {
/*  87 */           stack.m_41774_(1);
/*  88 */           if (stack.m_41619_()) {
/*  89 */             player.m_150109_().m_36057_(stack);
/*     */           }
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   private ItemStack findAmmo(Player player) {
/*  97 */     ItemStack stack = ProjectileWeaponItem.m_43010_((LivingEntity)player, e -> (e.m_41720_() == BulletKitchenKnifeEntity.PROJECTILE_ITEM.m_41720_()));
/*  98 */     if (stack == ItemStack.f_41583_) {
/*  99 */       for (int i = 0; i < (player.m_150109_()).f_35974_.size(); i++) {
/* 100 */         ItemStack teststack = (ItemStack)(player.m_150109_()).f_35974_.get(i);
/* 101 */         if (teststack != null && teststack.m_41720_() == BulletKitchenKnifeEntity.PROJECTILE_ITEM.m_41720_()) {
/* 102 */           stack = teststack;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/* 107 */     return stack;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\KitchenKnifeItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */