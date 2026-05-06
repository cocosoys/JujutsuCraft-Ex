/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelmahito_phase2;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundEvents;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.ArmorMaterial;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class ArmorInstantSpiritBodyofDistortedKillingItem
/*     */   extends ArmorItem
/*     */ {
/*     */   public ArmorInstantSpiritBodyofDistortedKillingItem(ArmorItem.Type type, Item.Properties properties) {
/*  30 */     super(new ArmorMaterial()
/*     */         {
/*     */           public int m_266425_(ArmorItem.Type type) {
/*  33 */             (new int[4])[0] = 13; (new int[4])[1] = 15; (new int[4])[2] = 16; (new int[4])[3] = 11; return (new int[4])[type.m_266308_().m_20749_()] * 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_7366_(ArmorItem.Type type) {
/*  38 */             (new int[4])[0] = 1; (new int[4])[1] = 2; (new int[4])[2] = 6; (new int[4])[3] = 2; return (new int[4])[type.m_266308_().m_20749_()];
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_6646_() {
/*  43 */             return 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public SoundEvent m_7344_() {
/*  48 */             return SoundEvents.f_271165_;
/*     */           }
/*     */ 
/*     */           
/*     */           public Ingredient m_6230_() {
/*  53 */             return Ingredient.m_151265_();
/*     */           }
/*     */ 
/*     */           
/*     */           public String m_6082_() {
/*  58 */             return "armor_instant_spirit_bodyof_distorted_killing";
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6651_() {
/*  63 */             return 0.25F;
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6649_() {
/*  68 */             return 0.01F;
/*     */           }
/*     */         },  type, properties);
/*     */   }
/*     */   
/*     */   public static class Helmet extends ArmorInstantSpiritBodyofDistortedKillingItem {
/*     */     public Helmet() {
/*  75 */       super(ArmorItem.Type.HELMET, new Item.Properties());
/*     */     }
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*  80 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/*  84 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(
/*  85 */                         Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/*  86 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/*  87 */                         Collections.emptyList(), Collections.emptyMap()))));
/*  88 */               armorModel.f_102817_ = living.m_6144_();
/*  89 */               armorModel.f_102609_ = defaultModel.f_102609_;
/*  90 */               armorModel.f_102610_ = living.m_6162_();
/*  91 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/*  98 */       return "jujutsucraft:textures/entities/mahito_phase2_head.png"; } } class null implements IClientItemExtensions {
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 104 */   } public static class Chestplate extends ArmorInstantSpiritBodyofDistortedKillingItem { public Chestplate() { super(ArmorItem.Type.CHESTPLATE, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 109 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/* 113 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).body, "left_arm", (new Modelmahito_phase2(
/* 114 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).left_arm, "right_arm", (new Modelmahito_phase2(
/* 115 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).right_arm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 116 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/* 117 */               armorModel.f_102817_ = living.m_6144_();
/* 118 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 119 */               armorModel.f_102610_ = living.m_6162_();
/* 120 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 127 */       return "jujutsucraft:textures/entities/mahito_phase2__body.png"; } } class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT) public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).body, "left_arm", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).left_arm, "right_arm", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).right_arm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 133 */   } public static class Leggings extends ArmorInstantSpiritBodyofDistortedKillingItem { public Leggings() { super(ArmorItem.Type.LEGGINGS, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 138 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/* 143 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).left_leg, "right_leg", (new Modelmahito_phase2(
/* 144 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).right_leg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 145 */                         Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/* 146 */                         Collections.emptyList(), Collections.emptyMap()))));
/* 147 */               armorModel.f_102817_ = living.m_6144_();
/* 148 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 149 */               armorModel.f_102610_ = living.m_6162_();
/* 150 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 157 */       return "jujutsucraft:textures/entities/mahito_phase2__body.png";
/*     */     } }
/*     */ 
/*     */   
/*     */   class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT)
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/*     */       HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).left_leg, "right_leg", (new Modelmahito_phase2(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahito_phase2.LAYER_LOCATION))).right_leg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ArmorInstantSpiritBodyofDistortedKillingItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */