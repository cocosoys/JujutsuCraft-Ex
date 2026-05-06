/*     */ package net.mcreator.jujutsucraft.block;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.block.entity.DomainHoleBlockEntity;
/*     */ import net.mcreator.jujutsucraft.procedures.DomainHoleOnTickUpdateProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.Direction;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.MenuProvider;
/*     */ import net.minecraft.world.entity.Mob;
/*     */ import net.minecraft.world.item.context.BlockPlaceContext;
/*     */ import net.minecraft.world.level.BlockGetter;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.LevelReader;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.level.block.EntityBlock;
/*     */ import net.minecraft.world.level.block.SimpleWaterloggedBlock;
/*     */ import net.minecraft.world.level.block.SoundType;
/*     */ import net.minecraft.world.level.block.entity.BlockEntity;
/*     */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.level.block.state.StateDefinition;
/*     */ import net.minecraft.world.level.block.state.properties.BlockStateProperties;
/*     */ import net.minecraft.world.level.block.state.properties.BooleanProperty;
/*     */ import net.minecraft.world.level.block.state.properties.Property;
/*     */ import net.minecraft.world.level.material.Fluid;
/*     */ import net.minecraft.world.level.material.FluidState;
/*     */ import net.minecraft.world.level.material.Fluids;
/*     */ import net.minecraft.world.level.material.MapColor;
/*     */ import net.minecraft.world.level.material.PushReaction;
/*     */ import net.minecraft.world.level.pathfinder.BlockPathTypes;
/*     */ import net.minecraft.world.phys.shapes.CollisionContext;
/*     */ import net.minecraft.world.phys.shapes.Shapes;
/*     */ import net.minecraft.world.phys.shapes.VoxelShape;
/*     */ import net.minecraftforge.common.IPlantable;
/*     */ 
/*     */ public class DomainHoleBlock extends Block implements SimpleWaterloggedBlock, EntityBlock {
/*  39 */   public static final BooleanProperty WATERLOGGED = BlockStateProperties.f_61362_;
/*     */   
/*     */   public DomainHoleBlock() {
/*  42 */     super(BlockBehaviour.Properties.m_284310_().m_60996_().m_284180_(MapColor.f_283808_).m_60918_(SoundType.f_56744_).m_60913_(-1.0F, 66.5F).m_60910_().m_60955_().m_278166_(PushReaction.IGNORE).m_60924_((bs, br, bp) -> false));
/*  43 */     m_49959_((BlockState)((BlockState)this.f_49792_.m_61090_()).m_61124_((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7420_(BlockState state, BlockGetter reader, BlockPos pos) {
/*  48 */     return state.m_60819_().m_76178_();
/*     */   }
/*     */ 
/*     */   
/*     */   public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
/*  53 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape m_5909_(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
/*  58 */     return Shapes.m_83040_();
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape m_5940_(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
/*  63 */     return Shapes.m_83040_();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
/*  68 */     super.m_7926_(builder);
/*  69 */     builder.m_61104_(new Property[] { (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState m_5573_(BlockPlaceContext context) {
/*  74 */     boolean flag = (context.m_43725_().m_6425_(context.m_8083_()).m_76152_() == Fluids.f_76193_);
/*  75 */     return (BlockState)super.m_5573_(context).m_61124_((Property)WATERLOGGED, Boolean.valueOf(flag));
/*     */   }
/*     */ 
/*     */   
/*     */   public FluidState m_5888_(BlockState state) {
/*  80 */     return ((Boolean)state.m_61143_((Property)WATERLOGGED)).booleanValue() ? Fluids.f_76193_.m_76068_(false) : super.m_5888_(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState m_7417_(BlockState state, Direction facing, BlockState facingState, LevelAccessor world, BlockPos currentPos, BlockPos facingPos) {
/*  85 */     if (((Boolean)state.m_61143_((Property)WATERLOGGED)).booleanValue()) {
/*  86 */       world.m_186469_(currentPos, (Fluid)Fluids.f_76193_, Fluids.f_76193_.m_6718_((LevelReader)world));
/*     */     }
/*  88 */     return super.m_7417_(state, facing, facingState, world, currentPos, facingPos);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_6864_(BlockState state, BlockPlaceContext context) {
/*  93 */     return (context.m_43722_().m_41720_() != m_5456_());
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPathTypes getBlockPathType(BlockState state, BlockGetter world, BlockPos pos, Mob entity) {
/*  98 */     return BlockPathTypes.WALKABLE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, IPlantable plantable) {
/* 103 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_6807_(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
/* 108 */     super.m_6807_(blockstate, world, pos, oldState, moving);
/* 109 */     world.m_186460_(pos, this, 10);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_213897_(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
/* 114 */     super.m_213897_(blockstate, world, pos, random);
/* 115 */     int x = pos.m_123341_();
/* 116 */     int y = pos.m_123342_();
/* 117 */     int z = pos.m_123343_();
/* 118 */     DomainHoleOnTickUpdateProcedure.execute((LevelAccessor)world, x, y, z);
/* 119 */     world.m_186460_(pos, this, 10);
/*     */   }
/*     */ 
/*     */   
/*     */   public MenuProvider m_7246_(BlockState state, Level worldIn, BlockPos pos) {
/* 124 */     BlockEntity tileEntity = worldIn.m_7702_(pos);
/* 125 */     MenuProvider menuProvider = (MenuProvider)tileEntity; return (tileEntity instanceof MenuProvider) ? menuProvider : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity m_142194_(BlockPos pos, BlockState state) {
/* 130 */     return (BlockEntity)new DomainHoleBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 135 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 136 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 137 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\DomainHoleBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */