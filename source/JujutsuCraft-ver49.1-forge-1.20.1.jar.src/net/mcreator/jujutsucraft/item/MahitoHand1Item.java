/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.Random;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.ScheduledExecutorService;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.item.renderer.MahitoHand1ItemRenderer;
/*     */ import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.world.entity.ai.attributes.AttributeModifier;
/*     */ import net.minecraft.world.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.Rarity;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*     */ import software.bernie.geckolib.animatable.GeoItem;
/*     */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*     */ import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
/*     */ import software.bernie.geckolib.core.animation.AnimatableManager;
/*     */ import software.bernie.geckolib.core.animation.Animation;
/*     */ import software.bernie.geckolib.core.animation.AnimationController;
/*     */ import software.bernie.geckolib.core.animation.AnimationState;
/*     */ import software.bernie.geckolib.core.animation.RawAnimation;
/*     */ import software.bernie.geckolib.core.keyframe.event.SoundKeyframeEvent;
/*     */ import software.bernie.geckolib.core.object.PlayState;
/*     */ import software.bernie.geckolib.network.GeckoLibNetwork;
/*     */ import software.bernie.geckolib.util.ClientUtils;
/*     */ import software.bernie.geckolib.util.GeckoLibUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MahitoHand1Item
/*     */   extends Item
/*     */   implements GeoItem
/*     */ {
/*  48 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   
/*  50 */   private static final RawAnimation IDLE_ANIM = RawAnimation.begin().then("idle", Animation.LoopType.LOOP);
/*  51 */   private static final RawAnimation SPRINT_ANIM = RawAnimation.begin().then("sprint", Animation.LoopType.LOOP);
/*  52 */   private static final RawAnimation POPUP_ANIM = RawAnimation.begin().thenPlay("swing");
/*  53 */   private static final Random RANDOM = new Random();
/*     */   private boolean isSwinging = false;
/*  55 */   private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
/*     */   
/*  57 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  60 */   public MahitoHand1Item() { super((new Item.Properties()).m_41503_(1200).m_41497_(Rarity.COMMON));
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
/*  90 */     this.prevAnim = "empty";
/*     */     GeckoLibNetwork.registerSyncedAnimatable((GeoAnimatable)this); }
/*     */   public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) { return false; }
/*  93 */   private PlayState procedurePredicate(AnimationState event) { if ((!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED) || (!this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty"))) {
/*  94 */       if (!this.animationprocedure.equals(this.prevAnim))
/*  95 */         event.getController().forceAnimationReset(); 
/*  96 */       event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/*  97 */       if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/*  98 */         this.animationprocedure = "empty";
/*  99 */         event.getController().forceAnimationReset();
/*     */       } 
/* 101 */     } else if (this.animationprocedure.equals("empty")) {
/* 102 */       this.prevAnim = "empty";
/* 103 */       return PlayState.STOP;
/*     */     } 
/* 105 */     this.prevAnim = this.animationprocedure;
/* 106 */     return PlayState.CONTINUE; } public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*     */     super.initializeClient(consumer);
/*     */     consumer.accept(new IClientItemExtensions()
/*     */         {
/*     */           private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new MahitoHand1ItemRenderer(); public BlockEntityWithoutLevelRenderer getCustomRenderer() { return this.renderer; }
/*     */         });
/* 112 */   } public void registerControllers(AnimatableManager.ControllerRegistrar controllers) { controllers.add(new AnimationController[] { (new AnimationController((GeoAnimatable)this, "popup_controller", 1, state -> PlayState.STOP))
/* 113 */           .triggerableAnim("swing", POPUP_ANIM)
/* 114 */           .triggerableAnim("idle", IDLE_ANIM)
/* 115 */           .triggerableAnim("sprint", SPRINT_ANIM)
/* 116 */           .setSoundKeyframeHandler(state -> {
/*     */               Player player = ClientUtils.getClientPlayer();
/*     */             }) }); }
/*     */   private PlayState idlePredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) {
/*     */       event.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
/*     */       return PlayState.CONTINUE;
/*     */     } 
/* 123 */     return PlayState.STOP; } public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
/* 128 */     if (entity.m_21205_() == stack) {
/* 129 */       Level level = entity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 130 */         String animName = "swing";
/* 131 */         triggerAnim((Entity)entity, GeoItem.getOrAssignId(stack, serverLevel), "popup_controller", animName);
/* 132 */         this.isSwinging = true;
/* 133 */         int swingDuration = 10;
/* 134 */         this.scheduler.schedule(() -> Boolean.valueOf(this.isSwinging = false), swingDuration * 50L, TimeUnit.MILLISECONDS); }
/*     */     
/*     */     } 
/* 137 */     return super.onEntitySwing(stack, entity);
/*     */   }
/*     */   
/*     */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 141 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 142 */     String animName = "";
/* 143 */     if (!this.isSwinging && 
/* 144 */       entity instanceof LivingEntity) {
/* 145 */       Level level = entity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 146 */         if (selected) {
/* 147 */           animName = entity.m_20142_() ? "sprint" : "idle";
/*     */         } else {
/* 149 */           animName = "idle";
/*     */         } 
/* 151 */         triggerAnim(entity, GeoItem.getOrAssignId(itemstack, serverLevel), "popup_controller", animName); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 160 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 161 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 162 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 163 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Item modifier", 2.0D, AttributeModifier.Operation.ADDITION));
/* 164 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Item modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/* 165 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/* 167 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\MahitoHand1Item.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */