/*     */ package net.mcreator.jujutsucraft;
/*     */ 
/*     */ import com.mojang.blaze3d.vertex.PoseStack;
/*     */ import com.mojang.math.Axis;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.client.renderer.MultiBufferSource;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemDisplayContext;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import software.bernie.geckolib.cache.object.GeoBone;
/*     */ import software.bernie.geckolib.core.animatable.GeoAnimatable;
/*     */ import software.bernie.geckolib.renderer.DynamicGeoEntityRenderer;
/*     */ import software.bernie.geckolib.renderer.GeoRenderer;
/*     */ import software.bernie.geckolib.renderer.layer.BlockAndItemGeoLayer;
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
/*     */ public class GenericItemLayer<T extends LivingEntity & GeoAnimatable>
/*     */   extends BlockAndItemGeoLayer<T>
/*     */ {
/*     */   private final DynamicGeoEntityRenderer<T> renderer;
/*     */   
/*     */   public GenericItemLayer(DynamicGeoEntityRenderer<T> renderer) {
/*  34 */     super((GeoRenderer)renderer);
/*  35 */     this.renderer = renderer;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected ItemStack getStackForBone(GeoBone bone, T animatable) {
/*  41 */     ItemStack mainHandItem = animatable.m_21205_();
/*  42 */     ItemStack offhandItem = animatable.m_21206_();
/*  43 */     ItemStack headItem = animatable.m_6844_(EquipmentSlot.HEAD);
/*     */ 
/*     */     
/*  46 */     Item item = headItem.m_41720_(); if (item instanceof ArmorItem) { ArmorItem armorItem = (ArmorItem)item;
/*  47 */       if (armorItem.m_40402_().m_20751_().equals("head")) {
/*  48 */         headItem = ItemStack.f_41583_;
/*     */       } }
/*     */ 
/*     */     
/*  52 */     switch (bone.getName()) {
/*     */       case "itemMainHand":
/*  54 */         return mainHandItem;
/*     */       case "itemOffHand":
/*  56 */         return offhandItem;
/*     */       case "itemMainHand2":
/*     */       case "itemMainHand3":
/*  59 */         return mainHandItem;
/*     */       case "itemOffHand2":
/*     */       case "itemOffHand3":
/*  62 */         return offhandItem;
/*     */       case "Head":
/*     */       case "armorHead":
/*  65 */         return headItem;
/*     */     } 
/*  67 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemDisplayContext getTransformTypeForStack(GeoBone bone, ItemStack stack, T animatable) {
/*  73 */     switch (bone.getName()) {
/*     */       case "itemOffHand":
/*     */       case "itemMainHand":
/*  76 */         return ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
/*     */       case "itemOffHand2":
/*     */       case "itemOffHand3":
/*     */       case "itemMainHand2":
/*     */       case "itemMainHand3":
/*  81 */         return ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
/*     */       case "Head":
/*     */       case "armorHead":
/*  84 */         return ItemDisplayContext.HEAD;
/*     */     } 
/*  86 */     return ItemDisplayContext.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void renderStackForBone(PoseStack poseStack, GeoBone bone, ItemStack stack, T animatable, MultiBufferSource bufferSource, float partialTick, int packedLight, int packedOverlay) {
/*  91 */     ItemStack mainHandItem = animatable.m_21205_();
/*  92 */     ItemStack offhandItem = animatable.m_21206_();
/*  93 */     ItemStack headItem = animatable.m_6844_(EquipmentSlot.HEAD);
/*  94 */     float scaleFactor = 1.0F;
/*     */     
/*  96 */     if (stack == mainHandItem || stack == offhandItem) {
/*  97 */       if (animatable instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade06Entity || animatable instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade013Entity)
/*     */       {
/*  99 */         scaleFactor = 2.75F;
/*     */       }
/* 101 */       if (animatable instanceof net.mcreator.jujutsucraft.entity.CursedSpiritGrade08Entity) {
/* 102 */         scaleFactor = 1.5F;
/*     */       }
/* 104 */       poseStack.m_85841_(scaleFactor, scaleFactor, scaleFactor);
/*     */       
/* 106 */       poseStack.m_252781_(Axis.f_252529_.m_252977_(-90.0F));
/* 107 */       if (stack.m_41720_() instanceof net.minecraft.world.item.ShieldItem && 
/* 108 */         stack == offhandItem) {
/* 109 */         poseStack.m_252880_(0.0F, -0.25F, 0.0F);
/* 110 */         poseStack.m_252781_(Axis.f_252403_.m_252977_(180.0F));
/*     */       }
/*     */     
/*     */     }
/* 114 */     else if (stack == headItem) {
/* 115 */       scaleFactor = 0.625F;
/* 116 */       poseStack.m_252880_(0.0F, 0.25F, 0.0F);
/* 117 */       poseStack.m_85841_(scaleFactor, scaleFactor, scaleFactor);
/*     */     } 
/* 119 */     super.renderStackForBone(poseStack, bone, stack, (GeoAnimatable)animatable, bufferSource, partialTick, packedLight, packedOverlay);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\GenericItemLayer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */