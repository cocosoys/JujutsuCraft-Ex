/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.LivingEntity;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.Level;
/*    */ import software.bernie.geckolib.animatable.GeoItem;
/*    */ 
/*    */ public class PlayAnimationItemProcedure {
/*    */   public static void execute(Entity entity, ItemStack itemstack, String animation_name) {
/* 12 */     if (entity == null || animation_name == null) {
/*    */       return;
/*    */     }
/*    */     
/* 16 */     if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; Item item = itemstack.m_41720_(); if (item instanceof GeoItem) { GeoItem geoItem = (GeoItem)item;
/* 17 */         Level level = livingEntity.m_9236_(); if (level instanceof ServerLevel) { ServerLevel serverLevel = (ServerLevel)level;
/* 18 */           geoItem.triggerAnim((Entity)livingEntity, GeoItem.getOrAssignId(itemstack, serverLevel), "popup_controller", animation_name); }
/*    */          }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayAnimationItemProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */