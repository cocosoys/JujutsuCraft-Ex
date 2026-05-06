/*    */ package net.mcreator.jujutsucraft.block;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsuBarrierBase;
/*    */ import net.mcreator.jujutsucraft.block.entity.DomainWhiteBlockEntity;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DomainWhiteBlock
/*    */   extends JujutsuBarrierBase
/*    */   implements EntityBlock
/*    */ {
/*    */   public DomainWhiteBlock() {
/* 28 */     super(BlockBehaviour.Properties.m_284310_().m_280658_(NoteBlockInstrument.BASEDRUM).m_60918_(SoundType.f_56742_).m_60913_(-1.0F, 9999.0F).m_60953_(s -> 15).m_278166_(PushReaction.BLOCK)
/* 29 */         .m_60960_((bs, br, bp) -> false)
/* 30 */         .m_60971_((bs, br, bp) -> false));
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
/* 35 */     return 15;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, IPlantable plantable) {
/* 40 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuProvider m_7246_(BlockState state, Level worldIn, BlockPos pos) {
/* 45 */     BlockEntity tileEntity = worldIn.m_7702_(pos);
/* 46 */     MenuProvider menuProvider = (MenuProvider)tileEntity; return (tileEntity instanceof MenuProvider) ? menuProvider : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity m_142194_(BlockPos pos, BlockState state) {
/* 51 */     return (BlockEntity)new DomainWhiteBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 56 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 57 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 58 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\DomainWhiteBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */