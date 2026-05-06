/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import java.util.List;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.event.entity.player.ItemTooltipEvent;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber
/*     */ public class SetAttributeProcedure
/*     */ {
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   @SubscribeEvent
/*     */   public static void onItemTooltip(ItemTooltipEvent event) {
/*  24 */     execute((Event)event, event.getItemStack(), event.getToolTip());
/*     */   }
/*     */   
/*     */   public static void execute(ItemStack itemstack, List<Component> tooltip) {
/*  28 */     execute(null, itemstack, tooltip);
/*     */   }
/*     */   
/*     */   private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
/*  32 */     if (tooltip == null)
/*     */       return; 
/*  34 */     double curse_value = 0.0D;
/*  35 */     double NUM2 = 0.0D;
/*  36 */     double NUM1 = 0.0D;
/*  37 */     String color = "";
/*  38 */     String STR1 = "";
/*  39 */     if (itemstack.m_41720_() == ItemStack.f_41583_.m_41720_()) {
/*     */       return;
/*     */     }
/*  42 */     SetAttributeMainhandProcedure.execute(itemstack);
/*  43 */     if (itemstack.m_41784_().m_128441_("CursePower") && 
/*  44 */       itemstack.m_41784_().m_128459_("CursePower") != 0.0D) {
/*  45 */       curse_value = itemstack.m_41784_().m_128459_("CursePower");
/*  46 */       color = (curse_value > 0.0D) ? "§c" : "§9";
/*  47 */       tooltip.add(Component.m_237113_(color + color + " Lv." + Component.m_237115_("jujutsu.overlay.curse_power").getString()));
/*     */     } 
/*     */     
/*  50 */     if (itemstack.m_41784_().m_128441_("Power") && 
/*  51 */       itemstack.m_41784_().m_128459_("Power") != 0.0D) {
/*  52 */       NUM2 = itemstack.m_41784_().m_128459_("Power") * 4.0D;
/*  53 */       if (NUM2 == 0.0D) {
/*  54 */         color = "§f";
/*     */       } else {
/*  56 */         color = (NUM2 > 0.0D) ? "§9" : "§c";
/*     */       } 
/*  58 */       STR1 = color;
/*  59 */       NUM1 = -4.0D;
/*  60 */       for (int index0 = 0; index0 < 9; index0++) {
/*  61 */         if (NUM1 >= NUM2) {
/*  62 */           STR1 = STR1 + "§r§8";
/*     */         }
/*  64 */         STR1 = STR1 + "■";
/*  65 */         NUM1++;
/*     */       } 
/*  67 */       tooltip.add(Component.m_237113_(Component.m_237115_("jujutsu.overlay.weight").getString() + " " + Component.m_237115_("jujutsu.overlay.weight").getString()));
/*     */     } 
/*     */     
/*  70 */     if (itemstack.m_41784_().m_128441_("Reach") && 
/*  71 */       itemstack.m_41784_().m_128459_("Reach") != 0.0D) {
/*  72 */       NUM2 = itemstack.m_41784_().m_128459_("Reach") * 4.0D;
/*  73 */       if (NUM2 == 0.0D) {
/*  74 */         color = "§f";
/*     */       } else {
/*  76 */         color = (NUM2 > 0.0D) ? "§9" : "§c";
/*     */       } 
/*  78 */       STR1 = color;
/*  79 */       NUM1 = -4.0D;
/*  80 */       for (int index1 = 0; index1 < 9; index1++) {
/*  81 */         if (NUM1 >= NUM2) {
/*  82 */           STR1 = STR1 + "§r§8";
/*     */         }
/*  84 */         STR1 = STR1 + "■";
/*  85 */         NUM1++;
/*     */       } 
/*  87 */       tooltip.add(Component.m_237113_(Component.m_237115_("jujutsu.overlay.reach").getString() + " " + Component.m_237115_("jujutsu.overlay.reach").getString()));
/*     */     } 
/*     */     
/*  90 */     if (itemstack.m_41784_().m_128441_("Range") && 
/*  91 */       itemstack.m_41784_().m_128459_("Range") != 0.0D) {
/*  92 */       NUM2 = itemstack.m_41784_().m_128459_("Range") * 4.0D;
/*  93 */       if (NUM2 == 0.0D) {
/*  94 */         color = "§f";
/*     */       } else {
/*  96 */         color = (NUM2 > 0.0D) ? "§9" : "§c";
/*     */       } 
/*  98 */       STR1 = color;
/*  99 */       NUM1 = -4.0D;
/* 100 */       for (int index2 = 0; index2 < 9; index2++) {
/* 101 */         if (NUM1 >= NUM2) {
/* 102 */           STR1 = STR1 + "§r§8";
/*     */         }
/* 104 */         STR1 = STR1 + "■";
/* 105 */         NUM1++;
/*     */       } 
/* 107 */       tooltip.add(Component.m_237113_(Component.m_237115_("jujutsu.overlay.range").getString() + " " + Component.m_237115_("jujutsu.overlay.range").getString()));
/*     */     } 
/*     */     
/* 110 */     if (itemstack.m_41784_().m_128441_("Knockback") && 
/* 111 */       itemstack.m_41784_().m_128459_("Knockback") != 0.0D) {
/* 112 */       NUM2 = itemstack.m_41784_().m_128459_("Knockback") * 4.0D;
/* 113 */       if (NUM2 == 0.0D) {
/* 114 */         color = "§f";
/*     */       } else {
/* 116 */         color = (NUM2 > 0.0D) ? "§9" : "§c";
/*     */       } 
/* 118 */       STR1 = color;
/* 119 */       NUM1 = -4.0D;
/* 120 */       for (int index3 = 0; index3 < 9; index3++) {
/* 121 */         if (NUM1 >= NUM2) {
/* 122 */           STR1 = STR1 + "§r§8";
/*     */         }
/* 124 */         STR1 = STR1 + "■";
/* 125 */         NUM1++;
/*     */       } 
/* 127 */       tooltip.add(Component.m_237113_(Component.m_237115_("jujutsu.overlay.knockback").getString() + " " + Component.m_237115_("jujutsu.overlay.knockback").getString()));
/*     */     } 
/*     */     
/* 130 */     if (itemstack.m_41720_() == JujutsucraftModItems.HANAMI_HAND.get()) {
/* 131 */       tooltip.add(Component.m_237113_("§c" + Component.m_237115_("jujutsu.overlay.curse_power").getString() + ": " + Math.round(Math.ceil(Math.sqrt(itemstack.m_41784_().m_128459_("C_Power"))))));
/*     */     }
/* 133 */     if (itemstack.m_41720_() == JujutsucraftModItems.DRAGON_BONE.get())
/* 134 */       tooltip.add(Component.m_237113_(((itemstack.m_41784_().m_128459_("power_energy") >= 5.0D) ? "§9" : "§7") + "Energy: " + ((itemstack.m_41784_().m_128459_("power_energy") >= 5.0D) ? "§9" : "§7"))); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetAttributeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */