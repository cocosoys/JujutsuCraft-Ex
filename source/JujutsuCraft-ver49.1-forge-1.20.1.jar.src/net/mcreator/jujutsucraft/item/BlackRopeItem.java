/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMultimap;
/*     */ import com.google.common.collect.Multimap;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.ScheduledExecutorService;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.item.renderer.BlackRopeItemRenderer;
/*     */ import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
/*     */ import net.minecraft.network.chat.Component;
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
/*     */ import net.minecraft.world.item.TooltipFlag;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.block.state.BlockState;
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
/*     */ 
/*     */ public class BlackRopeItem
/*     */   extends Item
/*     */   implements GeoItem
/*     */ {
/*  53 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */   
/*  55 */   private static final RawAnimation IDLE_ANIM = RawAnimation.begin().then("idle", Animation.LoopType.LOOP);
/*  56 */   private static final RawAnimation SPRINT_ANIM = RawAnimation.begin().then("sprint", Animation.LoopType.LOOP);
/*  57 */   private static final RawAnimation POPUP_ANIM = RawAnimation.begin().thenPlay("swing");
/*  58 */   private static final Random RANDOM = new Random();
/*     */   private boolean isSwinging = false;
/*  60 */   private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
/*     */   
/*  62 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  65 */   public BlackRopeItem() { super((new Item.Properties()).m_41503_(2031).m_41497_(Rarity.EPIC));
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
/*  95 */     this.prevAnim = "empty";
/*     */     GeckoLibNetwork.registerSyncedAnimatable((GeoAnimatable)this); }
/*     */   public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) { return false; }
/*  98 */   private PlayState procedurePredicate(AnimationState event) { if ((!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED) || (!this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty"))) {
/*  99 */       if (!this.animationprocedure.equals(this.prevAnim))
/* 100 */         event.getController().forceAnimationReset(); 
/* 101 */       event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 102 */       if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 103 */         this.animationprocedure = "empty";
/* 104 */         event.getController().forceAnimationReset();
/*     */       } 
/* 106 */     } else if (this.animationprocedure.equals("empty")) {
/* 107 */       this.prevAnim = "empty";
/* 108 */       return PlayState.STOP;
/*     */     } 
/* 110 */     this.prevAnim = this.animationprocedure;
/* 111 */     return PlayState.CONTINUE; } public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*     */     super.initializeClient(consumer);
/*     */     consumer.accept(new IClientItemExtensions()
/*     */         {
/*     */           private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new BlackRopeItemRenderer(); public BlockEntityWithoutLevelRenderer getCustomRenderer() { return this.renderer; }
/*     */         });
/* 117 */   } public void registerControllers(AnimatableManager.ControllerRegistrar controllers) { controllers.add(new AnimationController[] { (new AnimationController((GeoAnimatable)this, "popup_controller", 1, state -> PlayState.STOP))
/* 118 */           .triggerableAnim("swing", POPUP_ANIM)
/* 119 */           .triggerableAnim("idle", IDLE_ANIM)
/* 120 */           .triggerableAnim("sprint", SPRINT_ANIM)
/* 121 */           .setSoundKeyframeHandler(state -> {
/*     */               Player player = ClientUtils.getClientPlayer();
/*     */             }) }); }
/*     */   private PlayState idlePredicate(AnimationState event) { if (this.animationprocedure.equals("empty")) {
/*     */       event.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
/*     */       return PlayState.CONTINUE;
/*     */     } 
/* 128 */     return PlayState.STOP; } public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
/* 133 */     if (entity.m_21205_() == stack) {
/* 134 */       Level level = entity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 135 */         String animName = "swing";
/* 136 */         triggerAnim((Entity)entity, GeoItem.getOrAssignId(stack, serverLevel), "popup_controller", animName);
/* 137 */         this.isSwinging = true;
/* 138 */         int swingDuration = 10;
/* 139 */         this.scheduler.schedule(() -> Boolean.valueOf(this.isSwinging = false), swingDuration * 50L, TimeUnit.MILLISECONDS); }
/*     */     
/*     */     } 
/* 142 */     return super.onEntitySwing(stack, entity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 147 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 148 */     String animName = "";
/* 149 */     if (!this.isSwinging && 
/* 150 */       entity instanceof LivingEntity) {
/* 151 */       Level level = entity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 152 */         if (selected) {
/* 153 */           animName = entity.m_20142_() ? "sprint" : "idle";
/*     */         } else {
/* 155 */           animName = "idle";
/*     */         } 
/* 157 */         triggerAnim(entity, GeoItem.getOrAssignId(itemstack, serverLevel), "popup_controller", animName); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int m_6473_() {
/* 166 */     return 9;
/*     */   }
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 171 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 172 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 173 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 174 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Item modifier", 2.0D, AttributeModifier.Operation.ADDITION));
/* 175 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Item modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/* 176 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/* 178 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8096_(BlockState state) {
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 188 */     super.m_7373_(itemstack, level, list, flag);
/* 189 */     list.add(Component.m_237113_("Special Grade Cursed Tool"));
/* 190 */     list.add(Component.m_237113_("[Ability] Disrupt and cancel out the effects of other cursed techniques"));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\BlackRopeItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */