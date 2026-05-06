/*    */ package net.mcreator.jujutsucraft.block;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.block.entity.SchoolBellBlockEntity;
/*    */ import net.mcreator.jujutsucraft.procedures.SchoolBellRedstoneOnProcedure;
/*    */ import net.mcreator.jujutsucraft.procedures.SchoolBellUpdateTickProcedure;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.util.RandomSource;
/*    */ import net.minecraft.world.Container;
/*    */ import net.minecraft.world.Containers;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*    */ import net.minecraft.world.level.BlockGetter;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.EntityBlock;
/*    */ import net.minecraft.world.level.block.SoundType;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class SchoolBellBlock extends Block implements EntityBlock {
/*    */   public SchoolBellBlock() {
/* 25 */     super(BlockBehaviour.Properties.m_284310_().m_60918_(SoundType.f_56743_).m_60913_(1.0F, 10.0F));
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
/* 30 */     return 15;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6807_(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
/* 35 */     super.m_6807_(blockstate, world, pos, oldState, moving);
/* 36 */     world.m_186460_(pos, this, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6861_(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
/* 41 */     super.m_6861_(blockstate, world, pos, neighborBlock, fromPos, moving);
/* 42 */     if (world.m_277086_(pos) > 0) {
/* 43 */       SchoolBellRedstoneOnProcedure.execute((LevelAccessor)world, pos.m_123341_(), pos.m_123342_(), pos.m_123343_());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_213897_(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
/* 49 */     super.m_213897_(blockstate, world, pos, random);
/* 50 */     int x = pos.m_123341_();
/* 51 */     int y = pos.m_123342_();
/* 52 */     int z = pos.m_123343_();
/* 53 */     SchoolBellUpdateTickProcedure.execute((LevelAccessor)world, x, y, z);
/* 54 */     world.m_186460_(pos, this, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuProvider m_7246_(BlockState state, Level worldIn, BlockPos pos) {
/* 59 */     BlockEntity tileEntity = worldIn.m_7702_(pos);
/* 60 */     MenuProvider menuProvider = (MenuProvider)tileEntity; return (tileEntity instanceof MenuProvider) ? menuProvider : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity m_142194_(BlockPos pos, BlockState state) {
/* 65 */     return (BlockEntity)new SchoolBellBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 70 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 71 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 72 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_6810_(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
/* 77 */     if (state.m_60734_() != newState.m_60734_()) {
/* 78 */       BlockEntity blockEntity = world.m_7702_(pos);
/* 79 */       if (blockEntity instanceof SchoolBellBlockEntity) { SchoolBellBlockEntity be = (SchoolBellBlockEntity)blockEntity;
/* 80 */         Containers.m_19002_(world, pos, (Container)be);
/* 81 */         world.m_46717_(pos, this); }
/*    */       
/* 83 */       super.m_6810_(state, world, pos, newState, isMoving);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_7278_(BlockState state) {
/* 89 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6782_(BlockState blockState, Level world, BlockPos pos) {
/* 94 */     BlockEntity tileentity = world.m_7702_(pos);
/* 95 */     if (tileentity instanceof SchoolBellBlockEntity) { SchoolBellBlockEntity be = (SchoolBellBlockEntity)tileentity;
/* 96 */       return AbstractContainerMenu.m_38938_((Container)be); }
/*    */     
/* 98 */     return 0;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\SchoolBellBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */