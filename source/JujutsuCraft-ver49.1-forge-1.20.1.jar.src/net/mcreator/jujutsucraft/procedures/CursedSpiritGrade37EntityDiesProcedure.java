/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.entity.item.ItemEntity;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.storage.loot.LootParams;
/*    */ import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
/*    */ 
/*    */ public class CursedSpiritGrade37EntityDiesProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 13 */     double num_a = 0.0D;
/* 14 */     double num_b = 0.0D;
/* 15 */     if (!world.m_5776_() && world.m_7654_() != null) {
/* 16 */       for (ObjectListIterator<ItemStack> objectListIterator = world.m_7654_().m_278653_().m_278676_(new ResourceLocation("jujutsucraft:entities/stevenson_screen"))
/* 17 */         .m_287195_((new LootParams.Builder((ServerLevel)world)).m_287235_(LootContextParamSets.f_81410_)).iterator(); objectListIterator.hasNext(); ) {
/* 18 */         ItemStack itemstackiterator = objectListIterator.next(); num_a++;
/*    */       } 
/*    */     }
/* 21 */     num_b = Math.ceil(num_a * Math.random());
/* 22 */     num_a = 0.0D;
/* 23 */     if (!world.m_5776_() && world.m_7654_() != null)
/* 24 */       for (ObjectListIterator<ItemStack> objectListIterator = world.m_7654_().m_278653_().m_278676_(new ResourceLocation("jujutsucraft:entities/stevenson_screen"))
/* 25 */         .m_287195_((new LootParams.Builder((ServerLevel)world)).m_287235_(LootContextParamSets.f_81410_)).iterator(); objectListIterator.hasNext(); ) {
/* 26 */         ItemStack itemstackiterator = objectListIterator.next(); num_a++;
/* 27 */         if (num_a == num_b && 
/* 28 */           world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 29 */           ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, itemstackiterator);
/* 30 */           entityToSpawn.m_32010_(10);
/* 31 */           _level.m_7967_((Entity)entityToSpawn); }
/*    */       
/*    */       }  
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedSpiritGrade37EntityDiesProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */