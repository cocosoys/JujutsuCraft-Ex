/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.item.renderer.SwordOptionItemRenderer;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.HumanoidArm;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Rarity;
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
/*     */ 
/*     */ public class SwordOptionItem
/*     */   extends Item
/*     */   implements GeoItem
/*     */ {
/*  36 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*  37 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  40 */   public SwordOptionItem() { super((new Item.Properties()).m_41487_(1).m_41497_(Rarity.COMMON));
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
/*  87 */     this.prevAnim = "empty"; }
/*     */   public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) { return false; } public void initializeClient(Consumer<IClientItemExtensions> consumer) { super.initializeClient(consumer); consumer.accept(new IClientItemExtensions() {
/*     */           private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new SwordOptionItemRenderer(); private static final HumanoidModel.ArmPose SwordOptionPose; public BlockEntityWithoutLevelRenderer getCustomRenderer() { return this.renderer; } static { SwordOptionPose = HumanoidModel.ArmPose.create("SwordOption", false, (model, entity, arm) -> { if (arm == HumanoidArm.LEFT) { model.f_102812_.f_104203_ += -45.0F; } else { model.f_102811_.f_104203_ += -45.0F; }  }); } public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) { if (!itemStack.m_41619_() && entityLiving.m_7655_() == hand) return SwordOptionPose;  return HumanoidModel.ArmPose.EMPTY; }
/*  90 */         }); } private PlayState procedurePredicate(AnimationState event) { if ((!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED) || (!this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty"))) {
/*  91 */       if (!this.animationprocedure.equals(this.prevAnim))
/*  92 */         event.getController().forceAnimationReset(); 
/*  93 */       event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/*  94 */       if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/*  95 */         this.animationprocedure = "empty";
/*  96 */         event.getController().forceAnimationReset();
/*     */       } 
/*  98 */     } else if (this.animationprocedure.equals("empty")) {
/*  99 */       this.prevAnim = "empty";
/* 100 */       return PlayState.STOP;
/*     */     } 
/* 102 */     this.prevAnim = this.animationprocedure;
/* 103 */     return PlayState.CONTINUE; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar data) {
/* 108 */     AnimationController procedureController = new AnimationController((GeoAnimatable)this, "procedureController", 0, this::procedurePredicate);
/* 109 */     data.add(new AnimationController[] { procedureController });
/* 110 */     AnimationController idleController = new AnimationController((GeoAnimatable)this, "idleController", 0, this::idlePredicate);
/* 111 */     data.add(new AnimationController[] { idleController }); } private PlayState idlePredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) {
/*     */       event.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
/*     */       return PlayState.CONTINUE;
/*     */     } 
/*     */     return PlayState.STOP; }
/* 116 */   public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
/*     */ 
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 121 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 122 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 123 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 124 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Item modifier", 4.0D, AttributeModifier.Operation.ADDITION));
/* 125 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Item modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/* 126 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/* 128 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\SwordOptionItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */