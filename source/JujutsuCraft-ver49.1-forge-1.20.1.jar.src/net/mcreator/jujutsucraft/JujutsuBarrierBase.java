/*    */ package net.mcreator.jujutsucraft;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.procedures.CanPassThroughBarriersProcedure;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.BlockGetter;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraft.world.phys.shapes.CollisionContext;
/*    */ import net.minecraft.world.phys.shapes.EntityCollisionContext;
/*    */ import net.minecraft.world.phys.shapes.Shapes;
/*    */ import net.minecraft.world.phys.shapes.VoxelShape;
/*    */ 
/*    */ public abstract class JujutsuBarrierBase
/*    */   extends Block
/*    */ {
/*    */   public JujutsuBarrierBase(BlockBehaviour.Properties properties) {
/* 19 */     super(properties);
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape m_5939_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
/* 24 */     if (context instanceof EntityCollisionContext) { EntityCollisionContext entityContext = (EntityCollisionContext)context;
/* 25 */       Entity entity = entityContext.m_193113_();
/*    */       
/* 27 */       if (CanPassThroughBarriersProcedure.execute(entity)) {
/* 28 */         if (entity.m_20186_() > pos.m_123342_() + 0.9D) {
/* 29 */           return super.m_5939_(state, level, pos, context);
/*    */         }
/* 31 */         return Shapes.m_83040_();
/*    */       }  }
/*    */     
/* 34 */     return super.m_5939_(state, level, pos, context);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\JujutsuBarrierBase.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */