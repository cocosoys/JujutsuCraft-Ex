/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelclothes_zenin;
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
/*     */ public abstract class ClothesZeninItem
/*     */   extends ArmorItem
/*     */ {
/*     */   public ClothesZeninItem(ArmorItem.Type type, Item.Properties properties) {
/*  30 */     super(new ArmorMaterial()
/*     */         {
/*     */           public int m_266425_(ArmorItem.Type type) {
/*  33 */             (new int[4])[0] = 13; (new int[4])[1] = 15; (new int[4])[2] = 16; (new int[4])[3] = 11; return (new int[4])[type.m_266308_().m_20749_()] * 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_7366_(ArmorItem.Type type) {
/*  38 */             (new int[4])[0] = 0; (new int[4])[1] = 0; (new int[4])[2] = 0; (new int[4])[3] = 0; return (new int[4])[type.m_266308_().m_20749_()];
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_6646_() {
/*  43 */             return 9;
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
/*  58 */             return "clothes_zenin";
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6651_() {
/*  63 */             return 0.0F;
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6649_() {
/*  68 */             return 0.0F;
/*     */           }
/*     */         },  type, properties);
/*     */   }
/*     */   
/*     */   public static class Chestplate extends ClothesZeninItem {
/*     */     public Chestplate() {
/*  75 */       super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
/*     */     }
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*  80 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/*  84 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorBody, "left_arm", (new Modelclothes_zenin(
/*  85 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorLeftArm, "right_arm", (new Modelclothes_zenin(
/*  86 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorRightArm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/*  87 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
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
/*  98 */       return "jujutsucraft:textures/entities/clothes_zenin_chestplate.png"; } } class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT) public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorBody, "left_arm", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorLeftArm, "right_arm", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorRightArm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 104 */   } public static class Leggings extends ClothesZeninItem { public Leggings() { super(ArmorItem.Type.LEGGINGS, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 109 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/* 114 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorLeftLeg, "right_leg", (new Modelclothes_zenin(
/* 115 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorRightLeg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 116 */                         Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/* 117 */                         Collections.emptyList(), Collections.emptyMap()))));
/* 118 */               armorModel.f_102817_ = living.m_6144_();
/* 119 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 120 */               armorModel.f_102610_ = living.m_6162_();
/* 121 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 128 */       return "jujutsucraft:textures/entities/clothes_zenin_boots.png"; } } class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT) public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorLeftLeg, "right_leg", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorRightLeg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 134 */   } public static class Boots extends ClothesZeninItem { public Boots() { super(ArmorItem.Type.BOOTS, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 139 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/* 144 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorLeftBoot, "right_leg", (new Modelclothes_zenin(
/* 145 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorRightBoot, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 146 */                         Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/* 147 */                         Collections.emptyList(), Collections.emptyMap()))));
/* 148 */               armorModel.f_102817_ = living.m_6144_();
/* 149 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 150 */               armorModel.f_102610_ = living.m_6162_();
/* 151 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 158 */       return "jujutsucraft:textures/entities/clothes_zenin_boots.png";
/*     */     } }
/*     */ 
/*     */   
/*     */   class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT)
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/*     */       HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorLeftBoot, "right_leg", (new Modelclothes_zenin(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_zenin.LAYER_LOCATION))).armorRightBoot, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ClothesZeninItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */