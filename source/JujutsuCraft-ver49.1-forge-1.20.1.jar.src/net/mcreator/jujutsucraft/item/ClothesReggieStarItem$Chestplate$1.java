/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.Collections;
/*    */ import java.util.Map;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelclothes_reggie;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.model.HumanoidModel;
/*    */ import net.minecraft.client.model.geom.ModelPart;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.client.extensions.common.IClientItemExtensions;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements IClientItemExtensions
/*    */ {
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/* 84 */     HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelclothes_reggie(Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_reggie.LAYER_LOCATION))).armorBody, "left_arm", (new Modelclothes_reggie(
/* 85 */               Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_reggie.LAYER_LOCATION))).armorLeftArm, "right_arm", (new Modelclothes_reggie(
/* 86 */               Minecraft.m_91087_().m_167973_().m_171103_(Modelclothes_reggie.LAYER_LOCATION))).armorRightArm, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 87 */               Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/* 88 */     armorModel.f_102817_ = living.m_6144_();
/* 89 */     armorModel.f_102609_ = defaultModel.f_102609_;
/* 90 */     armorModel.f_102610_ = living.m_6162_();
/* 91 */     return armorModel;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\ClothesReggieStarItem$Chestplate$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */