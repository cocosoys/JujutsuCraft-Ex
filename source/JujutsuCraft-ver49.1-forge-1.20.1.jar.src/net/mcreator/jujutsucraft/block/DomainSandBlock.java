/*    */ package net.mcreator.jujutsucraft.block;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsuBarrierBase;
/*    */ import net.mcreator.jujutsucraft.block.entity.DomainSandBlockEntity;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.Direction;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.level.BlockGetter;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.EntityBlock;
/*    */ import net.minecraft.world.level.block.SoundType;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
/*    */ import net.minecraft.world.level.material.PushReaction;
/*    */ import net.minecraftforge.common.IPlantable;
/*    */ 
/*    */ 
/*    */ public class DomainSandBlock
/*    */   extends JujutsuBarrierBase
/*    */   implements EntityBlock
/*    */ {
/*    */   public DomainSandBlock() {
/* 25 */     super(BlockBehaviour.Properties.m_284310_().m_280658_(NoteBlockInstrument.SNARE).m_60918_(SoundType.f_56746_).m_60913_(-1.0F, 9999.0F).m_278166_(PushReaction.BLOCK).m_60982_((bs, br, bp) -> true).m_60991_((bs, br, bp) -> true)
/* 26 */         .m_60960_((bs, br, bp) -> false)
/* 27 */         .m_60971_((bs, br, bp) -> false));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean m_7420_(BlockState state, BlockGetter reader, BlockPos pos) {
/* 33 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
/* 38 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, IPlantable plantable) {
/* 43 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuProvider m_7246_(BlockState state, Level worldIn, BlockPos pos) {
/* 48 */     BlockEntity tileEntity = worldIn.m_7702_(pos);
/* 49 */     MenuProvider menuProvider = (MenuProvider)tileEntity; return (tileEntity instanceof MenuProvider) ? menuProvider : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity m_142194_(BlockPos pos, BlockState state) {
/* 54 */     return (BlockEntity)new DomainSandBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 59 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 60 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 61 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\DomainSandBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */