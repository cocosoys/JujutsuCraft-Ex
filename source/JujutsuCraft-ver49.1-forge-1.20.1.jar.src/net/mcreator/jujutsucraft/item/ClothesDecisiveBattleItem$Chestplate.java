/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelclothes_decisive_battle;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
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
/*     */ public class Chestplate
/*     */   extends ClothesDecisiveBattleItem
/*     */ {
/*     */   public Chestplate() {
/* 105 */     super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
/*     */   }
/*     */ 
/*     */   
/*     */   public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 110 */     consumer.accept(new IClientItemExtensions()
/*     */         {
/*     */           @OnlyIn(Dist.CLIENT)
/*     */           public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */           {
/* 115 */             HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelclothes_decisive_battle(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).body, "left_arm", (new Modelclothes_decisive_battle(
/* 116 */                       Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).left_arm, "right_arm", (new Modelclothes_decisive_battle(
/* 117 */                       Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_decisive_battle.LAYER_LOCATION))).right_arm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 118 */                       Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/* 119 */                       Collections.emptyList(), Collections.emptyMap()))));
/* 120 */             armorModel.f_102817_ = living.m_6144_();
/* 121 */             armorModel.f_102609_ = defaultModel.f_102609_;
/* 122 */             armorModel.f_102610_ = living.m_6162_();
/* 123 */             return armorModel;
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 130 */     return "jujutsucraft:textures/entities/clothes_decisive_battle_chestplate.png";
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ClothesDecisiveBattleItem$Chestplate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */