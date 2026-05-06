/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.lang.reflect.Method;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class AnimationResetProcedure
/*    */ {
/*    */   public static void execute(Entity entity) {
/* 10 */     if (entity == null) {
/*    */       return;
/*    */     }
/* 13 */     if (entity instanceof software.bernie.geckolib.animatable.GeoEntity)
/*    */       try {
/* 15 */         Method setAnimationMethod = entity.getClass().getMethod("setAnimation", new Class[] { String.class });
/* 16 */         setAnimationMethod.invoke(entity, new Object[] { "empty" });
/* 17 */       } catch (NoSuchMethodException noSuchMethodException) {
/*    */       
/* 19 */       } catch (Exception exception) {} 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AnimationResetProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */