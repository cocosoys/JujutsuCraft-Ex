/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.renderer.MythicalBeastAmberArmorRenderer;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundEvents;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.ArmorMaterial;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.TooltipFlag;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*     */ import software.bernie.geckolib.animatable.GeoItem;
/*     */ import software.bernie.geckolib.constant.DataTickets;
/*     */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*     */ import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
/*     */ import software.bernie.geckolib.core.animation.AnimatableManager;
/*     */ import software.bernie.geckolib.core.animation.AnimationController;
/*     */ import software.bernie.geckolib.core.animation.AnimationState;
/*     */ import software.bernie.geckolib.core.animation.RawAnimation;
/*     */ import software.bernie.geckolib.core.object.PlayState;
/*     */ import software.bernie.geckolib.renderer.GeoArmorRenderer;
/*     */ import software.bernie.geckolib.util.GeckoLibUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MythicalBeastAmberItem
/*     */   extends ArmorItem
/*     */   implements GeoItem
/*     */ {
/*  39 */   private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
/*  40 */   public String animationprocedure = "empty"; String prevAnim; public void initializeClient(Consumer<IClientItemExtensions> consumer) { consumer.accept(new IClientItemExtensions() {
/*     */           private GeoArmorRenderer<?> renderer; public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) { if (this.renderer == null)
/*     */               this.renderer = (GeoArmorRenderer<?>)new MythicalBeastAmberArmorRenderer();  this.renderer.prepForRender((Entity)livingEntity, itemStack, equipmentSlot, original); return (HumanoidModel<?>)this.renderer; }
/*  43 */         }); } public MythicalBeastAmberItem(ArmorItem.Type type, Item.Properties properties) { super(new ArmorMaterial()
/*     */         {
/*     */           public int m_266425_(ArmorItem.Type type) {
/*  46 */             (new int[4])[0] = 13; (new int[4])[1] = 15; (new int[4])[2] = 16; (new int[4])[3] = 11; return (new int[4])[type.m_266308_().m_20749_()] * 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_7366_(ArmorItem.Type type) {
/*  51 */             (new int[4])[0] = 0; (new int[4])[1] = 0; (new int[4])[2] = 0; (new int[4])[3] = 0; return (new int[4])[type.m_266308_().m_20749_()];
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_6646_() {
/*  56 */             return 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public SoundEvent m_7344_() {
/*  61 */             return SoundEvents.f_271165_;
/*     */           }
/*     */ 
/*     */           
/*     */           public Ingredient m_6230_() {
/*  66 */             return Ingredient.m_151265_();
/*     */           }
/*     */ 
/*     */           
/*     */           public String m_6082_() {
/*  71 */             return "mythical_beast_amber";
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6651_() {
/*  76 */             return 0.0F;
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6649_() {
/*  81 */             return 0.0F;
/*     */           }
/*     */         },  type, properties);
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
/* 118 */     this.prevAnim = "empty"; }
/*     */   
/*     */   private PlayState procedurePredicate(AnimationState event) {
/* 121 */     if ((!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED) || (!this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty"))) {
/* 122 */       if (!this.animationprocedure.equals(this.prevAnim))
/* 123 */         event.getController().forceAnimationReset(); 
/* 124 */       event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
/* 125 */       if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
/* 126 */         this.animationprocedure = "empty";
/* 127 */         event.getController().forceAnimationReset();
/*     */       } 
/* 129 */       Entity entity = (Entity)event.getData(DataTickets.ENTITY);
/* 130 */       if (entity instanceof net.minecraft.world.entity.decoration.ArmorStand) {
/* 131 */         return PlayState.CONTINUE;
/*     */       }
/* 133 */       return PlayState.CONTINUE;
/* 134 */     }  if (this.animationprocedure.equals("empty")) {
/* 135 */       this.prevAnim = "empty";
/* 136 */       return PlayState.STOP;
/*     */     } 
/* 138 */     this.prevAnim = this.animationprocedure;
/* 139 */     return PlayState.CONTINUE; } public void m_7373_(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) { super.m_7373_(itemstack, world, list, flag); }
/*     */   private PlayState predicate(AnimationState event) { if (this.animationprocedure.equals("empty")) {
/*     */       event.getController().setAnimation(RawAnimation.begin().thenLoop("idle")); Entity entity = (Entity)event.getData(DataTickets.ENTITY); if (entity instanceof net.minecraft.world.entity.decoration.ArmorStand)
/*     */         return PlayState.CONTINUE;  return PlayState.CONTINUE;
/*     */     }  return PlayState.STOP; }
/* 144 */   public void registerControllers(AnimatableManager.ControllerRegistrar data) { data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "controller", 5, this::predicate) });
/* 145 */     data.add(new AnimationController[] { new AnimationController((GeoAnimatable)this, "procedureController", 5, this::procedurePredicate) }); }
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimatableInstanceCache getAnimatableInstanceCache() {
/* 150 */     return this.cache;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\MythicalBeastAmberItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */