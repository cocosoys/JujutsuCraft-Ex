/*     */ package net.mcreator.jujutsucraft.item;
/*     */ 
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import net.mcreator.jujutsucraft.client.model.Modelmahoraga;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.model.HumanoidModel;
/*     */ import net.minecraft.client.model.geom.ModelPart;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EquipmentSlot;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.item.ArmorItem;
/*     */ import net.minecraft.world.item.Item;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.item.TooltipFlag;
/*     */ import net.minecraft.world.level.Level;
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
/*     */ public class Helmet
/*     */   extends MahoragaWheelItem
/*     */ {
/*     */   public Helmet() {
/*  77 */     super(ArmorItem.Type.HELMET, new Item.Properties());
/*     */   }
/*     */ 
/*     */   
/*     */   public void initializeClient(Consumer<IClientItemExtensions> consumer) {
/*  82 */     consumer.accept(new IClientItemExtensions()
/*     */         {
/*     */           public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel)
/*     */           {
/*  86 */             HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(), Map.of("head", (new Modelmahoraga(Minecraft.m_91087_().m_167973_().m_171103_(Modelmahoraga.LAYER_LOCATION))).head, "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(
/*  87 */                       Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_arm", new ModelPart(
/*  88 */                       Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "left_leg", new ModelPart(
/*  89 */                       Collections.emptyList(), Collections.emptyMap()))));
/*  90 */             armorModel.f_102817_ = living.m_6144_();
/*  91 */             armorModel.f_102609_ = defaultModel.f_102609_;
/*  92 */             armorModel.f_102610_ = living.m_6162_();
/*  93 */             return armorModel;
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7373_(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
/* 100 */     super.m_7373_(itemstack, level, list, flag);
/* 101 */     list.add(Component.m_237115_("item.jujutsucraft.mahoraga_wheel_helmet.description_0"));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
/* 106 */     return "jujutsucraft:textures/entities/mahoraga_wheel.png";
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\item\MahoragaWheelItem$Helmet.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */