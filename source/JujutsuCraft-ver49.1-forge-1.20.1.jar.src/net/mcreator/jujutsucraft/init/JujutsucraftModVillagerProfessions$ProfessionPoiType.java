/*    */ package net.mcreator.jujutsucraft.init;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.core.Holder;
/*    */ import net.minecraft.world.entity.ai.village.poi.PoiType;
/*    */ import net.minecraft.world.level.block.Block;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class ProfessionPoiType
/*    */ {
/*    */   final Supplier<Block> block;
/*    */   Holder<PoiType> poiType;
/*    */   
/*    */   ProfessionPoiType(Supplier<Block> block, Holder<PoiType> poiType) {
/* 70 */     this.block = block;
/* 71 */     this.poiType = poiType;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\init\JujutsucraftModVillagerProfessions$ProfessionPoiType.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */