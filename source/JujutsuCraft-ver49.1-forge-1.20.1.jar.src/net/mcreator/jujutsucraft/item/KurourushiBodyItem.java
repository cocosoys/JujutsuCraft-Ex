/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelkurourushi;
/*     */ import net.mcreator.jujutsucraft.procedures.KurourushiBodyHelmetTickEventProcedure;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.sounds.SoundEvent;
/*     */ import net.minecraft.sounds.SoundEvents;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.ArmorMaterial;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.crafting.Ingredient;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class KurourushiBodyItem
/*     */   extends ArmorItem
/*     */ {
/*     */   public KurourushiBodyItem(ArmorItem.Type type, Item.Properties properties) {
/*  35 */     super(new ArmorMaterial()
/*     */         {
/*     */           public int m_266425_(ArmorItem.Type type) {
/*  38 */             (new int[4])[0] = 13; (new int[4])[1] = 15; (new int[4])[2] = 16; (new int[4])[3] = 11; return (new int[4])[type.m_266308_().m_20749_()] * 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_7366_(ArmorItem.Type type) {
/*  43 */             (new int[4])[0] = 0; (new int[4])[1] = 0; (new int[4])[2] = 0; (new int[4])[3] = 0; return (new int[4])[type.m_266308_().m_20749_()];
/*     */           }
/*     */ 
/*     */           
/*     */           public int m_6646_() {
/*  48 */             return 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public SoundEvent m_7344_() {
/*  53 */             return SoundEvents.f_271165_;
/*     */           }
/*     */ 
/*     */           
/*     */           public Ingredient m_6230_() {
/*  58 */             return Ingredient.m_151265_();
/*     */           }
/*     */ 
/*     */           
/*     */           public String m_6082_() {
/*  63 */             return "kurourushi_body";
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6651_() {
/*  68 */             return 0.0F;
/*     */           }
/*     */ 
/*     */           
/*     */           public float m_6649_() {
/*  73 */             return 0.0F;
/*     */           }
/*     */         },  type, properties);
/*     */   }
/*     */   
/*     */   public static class Helmet extends KurourushiBodyItem {
/*     */     public Helmet() {
/*  80 */       super(ArmorItem.Type.HELMET, new Item.Properties());
/*     */     }
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*  85 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/*  89 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(
/*  90 */                         Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/*  91 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/*  92 */                         Collections.emptyList(), Collections.emptyMap()))));
/*  93 */               armorModel.f_102817_ = living.m_6144_();
/*  94 */               armorModel.f_102609_ = defaultModel.f_102609_;
/*  95 */               armorModel.f_102610_ = living.m_6162_();
/*  96 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 103 */       return "jujutsucraft:textures/entities/kurourushi.png";
/*     */     }
/*     */ 
/*     */     
/*     */     public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 108 */       super.m_6883_(itemstack, world, entity, slot, selected);
/* 109 */       if (entity instanceof Player) { Player player = (Player)entity; if (Iterables.contains(player.m_6168_(), itemstack))
/* 110 */           KurourushiBodyHelmetTickEventProcedure.execute(entity);  }
/*     */        } } class null implements IClientItemExtensions {
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 117 */   } public static class Chestplate extends KurourushiBodyItem { public Chestplate() { super(ArmorItem.Type.CHESTPLATE, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 122 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/* 126 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).body, "left_arm", (new Modelkurourushi(
/* 127 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).LeftArm, "right_arm", (new Modelkurourushi(
/* 128 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).RightArm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 129 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/* 130 */               armorModel.f_102817_ = living.m_6144_();
/* 131 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 132 */               armorModel.f_102610_ = living.m_6162_();
/* 133 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 140 */       return "jujutsucraft:textures/entities/kurourushi.png";
/*     */     }
/*     */ 
/*     */     
/*     */     public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
/* 145 */       super.m_6883_(itemstack, world, entity, slot, selected);
/* 146 */       if (entity instanceof Player) { Player player = (Player)entity; if (Iterables.contains(player.m_6168_(), itemstack))
/* 147 */           KurourushiBodyHelmetTickEventProcedure.execute(entity);  }
/*     */        } } class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT) public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) { HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).body, "left_arm", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).LeftArm, "right_arm", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).RightArm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel; }
/* 154 */   } public static class Leggings extends KurourushiBodyItem { public Leggings() { super(ArmorItem.Type.LEGGINGS, new Item.Properties()); }
/*     */ 
/*     */ 
/*     */     
/*     */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 159 */       consumer.accept(new IClientItemExtensions()
/*     */           {
/*     */             @OnlyIn(Dist.CLIENT)
/*     */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */             {
/* 164 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).LeftLeg, "right_leg", (new Modelkurourushi(
/* 165 */                         Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).RightLeg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 166 */                         Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/* 167 */                         Collections.emptyList(), Collections.emptyMap()))));
/* 168 */               armorModel.f_102817_ = living.m_6144_();
/* 169 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 170 */               armorModel.f_102610_ = living.m_6162_();
/* 171 */               return armorModel;
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */     
/*     */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 178 */       return "jujutsucraft:textures/entities/kurourushi.png";
/*     */     } }
/*     */ 
/*     */   
/*     */   class null implements IClientItemExtensions {
/*     */     @OnlyIn(Dist.CLIENT)
/*     */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/*     */       HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("left_leg", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).LeftLeg, "right_leg", (new Modelkurourushi(Minecraft.m_91087_().m_167973_().m_171103_(Modelkurourushi.LAYER_LOCATION))).RightLeg, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*     */       armorModel.f_102817_ = living.m_6144_();
/*     */       armorModel.f_102609_ = defaultModel.f_102609_;
/*     */       armorModel.f_102610_ = living.m_6162_();
/*     */       return armorModel;
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\KurourushiBodyItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */