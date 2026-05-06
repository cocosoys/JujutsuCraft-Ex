/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.Collections;
/*    */ import java.util.Map;
/*    */ import java.util.function.Consumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelhair_fushiguro_megumi;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.model.HumanoidModel;
/*    */ import net.minecraft.client.model.geom.ModelPart;
/*    */ import net.minecraft.sounds.SoundEvent;
/*    */ import net.minecraft.sounds.SoundEvents;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ArmorItem;
/*    */ import net.minecraft.world.item.ArmorMaterial;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.item.crafting.Ingredient;
/*    */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class HairFushiguroMegumiItem
/*    */   extends ArmorItem
/*    */ {
/*    */   public HairFushiguroMegumiItem(ArmorItem.Type type, Item.Properties properties) {
/* 28 */     super(new ArmorMaterial()
/*    */         {
/*    */           public int m_266425_(ArmorItem.Type type) {
/* 31 */             (new int[4])[0] = 13; (new int[4])[1] = 15; (new int[4])[2] = 16; (new int[4])[3] = 11; return (new int[4])[type.m_266308_().m_20749_()] * 0;
/*    */           }
/*    */ 
/*    */           
/*    */           public int m_7366_(ArmorItem.Type type) {
/* 36 */             (new int[4])[0] = 0; (new int[4])[1] = 0; (new int[4])[2] = 0; (new int[4])[3] = 0; return (new int[4])[type.m_266308_().m_20749_()];
/*    */           }
/*    */ 
/*    */           
/*    */           public int m_6646_() {
/* 41 */             return 0;
/*    */           }
/*    */ 
/*    */           
/*    */           public SoundEvent m_7344_() {
/* 46 */             return SoundEvents.f_271165_;
/*    */           }
/*    */ 
/*    */           
/*    */           public Ingredient m_6230_() {
/* 51 */             return Ingredient.m_151265_();
/*    */           }
/*    */ 
/*    */           
/*    */           public String m_6082_() {
/* 56 */             return "hair_fushiguro_megumi";
/*    */           }
/*    */ 
/*    */           
/*    */           public float m_6651_() {
/* 61 */             return 0.0F;
/*    */           }
/*    */ 
/*    */           
/*    */           public float m_6649_() {
/* 66 */             return 0.0F;
/*    */           }
/*    */         },  type, properties);
/*    */   }
/*    */   
/*    */   public static class Helmet extends HairFushiguroMegumiItem {
/*    */     public Helmet() {
/* 73 */       super(ArmorItem.Type.HELMET, new Item.Properties());
/*    */     }
/*    */ 
/*    */     
/*    */     public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 78 */       consumer.accept(new IClientItemExtensions()
/*    */           {
/*    */             public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*    */             {
/* 82 */               HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelhair_fushiguro_megumi(Minecraft.m_91087_().m_167973_().m_171103_(Modelhair_fushiguro_megumi.LAYER_LOCATION))).Head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(
/* 83 */                         Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/* 84 */                         Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/* 85 */                         Collections.emptyList(), Collections.emptyMap()))));
/* 86 */               armorModel.f_102817_ = living.m_6144_();
/* 87 */               armorModel.f_102609_ = defaultModel.f_102609_;
/* 88 */               armorModel.f_102610_ = living.m_6162_();
/* 89 */               return armorModel;
/*    */             }
/*    */           });
/*    */     }
/*    */ 
/*    */     
/*    */     public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 96 */       return "jujutsucraft:textures/entities/hair_fushiguro_megumi.png";
/*    */     }
/*    */   }
/*    */   
/*    */   class null implements IClientItemExtensions {
/*    */     public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/*    */       HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelhair_fushiguro_megumi(Minecraft.m_91087_().m_167973_().m_171103_(Modelhair_fushiguro_megumi.LAYER_LOCATION))).Head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/*    */       armorModel.f_102817_ = living.m_6144_();
/*    */       armorModel.f_102609_ = defaultModel.f_102609_;
/*    */       armorModel.f_102610_ = living.m_6162_();
/*    */       return armorModel;
/*    */     }
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\HairFushiguroMegumiItem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */