/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.ItemTags;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SetAttributeMainhandProcedure
/*    */ {
/*    */   public static void execute(ItemStack targetitem) {
/* 15 */     String color = "";
/* 16 */     double curse_value = 0.0D;
/* 17 */     double NUM2 = 0.0D;
/* 18 */     double NUM1 = 0.0D;
/* 19 */     if (targetitem.m_41720_() == ItemStack.f_41583_.m_41720_()) {
/*    */       return;
/*    */     }
/* 22 */     if (targetitem.m_41720_() == JujutsucraftModItems.BLAZING_COURAGE.get() || targetitem.m_41720_() == JujutsucraftModItems.MAHITO_HAND_1.get() || targetitem.m_41720_() == JujutsucraftModItems.GAVEL_LONG.get()) {
/* 23 */       targetitem.m_41784_().m_128347_("Reach", 0.75D);
/* 24 */     } else if (targetitem.m_41720_() == JujutsucraftModItems.SPLIT_SOUL_KATANA.get() || targetitem.m_41720_() == JujutsucraftModItems.HITEN.get() || targetitem.m_41720_() == JujutsucraftModItems.GARUDA_ITEM.get() || targetitem
/* 25 */       .m_41720_() == JujutsucraftModItems.NAGINATA.get()) {
/* 26 */       targetitem.m_41784_().m_128347_("Power", 0.25D);
/* 27 */       targetitem.m_41784_().m_128347_("Range", 0.25D);
/* 28 */       targetitem.m_41784_().m_128347_("Reach", 0.25D);
/* 29 */     } else if (targetitem.m_41720_() == JujutsucraftModItems.SLAUGHTER_DEMON.get() || targetitem.m_41720_() == JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN.get() || targetitem.m_41720_() == JujutsucraftModItems.SUPREME_MARTIAL_SOLUTION.get() || targetitem
/* 30 */       .m_41720_() == JujutsucraftModItems.KNIFE.get() || targetitem.m_41720_() == JujutsucraftModItems.SCISSORS.get() || targetitem.m_41720_() == JujutsucraftModItems.CLAWS.get() || targetitem
/* 31 */       .m_41720_() == JujutsucraftModItems.SICKLE.get() || targetitem.m_41720_() == JujutsucraftModItems.MAHITO_HAND_2.get()) {
/* 32 */       targetitem.m_41784_().m_128347_("Power", 0.1D);
/* 33 */       targetitem.m_41784_().m_128347_("Reach", -0.125D);
/* 34 */       targetitem.m_41784_().m_128347_("Knockback", -0.25D);
/*    */     } 
/* 36 */     if (targetitem.m_41720_() == JujutsucraftModItems.GAVEL_BIG.get()) {
/* 37 */       targetitem.m_41784_().m_128347_("Power", 0.5D);
/* 38 */       targetitem.m_41784_().m_128347_("Range", 0.75D);
/* 39 */       targetitem.m_41784_().m_128347_("Reach", 0.75D);
/* 40 */       targetitem.m_41784_().m_128347_("Knockback", 0.5D);
/*    */     } 
/* 42 */     if (targetitem.m_41720_() == JujutsucraftModItems.MEI_MEI_AXE.get()) {
/* 43 */       targetitem.m_41784_().m_128347_("Power", 0.375D);
/* 44 */       targetitem.m_41784_().m_128347_("Range", 0.25D);
/* 45 */       targetitem.m_41784_().m_128347_("Reach", 0.25D);
/*    */     } 
/* 47 */     if (targetitem.m_41720_() instanceof net.minecraft.world.item.SwordItem || targetitem.m_41720_() == JujutsucraftModItems.WEAPON_NANAMI.get() || targetitem.m_41720_() == JujutsucraftModItems.FESTER_LIFE_BLADE.get()) {
/* 48 */       if (targetitem.m_41784_().m_128459_("Power") == 0.0D) {
/* 49 */         targetitem.m_41784_().m_128347_("Power", 0.125D);
/*    */       }
/* 51 */     } else if (targetitem.m_41720_() instanceof net.minecraft.world.item.AxeItem) {
/* 52 */       if (targetitem.m_41784_().m_128459_("Power") == 0.0D) {
/* 53 */         targetitem.m_41784_().m_128347_("Power", 0.375D);
/*    */       }
/* 55 */     } else if ((targetitem.m_41720_() instanceof net.minecraft.world.item.PickaxeItem || targetitem.m_41720_() instanceof net.minecraft.world.item.ShovelItem || targetitem.m_41720_() == JujutsucraftModItems.GARUDA_ITEM_BALL.get()) && 
/* 56 */       targetitem.m_41784_().m_128459_("Power") == 0.0D) {
/* 57 */       targetitem.m_41784_().m_128347_("Power", 0.25D);
/*    */     } 
/*    */     
/* 60 */     if (targetitem.m_204117_(ItemTags.create(new ResourceLocation("forge:cursed_tool"))) && 
/* 61 */       targetitem.m_41784_().m_128459_("CursePower") == 0.0D) {
/* 62 */       if (targetitem.m_204117_(ItemTags.create(new ResourceLocation("jujutsucraft:cursed_tool_grade0")))) {
/* 63 */         if (targetitem.m_41720_() == JujutsucraftModItems.SWORD_OF_EXTERMINATION.get()) {
/* 64 */           targetitem.m_41784_().m_128347_("CursePower", -10.0D);
/*    */         } else {
/* 66 */           targetitem.m_41784_().m_128347_("CursePower", 10.0D);
/*    */         } 
/* 68 */       } else if (targetitem.m_204117_(ItemTags.create(new ResourceLocation("jujutsucraft:cursed_tool_grade1")))) {
/* 69 */         targetitem.m_41784_().m_128347_("CursePower", 7.0D);
/* 70 */       } else if (targetitem.m_204117_(ItemTags.create(new ResourceLocation("jujutsucraft:cursed_tool_grade2")))) {
/* 71 */         targetitem.m_41784_().m_128347_("CursePower", 5.0D);
/* 72 */       } else if (targetitem.m_204117_(ItemTags.create(new ResourceLocation("jujutsucraft:cursed_tool_grade3")))) {
/* 73 */         targetitem.m_41784_().m_128347_("CursePower", 3.0D);
/* 74 */       } else if (targetitem.m_204117_(ItemTags.create(new ResourceLocation("jujutsucraft:cursed_tool_grade4")))) {
/* 75 */         targetitem.m_41784_().m_128347_("CursePower", 2.0D);
/*    */       } else {
/* 77 */         targetitem.m_41784_().m_128347_("CursePower", 1.0D);
/*    */       } 
/*    */     }
/*    */     
/* 81 */     if (targetitem.m_41720_() == JujutsucraftModItems.BLAZING_COURAGE.get()) {
/* 82 */       NUM1 = 1.0D - Math.random() * 0.2D;
/* 83 */       NUM2 = 0.5D + Math.random() * 0.2D;
/* 84 */       targetitem.m_41784_().m_128359_("color1", "" + NUM2 + " " + NUM2 + " " + NUM2 + " 1");
/* 85 */       targetitem.m_41784_().m_128359_("color2", targetitem.m_41784_().m_128461_("color1"));
/* 86 */       targetitem.m_41784_().m_128359_("color3", "jujutsucraft:particle_curse_power_blue");
/* 87 */       targetitem.m_41784_().m_128359_("slash_color", "slash_flame_blue");
/* 88 */     } else if (targetitem.m_41720_() == JujutsucraftModItems.BLACK_ROPE.get() || targetitem.m_41720_() == JujutsucraftModItems.SICKLE.get() || targetitem.m_41720_() == JujutsucraftModItems.SWORD_BLACK.get()) {
/* 89 */       NUM1 = 0.0D + Math.random() * 0.3D;
/* 90 */       targetitem.m_41784_().m_128359_("color1", "" + NUM1 + " " + NUM1 + " " + NUM1 + " 1");
/* 91 */       targetitem.m_41784_().m_128359_("color2", targetitem.m_41784_().m_128461_("color1"));
/* 92 */       targetitem.m_41784_().m_128359_("slash_color", "slash_black");
/* 93 */     } else if (targetitem.m_41720_() == JujutsucraftModItems.NYOI_STAFF.get() || targetitem.m_41720_() == JujutsucraftModItems.PLAYFUL_CLOUD.get()) {
/* 94 */       targetitem.m_41784_().m_128359_("slash_color", "slash_red");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SetAttributeMainhandProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */