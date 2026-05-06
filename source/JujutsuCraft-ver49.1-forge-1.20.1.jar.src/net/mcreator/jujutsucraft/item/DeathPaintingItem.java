/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.item.renderer.DeathPaintingItemRenderer;
/*     */ import net.mcreator.jujutsucraft.procedures.DeathPaintingPlayerFinishesUsingItemProcedure;
/*     */ import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.food.FoodProperties;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Rarity;
/*     */ import net.minecraft.world.item.UseAnim;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*     */ import software.bernie.geckolib.animatable.GeoItem;
/*     */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*     */ import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
/*     */ import software.bernie.geckolib.core.animation.AnimatableManager;
/*     */ import software.bernie.geckolib.core.animation.AnimationController;
/*     */ import software.bernie.geckolib.core.animation.AnimationState;
/*     */ import software.bernie.geckolib.core.animation.RawAnimation;
/*     */ import software.bernie.geckolib.core.object.PlayState;
/*     */ import software.bernie.geckolib.util.GeckoLibUtil;
/*     */ 
/*     */ public class DeathPaintingItem
/*     */   extends Item
/*     */   implements GeoItem {
/*  30 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*  31 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  34 */   public DeathPaintingItem() { super((new Item.Properties()).m_41487_(9).m_41497_(Rarity.UNCOMMON).m_41489_((new FoodProperties.Builder()).m_38760_(2).m_38758_(1.0F).m_38765_()
/*     */           
/*  36 */           .m_38767_()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  65 */     this.prevAnim = "empty"; } public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
/*     */     return false;
/*     */   }
/*  68 */   private PlayState procedurePredicate(AnimationState event) { if ((!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED) || (!this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty"))) {
/*  69 */       if (!this.animationprocedure.equals(this.prevAnim))
/*  70 */         event.getController().forceAnimationReset(); 
/*  71 */       event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/*  72 */       if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/*  73 */         this.animationprocedure = "empty";
/*  74 */         event.getController().forceAnimationReset();
/*     */       } 
/*  76 */     } else if (this.animationprocedure.equals("empty")) {
/*  77 */       this.prevAnim = "empty";
/*  78 */       return PlayState.STOP;
/*     */     } 
/*  80 */     this.prevAnim = this.animationprocedure;
/*  81 */     return PlayState.CONTINUE; }
/*     */   public void initializeClient(Consumer<IClientItemExtensions> consumer) { super.initializeClient(consumer);
/*     */     consumer.accept(new IClientItemExtensions()
/*     */         {
/*     */           private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new DeathPaintingItemRenderer(); public BlockEntityWithoutLevelRenderer getCustomRenderer() { return this.renderer; }
/*  86 */         }); } public void registerControllers(AnimatableManager.ControllerRegistrar data) { AnimationController procedureController = new AnimationController((GeoAnimatable)this, "procedureController", 0, this::procedurePredicate);
/*  87 */     data.add(new AnimationController[] { procedureController });
/*  88 */     AnimationController idleController = new AnimationController((GeoAnimatable)this, "idleController", 0, this::idlePredicate);
/*  89 */     data.add(new AnimationController[] { idleController }); }
/*     */   private PlayState idlePredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) {
/*     */       event.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
/*     */       return PlayState.CONTINUE;
/*     */     } 
/*  94 */     return PlayState.STOP; } public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
/*     */ 
/*     */ 
/*     */   
/*     */   public UseAnim m_6164_(ItemStack itemstack) {
/*  99 */     return UseAnim.DRINK;
/*     */   }
/*     */ 
/*     */   
/*     */   public int m_8105_(ItemStack itemstack) {
/* 104 */     return 16;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack m_5922_(ItemStack itemstack, Level world, LivingEntity entity) {
/* 109 */     ItemStack retval = super.m_5922_(itemstack, world, entity);
/* 110 */     double x = entity.m_20185_();
/* 111 */     double y = entity.m_20186_();
/* 112 */     double z = entity.m_20189_();
/*     */     
/* 114 */     DeathPaintingPlayerFinishesUsingItemProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/* 115 */     return retval;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\DeathPaintingItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */