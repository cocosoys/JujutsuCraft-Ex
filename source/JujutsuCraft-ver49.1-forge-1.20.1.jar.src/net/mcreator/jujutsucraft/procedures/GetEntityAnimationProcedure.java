/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.lang.reflect.Field;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ public class GetEntityAnimationProcedure
/*    */ {
/*    */   public static String execute(Entity entity) {
/*  9 */     if (entity == null) return "";
/*    */     
/* 11 */     if (entity instanceof software.bernie.geckolib.animatable.GeoEntity) {
/*    */       try {
/* 13 */         Field animationProcedureField = entity.getClass().getField("animationprocedure");
/* 14 */         return (String)animationProcedureField.get(entity);
/* 15 */       } catch (Exception e) {
/* 16 */         e.printStackTrace();
/*    */       } 
/*    */     }
/*    */     
/* 20 */     return "";
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetEntityAnimationProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */