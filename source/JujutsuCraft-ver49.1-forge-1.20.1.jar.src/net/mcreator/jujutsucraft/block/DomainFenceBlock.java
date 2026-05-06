/*    */ package net.mcreator.jujutsucraft.block;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.block.entity.DomainFenceBlockEntity;
/*    */ import net.mcreator.jujutsucraft.procedures.CanPassThroughBarriersProcedure;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.Direction;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.BlockGetter;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.EntityBlock;
/*    */ import net.minecraft.world.level.block.FenceBlock;
/*    */ import net.minecraft.world.level.block.SoundType;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
/*    */ import net.minecraft.world.level.material.PushReaction;
/*    */ import net.minecraft.world.phys.shapes.CollisionContext;
/*    */ import net.minecraft.world.phys.shapes.EntityCollisionContext;
/*    */ import net.minecraft.world.phys.shapes.Shapes;
/*    */ import net.minecraft.world.phys.shapes.VoxelShape;
/*    */ import net.minecraftforge.common.IPlantable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DomainFenceBlock
/*    */   extends FenceBlock
/*    */   implements EntityBlock
/*    */ {
/*    */   public DomainFenceBlock() {
/* 34 */     super(BlockBehaviour.Properties.m_284310_().m_278183_().m_280658_(NoteBlockInstrument.BASS).m_60918_(SoundType.f_56736_).m_60913_(-1.0F, 9999.0F).m_278166_(PushReaction.BLOCK).m_280606_()
/* 35 */         .m_60960_((bs, br, bp) -> false)
/* 36 */         .m_60971_((bs, br, bp) -> false));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, IPlantable plantable) {
/* 41 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuProvider m_7246_(BlockState state, Level worldIn, BlockPos pos) {
/* 46 */     BlockEntity tileEntity = worldIn.m_7702_(pos);
/* 47 */     MenuProvider menuProvider = (MenuProvider)tileEntity; return (tileEntity instanceof MenuProvider) ? menuProvider : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity m_142194_(BlockPos pos, BlockState state) {
/* 52 */     return (BlockEntity)new DomainFenceBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 57 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 58 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 59 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape m_5939_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
/* 64 */     if (context instanceof EntityCollisionContext) { EntityCollisionContext entityContext = (EntityCollisionContext)context;
/* 65 */       Entity entity = entityContext.m_193113_();
/* 66 */       if (CanPassThroughBarriersProcedure.execute(entity)) {
/* 67 */         if (entity.m_20186_() > pos.m_123342_() + 0.9D) {
/* 68 */           return super.m_5939_(state, level, pos, context);
/*    */         }
/* 70 */         return Shapes.m_83040_();
/*    */       }  }
/*    */     
/* 73 */     return super.m_5939_(state, level, pos, context);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\DomainFenceBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */