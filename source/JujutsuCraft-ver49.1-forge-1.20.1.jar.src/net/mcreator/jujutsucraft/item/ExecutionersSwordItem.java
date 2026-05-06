/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.item.renderer.ExecutionersSwordItemRenderer;
/*     */ import net.mcreator.jujutsucraft.procedures.ExecutionersSwordItemInInventoryTickProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.GavelRightclickedProcedure;
/*     */ import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResultHolder;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Rarity;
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
/*     */ 
/*     */ public class ExecutionersSwordItem
/*     */   extends Item
/*     */   implements GeoItem
/*     */ {
/*  39 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*  40 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  43 */   public ExecutionersSwordItem() { super((new Item.Properties()).m_41487_(1).m_41497_(Rarity.COMMON));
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
/*  72 */     this.prevAnim = "empty"; } public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
/*     */     return false;
/*     */   }
/*  75 */   private PlayState procedurePredicate(AnimationState event) { if ((!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED) || (!this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty"))) {
/*  76 */       if (!this.animationprocedure.equals(this.prevAnim))
/*  77 */         event.getController().forceAnimationReset(); 
/*  78 */       event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/*  79 */       if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/*  80 */         this.animationprocedure = "empty";
/*  81 */         event.getController().forceAnimationReset();
/*     */       } 
/*  83 */     } else if (this.animationprocedure.equals("empty")) {
/*  84 */       this.prevAnim = "empty";
/*  85 */       return PlayState.STOP;
/*     */     } 
/*  87 */     this.prevAnim = this.animationprocedure;
/*  88 */     return PlayState.CONTINUE; }
/*     */   public void initializeClient(Consumer<IClientItemExtensions> consumer) { super.initializeClient(consumer);
/*     */     consumer.accept(new IClientItemExtensions()
/*     */         {
/*     */           private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new ExecutionersSwordItemRenderer(); public BlockEntityWithoutLevelRenderer getCustomRenderer() { return this.renderer; }
/*  93 */         }); } public void registerControllers(AnimatableManager.ControllerRegistrar data) { AnimationController procedureController = new AnimationController((GeoAnimatable)this, "procedureController", 0, this::procedurePredicate);
/*  94 */     data.add(new AnimationController[] { procedureController });
/*  95 */     AnimationController idleController = new AnimationController((GeoAnimatable)this, "idleController", 0, this::idlePredicate);
/*  96 */     data.add(new AnimationController[] { idleController }); }
/*     */   private PlayState idlePredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) {
/*     */       event.getController().setAnimation(RawAnimation.begin().thenLoop("sword_idle"));
/*     */       return PlayState.CONTINUE;
/*     */     } 
/* 101 */     return PlayState.STOP; } public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
/*     */ 
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 106 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 107 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 108 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 109 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Item modifier", 3.0D, AttributeModifier.Operation.ADDITION));
/* 110 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Item modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/* 111 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/* 113 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResultHolder<ItemStack> m_7203_(Level world, Player entity, InteractionHand hand) {
/* 118 */     InteractionResultHolder<ItemStack> ar = super.m_7203_(world, entity, hand);
/* 119 */     ItemStack itemstack = (ItemStack)ar.m_19095_();
/* 120 */     double x = entity.m_20185_();
/* 121 */     double y = entity.m_20186_();
/* 122 */     double z = entity.m_20189_();
/*     */     
/* 124 */     GavelRightclickedProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/* 125 */     return ar;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 130 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 131 */     ExecutionersSwordItemInInventoryTickProcedure.execute((LevelAccessor)world, itemstack);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ExecutionersSwordItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */