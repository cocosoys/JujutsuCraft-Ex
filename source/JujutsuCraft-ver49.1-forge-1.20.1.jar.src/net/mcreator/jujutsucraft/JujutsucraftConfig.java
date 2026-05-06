/*    */ package net.mcreator.jujutsucraft;
/*    */ 
/*    */ import net.minecraftforge.common.ForgeConfigSpec;
/*    */ import net.minecraftforge.fml.ModLoadingContext;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ import net.minecraftforge.fml.config.IConfigSpec;
/*    */ import net.minecraftforge.fml.config.ModConfig;
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class JujutsucraftConfig
/*    */ {
/*    */   public static final ForgeConfigSpec.BooleanValue forceRandomCursedTechnique;
/*    */   
/*    */   static {
/* 15 */     ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
/*    */     
/* 17 */     builder.comment("General settings")
/* 18 */       .push("general");
/*    */ 
/*    */ 
/*    */     
/* 22 */     forceRandomCursedTechnique = builder.define("forceRandomCursedTechnique", false);
/*    */ 
/*    */     
/* 25 */     doVanillaMobSpawning = builder.define("doVanillaMobSpawning", false);
/*    */     
/* 27 */     builder.pop();
/*    */     
/* 29 */     SPEC = builder.build();
/* 30 */     ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, (IConfigSpec)SPEC, "jujutsucraft.toml");
/*    */   }
/*    */   
/*    */   public static final ForgeConfigSpec.BooleanValue doVanillaMobSpawning;
/*    */   public static final ForgeConfigSpec SPEC;
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\JujutsucraftConfig.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */