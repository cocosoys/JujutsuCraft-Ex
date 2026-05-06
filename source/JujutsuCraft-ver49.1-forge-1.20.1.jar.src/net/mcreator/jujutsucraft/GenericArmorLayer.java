/*     */ package net.mcreator.jujutsucraft;
/*     */ 
/*     */ import javax.annotation.Nonnull;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import software.bernie.geckolib.cache.object.GeoBone;
/*     */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*     */ import software.bernie.geckolib.renderer.DynamicGeoEntityRenderer;
/*     */ import software.bernie.geckolib.renderer.GeoRenderer;
/*     */ import software.bernie.geckolib.renderer.layer.ItemArmorGeoLayer;
/*     */ 
/*     */ public class GenericArmorLayer<T extends LivingEntity & GeoAnimatable>
/*     */   extends ItemArmorGeoLayer<T> {
/*     */   public GenericArmorLayer(DynamicGeoEntityRenderer<T> geoRenderer) {
/*  19 */     super((GeoRenderer)geoRenderer);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected ItemStack getArmorItemForBone(GeoBone bone, T animatable) {
/*  25 */     String bone_name = bone.getName();
/*     */     
/*  27 */     switch (bone_name) {
/*     */       case "LeftLeg2":
/*     */       case "RightLeg2":
/*     */       case "armorLeftBoot":
/*     */       case "armorRightBoot":
/*  32 */         return this.bootsStack;
/*     */       case "LeftLeg":
/*     */       case "RightLeg":
/*     */       case "armorLeftLeg":
/*     */       case "armorRightLeg":
/*  37 */         return this.leggingsStack;
/*     */       case "Body":
/*     */       case "LeftArm":
/*     */       case "RightArm":
/*     */       case "armorBody":
/*     */       case "armorLeftArm":
/*     */       case "armorRightArm":
/*  44 */         return this.chestplateStack;
/*     */       case "Head":
/*     */       case "hat":
/*     */       case "armorHead":
/*  48 */         return this.helmetStack;
/*     */     } 
/*  50 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   protected EquipmentSlot getEquipmentSlotForBone(GeoBone bone, ItemStack stack, T animatable) {
/*  57 */     String bone_name = bone.getName();
/*  58 */     switch (bone_name) {
/*     */       case "LeftLeg2":
/*     */       case "RightLeg2":
/*     */       case "armorLeftBoot":
/*     */       case "armorRightBoot":
/*  63 */         return EquipmentSlot.FEET;
/*     */       case "LeftLeg":
/*     */       case "armorLeftLeg":
/*  66 */         return EquipmentSlot.LEGS;
/*     */       case "Body":
/*     */       case "armorBody":
/*  69 */         return EquipmentSlot.CHEST;
/*     */       case "Head":
/*     */       case "armorHead":
/*  72 */         return EquipmentSlot.HEAD;
/*     */     } 
/*  74 */     return super.getEquipmentSlotForBone(bone, stack, (LivingEntity)animatable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nonnull
/*     */   protected ModelPart getModelPartForBone(GeoBone bone, EquipmentSlot slot, ItemStack stack, T animatable, HumanoidModel<?> baseModel) {
/*  81 */     String bone_name = bone.getName();
/*     */     
/*  83 */     switch (bone_name) {
/*     */       case "LeftLeg":
/*     */       case "LeftLeg2":
/*     */       case "armorLeftLeg":
/*     */       case "armorLeftBoot":
/*  88 */         return baseModel.f_102814_;
/*     */       case "RightLeg":
/*     */       case "RightLeg2":
/*     */       case "armorRightLeg":
/*     */       case "armorRightBoot":
/*  93 */         return baseModel.f_102813_;
/*     */       case "RightArm":
/*     */       case "armorRightArm":
/*  96 */         return baseModel.f_102811_;
/*     */       case "LeftArm":
/*     */       case "armorLeftArm":
/*  99 */         return baseModel.f_102812_;
/*     */       case "Body":
/*     */       case "armorBody":
/* 102 */         return baseModel.f_102810_;
/*     */       case "Head":
/*     */       case "hat":
/*     */       case "armorHead":
/* 106 */         return baseModel.f_102808_;
/*     */     } 
/* 108 */     return super.getModelPartForBone(bone, slot, stack, (LivingEntity)animatable, baseModel);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\GenericArmorLayer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */