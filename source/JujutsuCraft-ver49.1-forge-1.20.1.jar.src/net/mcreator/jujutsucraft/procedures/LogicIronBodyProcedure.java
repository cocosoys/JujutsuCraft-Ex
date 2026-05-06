/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.tags.ItemTags;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.EquipmentSlot;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ 
/*    */ public class LogicIronBodyProcedure {
/*    */   public static boolean execute(Entity entity) {
/* 12 */     if (entity == null)
/* 13 */       return false; 
/* 14 */     double skill = 0.0D;
/* 15 */     double num1 = 0.0D;
/* 16 */     double num2 = 0.0D;
/* 17 */     for (int index0 = 0; index0 < 4; index0++) {
/* 18 */       LivingEntity _entGetArmor = (LivingEntity)entity; if (((entity instanceof LivingEntity) ? _entGetArmor.m_6844_(EquipmentSlot.m_20744_(EquipmentSlot.Type.ARMOR, (int)num1)) : ItemStack.f_41583_).m_204117_(ItemTags.create(new ResourceLocation("forge:metallic")))) {
/* 19 */         if (num1 == 0.0D || num1 == 3.0D) {
/* 20 */           num2 += 0.15D;
/* 21 */         } else if (num1 == 2.0D) {
/* 22 */           num2 += 0.5D;
/* 23 */         } else if (num1 == 1.0D) {
/* 24 */           num2 += 0.3D;
/*    */         } 
/*    */       }
/* 27 */       num1++;
/*    */     } 
/* 29 */     if (num2 > Math.random()) {
/* 30 */       return true;
/*    */     }
/* 32 */     return false;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicIronBodyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */