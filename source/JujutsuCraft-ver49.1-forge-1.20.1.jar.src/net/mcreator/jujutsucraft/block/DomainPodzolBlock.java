/*    */ package net.mcreator.jujutsucraft.block;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsuBarrierBase;
/*    */ import net.mcreator.jujutsucraft.block.entity.DomainPodzolBlockEntity;
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModBlocks;
/*    */ import net.minecraft.client.renderer.BiomeColors;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.core.Direction;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.item.ItemStack;
/*    */ import net.minecraft.world.level.BlockAndTintGetter;
/*    */ import net.minecraft.world.level.BlockGetter;
/*    */ import net.minecraft.world.level.GrassColor;
/*    */ import net.minecraft.world.level.ItemLike;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.block.Block;
/*    */ import net.minecraft.world.level.block.EntityBlock;
/*    */ import net.minecraft.world.level.block.SoundType;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ import net.minecraft.world.level.material.PushReaction;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.client.event.RegisterColorHandlersEvent;
/*    */ import net.minecraftforge.common.IPlantable;
/*    */ 
/*    */ public class DomainPodzolBlock
/*    */   extends JujutsuBarrierBase implements EntityBlock {
/*    */   public DomainPodzolBlock() {
/* 31 */     super(BlockBehaviour.Properties.m_284310_().m_60918_(SoundType.f_56739_).m_60913_(-1.0F, 9999.0F).m_278166_(PushReaction.BLOCK).m_60982_((bs, br, bp) -> true).m_60991_((bs, br, bp) -> true)
/* 32 */         .m_60960_((bs, br, bp) -> false)
/* 33 */         .m_60971_((bs, br, bp) -> false));
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
/* 38 */     return 15;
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
/* 54 */     return (BlockEntity)new DomainPodzolBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 59 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 60 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 61 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
/* 66 */     event.getBlockColors().m_92589_((bs, world, pos, index) -> 
/* 67 */         (world != null && pos != null) ? BiomeColors.m_108793_(world, pos) : GrassColor.m_46415_(0.5D, 1.0D), new Block[] {
/* 68 */           (Block)JujutsucraftModBlocks.DOMAIN_PODZOL.get() });
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
/* 73 */     event.getItemColors().m_92689_((stack, index) -> GrassColor.m_46415_(0.5D, 1.0D), new ItemLike[] { (ItemLike)JujutsucraftModBlocks.DOMAIN_PODZOL
/*    */           
/* 75 */           .get() });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\DomainPodzolBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */