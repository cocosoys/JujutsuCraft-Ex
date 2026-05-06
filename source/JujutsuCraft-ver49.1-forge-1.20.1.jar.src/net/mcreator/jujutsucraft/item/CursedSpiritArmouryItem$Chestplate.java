/*    */ package net.mcreator.jujutsucraft.item;
/*    */ 
/*    */ import java.util.Collections;
/*    */ import java.util.Map;
/*    */ import java.util.function.Consumer;
/*    */ import net.mcreator.jujutsucraft.client.model.Modelcursedspirit_armoury;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.model.HumanoidModel;
/*    */ import net.minecraft.client.model.geom.ModelPart;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ArmorItem;
/*    */ import net.minecraft.world.item.Item;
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
/*    */ public class Chestplate
/*    */   extends CursedSpiritArmouryItem
/*    */ {
/*    */   public Chestplate() {
/* 75 */     super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
/*    */   }
/*    */ 
/*    */   
/*    */   public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/* 80 */     consumer.accept(new IClientItemExtensions()
/*    */         {
/*    */           @OnlyIn(Dist.CLIENT)
/*    */           public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
/* 84 */             HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("body", (new Modelcursedspirit_armoury(Minecraft.m_91087_().m_167973_().m_171103_(Modelcursedspirit_armoury.LAYER_LOCATION))).Body, "left_arm", (new Modelcursedspirit_armoury(
/* 85 */                       Minecraft.m_91087_().m_167973_().m_171103_(Modelcursedspirit_armoury.LAYER_LOCATION))).bone2, "right_arm", (new Modelcursedspirit_armoury(
/* 86 */                       Minecraft.m_91087_().m_167973_().m_171103_(Modelcursedspirit_armoury.LAYER_LOCATION))).bone2, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(
/* 87 */                       Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
/* 88 */             armorModel.f_102817_ = living.m_6144_();
/* 89 */             armorModel.f_102609_ = defaultModel.f_102609_;
/* 90 */             armorModel.f_102610_ = living.m_6162_();
/* 91 */             return armorModel;
/*    */           }
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 98 */     return "jujutsucraft:textures/entities/cursedspirit_armoury.png";
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\CursedSpiritArmouryItem$Chestplate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */