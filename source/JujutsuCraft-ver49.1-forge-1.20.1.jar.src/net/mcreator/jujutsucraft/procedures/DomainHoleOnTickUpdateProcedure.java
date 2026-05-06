/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.resources.ResourceLocation;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.tags.BlockTags;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ 
/*    */ public class DomainHoleOnTickUpdateProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z) {
/* 21 */     if (world.m_5776_())
/*    */       return; 
/* 23 */     BlockPos currentPos = BlockPos.m_274561_(x, y, z);
/* 24 */     BlockEntity be = world.m_7702_(currentPos);
/*    */     
/* 26 */     if (be == null)
/*    */       return; 
/* 28 */     double delayTime = be.getPersistentData().m_128459_("delay_time") + 1.0D;
/* 29 */     be.getPersistentData().m_128347_("delay_time", delayTime);
/*    */     
/* 31 */     BlockState bs = world.m_8055_(currentPos);
/* 32 */     if (world instanceof Level) { Level _level = (Level)world; _level.m_7260_(currentPos, bs, bs, 3); }
/*    */     
/* 34 */     if (delayTime > 5.0D) {
/* 35 */       boolean isSurrounded = false;
/*    */       
/* 37 */       if (world.m_8055_(currentPos.m_122029_()).m_60815_() && world.m_8055_(currentPos.m_122029_()).m_204336_(BlockTags.create(new ResourceLocation("jujutsucraft:barrier")))) { isSurrounded = true; }
/* 38 */       else if (world.m_8055_(currentPos.m_122024_()).m_60815_() && world.m_8055_(currentPos.m_122024_()).m_204336_(BlockTags.create(new ResourceLocation("jujutsucraft:barrier")))) { isSurrounded = true; }
/* 39 */       else if (world.m_8055_(currentPos.m_122019_()).m_60815_() && world.m_8055_(currentPos.m_122019_()).m_204336_(BlockTags.create(new ResourceLocation("jujutsucraft:barrier")))) { isSurrounded = true; }
/* 40 */       else if (world.m_8055_(currentPos.m_122012_()).m_60815_() && world.m_8055_(currentPos.m_122012_()).m_204336_(BlockTags.create(new ResourceLocation("jujutsucraft:barrier")))) { isSurrounded = true; }
/*    */       
/* 42 */       if (isSurrounded) {
/* 43 */         String oldBlock = be.getPersistentData().m_128461_("old_block");
/* 44 */         String oldBarrier = be.getPersistentData().m_128461_("old_barrier");
/*    */         
/* 46 */         placeBlockSafe(world, currentPos, oldBarrier);
/*    */         
/* 48 */         BlockEntity newBe = world.m_7702_(currentPos);
/* 49 */         if (newBe != null) {
/* 50 */           newBe.getPersistentData().m_128359_("old_block", oldBlock);
/* 51 */           BlockState newBs = world.m_8055_(currentPos);
/* 52 */           if (world instanceof Level) { Level _level = (Level)world; _level.m_7260_(currentPos, newBs, newBs, 3); }
/*    */         
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */   private static void placeBlockSafe(LevelAccessor world, BlockPos pos, String blockName) {
/* 59 */     if (!world.m_5776_() && blockName != null && !blockName.isEmpty())
/* 60 */       if (blockName.contains("[")) {
/* 61 */         if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 62 */           _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(pos
/* 63 */                   .m_123341_(), pos.m_123342_(), pos.m_123343_()), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "setblock " + pos
/* 64 */               .m_123341_() + " " + pos.m_123342_() + " " + pos.m_123343_() + " " + blockName + " replace"); }
/*    */       
/*    */       } else {
/*    */         
/* 68 */         ResourceLocation res = new ResourceLocation(blockName.contains(":") ? blockName : ("minecraft:" + blockName));
/* 69 */         world.m_7731_(pos, ((Block)ForgeRegistries.BLOCKS.getValue(res)).m_49966_(), 3);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainHoleOnTickUpdateProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */