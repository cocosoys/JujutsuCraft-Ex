/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelclothes_decisive_battle;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelclothes_fushiguro_toji;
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
/*     */ public abstract class ClothesDecisiveBattleItem
/*     */   extends ArmorItem
/*     */ {
/*     */   public ClothesDecisiveBattleItem(ArmorItem.Type type, Item.Properties properties) {
/*  31 */     super(new ArmorMaterial()
/*     */         {
/*     */           public int m_266425_(ArmorItem.Type type) {
/*  34 */             (new int[4])[0] = 13; (new int[4])[1] = 15; (new int[4])[2] = 16; (new int[4])[3] = 11; return (new int[4])[type.m_266308_().m_20749_()] * 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_7366_(ArmorItem.Type type) {
/*  39 */             (new int[4])[0] = 0; (new int[4])[1] = 0; (new int[4])[2] = 0; (new int[4])[3] = 0; return (new int[4])[type.m_266308_().m_20749_()];
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_6646_() {
/*  44 */             return 9;
/*     */           }
/*     */ 
/*     */           
/*     */           public SoundEvent m_7344_() {
/*  49 */             return SoundEvents.f_271165_;
/*     */           }
/*     */ 
/*     */           
/*     */           public Ingredient m_6230_() {
/*  54 */             return Ingredient.m_151265_();
/*     */           }
/*     */ 
/*     */           
/*     */           public String m_6082_() {
/*  59 */             return "clothes_decisive_battle";
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6651_() {
/*  64 */             return 0.0F;
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6649_() {
/*  69 */             return 0.0F;
/*     */           }
/*     */         },  type, properties);
/*     */   }
/*     */   
/*     */   public static class Helmet extends ClothesDecisiveBattleItem {
/*     */     public Helmet() {
/*  76 */       super(ArmorItem.Type.HELMET, new Item.Properties());
/*     */     }
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*  81 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/*  85 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(
/*  86 */                         Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/*  87 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/*  88 */                         Collections.emptyList(), Collections.emptyMap()))));
/*  89 */               armorModel.f_102817_ = living.m_6144_();
/*  90 */               armorModel.f_102609_ = defaultModel.f_102609_;
/*  91 */               armorModel.f_102610_ = living.m_6162_();
/*  92 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/*  99 */       return "jujutsucraft:textures/entities/clothes_decisive_battle_helmet.png"; } } class null implements IClientItemExtensions {
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 105 */   } public static class Chestplate extends ClothesDecisiveBattleItem { public Chestplate() { super(ArmorItem.Type.CHESTPLATE, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 110 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/* 115 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).body, "left_arm", (new Modelclothes_decisive_battle(
/* 116 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).left_arm, "right_arm", (new Modelclothes_decisive_battle(
/* 117 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).right_arm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 118 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/* 119 */                         Collections.emptyList(), Collections.emptyMap()))));
/* 120 */               armorModel.f_102817_ = living.m_6144_();
/* 121 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 122 */               armorModel.f_102610_ = living.m_6162_();
/* 123 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 130 */       return "jujutsucraft:textures/entities/clothes_decisive_battle_chestplate.png"; } } class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT) public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).body, "left_arm", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).left_arm, "right_arm", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).right_arm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 136 */   } public static class Leggings extends ClothesDecisiveBattleItem { public Leggings() { super(ArmorItem.Type.LEGGINGS, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 141 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/* 146 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelclothes_fushiguro_toji(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_fushiguro_toji.LAYER_LOCATION))).left_leg, "right_leg", (new Modelclothes_fushiguro_toji(
/* 147 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_fushiguro_toji.LAYER_LOCATION))).right_leg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 148 */                         Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(
/* 149 */                         Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/* 150 */               armorModel.f_102817_ = living.m_6144_();
/* 151 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 152 */               armorModel.f_102610_ = living.m_6162_();
/* 153 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 160 */       return "jujutsucraft:textures/entities/clothes_decisive_battle_chestplate.png";
/*     */     } }
/*     */ 
/*     */   
/*     */   class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT)
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/*     */       HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelclothes_fushiguro_toji(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_fushiguro_toji.LAYER_LOCATION))).left_leg, "right_leg", (new Modelclothes_fushiguro_toji(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_fushiguro_toji.LAYER_LOCATION))).right_leg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ClothesDecisiveBattleItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */