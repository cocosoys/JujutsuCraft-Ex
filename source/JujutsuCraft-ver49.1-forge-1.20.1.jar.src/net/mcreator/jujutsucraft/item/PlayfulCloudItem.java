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
/*     */ import net.mcreator.jujutsucraft.item.renderer.PlayfulCloudItemRenderer;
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
/*     */ public class PlayfulCloudItem
/*     */   extends Item
/*     */   implements GeoItem
/*     */ {
/*  53 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*     */ 
/*     */   
/*  56 */   private static final RawAnimation IDLE_ANIM = RawAnimation.begin().then("idle", Animation.LoopType.LOOP);
/*  57 */   private static final RawAnimation SPRINT_ANIM = RawAnimation.begin().then("sprint", Animation.LoopType.LOOP);
/*  58 */   private static final RawAnimation POPUP_ANIM = RawAnimation.begin().thenPlay("swing");
/*  59 */   private static final RawAnimation POPUP_ANIM2 = RawAnimation.begin().thenPlay("swing2");
/*  60 */   private static final Random RANDOM = new Random();
/*     */   private boolean isSwinging = false;
/*  62 */   private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
/*     */ 
/*     */   
/*  65 */   public String animationprocedure = "empty";
/*     */   String prevAnim;
/*     */   
/*  68 */   public PlayfulCloudItem() { super((new Item.Properties()).m_41503_(2831).m_41497_(Rarity.EPIC));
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
/* 106 */     return PlayState.CONTINUE; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
/* 113 */     controllers.add(new AnimationController[] { (new AnimationController((GeoAnimatable)this, "popup_controller", 1, state -> PlayState.STOP))
/* 114 */           .triggerableAnim("swing", POPUP_ANIM)
/* 115 */           .triggerableAnim("swing2", POPUP_ANIM2)
/* 116 */           .triggerableAnim("idle", IDLE_ANIM)
/* 117 */           .triggerableAnim("sprint", SPRINT_ANIM)
/* 118 */           .setSoundKeyframeHandler(state -> {
/*     */               Player player = ClientUtils.getClientPlayer();
/*     */             }) });
/*     */   } public void initializeClient(Consumer<IClientItemExtensions> consumer) { super.initializeClient(consumer);
/*     */     consumer.accept(new IClientItemExtensions() {
/*     */           private final BlockEntityWithoutLevelRenderer renderer = (BlockEntityWithoutLevelRenderer)new PlayfulCloudItemRenderer(); public BlockEntityWithoutLevelRenderer getCustomRenderer() { return this.renderer; }
/*     */         }); } public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 125 */     return this.cache;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
/* 130 */     if (entity.m_21205_() == stack) {
/* 131 */       Level level = entity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 132 */         String animName = RANDOM.nextBoolean() ? "swing" : "swing2";
/* 133 */         triggerAnim((Entity)entity, GeoItem.getOrAssignId(stack, serverLevel), "popup_controller", animName);
/* 134 */         this.isSwinging = true;
/* 135 */         int swingDuration = 10;
/* 136 */         this.scheduler.schedule(() -> Boolean.valueOf(this.isSwinging = false), swingDuration * 50L, TimeUnit.MILLISECONDS); }
/*     */     
/*     */     } 
/* 139 */     return super.onEntitySwing(stack, entity);
/*     */   }
/*     */   
/*     */   public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 143 */     super.m_6883_(itemstack, world, entity, slot, selected);
/* 144 */     String animName = "";
/* 145 */     if (!this.isSwinging && 
/* 146 */       entity instanceof LivingEntity) {
/* 147 */       Level level = entity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 148 */         if (selected) {
/* 149 */           animName = entity.m_20142_() ? "sprint" : "idle";
/*     */         } else {
/* 151 */           animName = "idle";
/*     */         } 
/* 153 */         triggerAnim(entity, GeoItem.getOrAssignId(itemstack, serverLevel), "popup_controller", animName); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int m_6473_() {
/* 162 */     return 9;
/*     */   }
/*     */ 
/*     */   
/*     */   public Multimap<Attribute, AttributeModifier> m_7167_(EquipmentSlot equipmentSlot) {
/* 167 */     if (equipmentSlot == EquipmentSlot.MAINHAND) {
/* 168 */       ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
/* 169 */       builder.putAll(super.m_7167_(equipmentSlot));
/* 170 */       builder.put(Attributes.f_22281_, new AttributeModifier(f_41374_, "Item modifier", 10.0D, AttributeModifier.Operation.ADDITION));
/* 171 */       builder.put(Attributes.f_22283_, new AttributeModifier(f_41375_, "Item modifier", -2.4D, AttributeModifier.Operation.ADDITION));
/* 172 */       return (Multimap<Attribute, AttributeModifier>)builder.build();
/*     */     } 
/* 174 */     return super.m_7167_(equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8096_(BlockState state) {
/* 179 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 184 */     super.m_7373_(itemstack, level, list, flag);
/* 185 */     list.add(Component.m_237113_("Special Grade Cursed Tool"));
/* 186 */     list.add(Component.m_237113_("[Ability] Powerful Attack Power and Knockback Power"));
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\PlayfulCloudItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */