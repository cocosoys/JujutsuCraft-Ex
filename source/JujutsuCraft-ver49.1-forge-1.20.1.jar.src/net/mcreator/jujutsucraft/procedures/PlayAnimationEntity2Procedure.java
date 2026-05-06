/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.lang.reflect.Method;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ 
/*    */ 
/*    */ public class PlayAnimationEntity2Procedure
/*    */ {
/*    */   public static void execute(Entity entity, String animation_name) {
/* 10 */     if (entity == null || animation_name == null)
/*    */       return; 
/* 12 */     String ANIME_NAME = "";
/* 13 */     ANIME_NAME = animation_name;
/* 14 */     if (entity instanceof software.bernie.geckolib.animatable.GeoEntity)
/*    */       try {
/* 16 */         Method setAnimationMethod = entity.getClass().getMethod("setAnimation", new Class[] { String.class });
/* 17 */         setAnimationMethod.invoke(entity, new Object[] { animation_name });
/* 18 */       } catch (NoSuchMethodException noSuchMethodException) {
/*    */       
/* 20 */       } catch (Exception exception) {} 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\PlayAnimationEntity2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */