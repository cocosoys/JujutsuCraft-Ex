/*     */ package net.mcreator.jujutsucraft.block;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.block.entity.CursedBlockBlockEntity;
/*     */ import net.mcreator.jujutsucraft.procedures.CursedBlockOnBlockRightClickedProcedure;
/*     */ import net.mcreator.jujutsucraft.procedures.CursedBlockUpdateTickProcedure;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.core.Direction;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.InteractionHand;
/*     */ import net.minecraft.world.InteractionResult;
/*     */ import net.minecraft.world.MenuProvider;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.BlockGetter;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.level.block.EntityBlock;
/*     */ import net.minecraft.world.level.block.SoundType;
/*     */ import net.minecraft.world.level.block.entity.BlockEntity;
/*     */ import net.minecraft.world.level.block.state.BlockBehaviour;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
/*     */ import net.minecraft.world.phys.BlockHitResult;
/*     */ import net.minecraft.world.phys.shapes.CollisionContext;
/*     */ import net.minecraft.world.phys.shapes.Shapes;
/*     */ import net.minecraft.world.phys.shapes.VoxelShape;
/*     */ 
/*     */ public class CursedBlockBlock
/*     */   extends Block
/*     */   implements EntityBlock
/*     */ {
/*     */   public CursedBlockBlock() {
/*  35 */     super(BlockBehaviour.Properties.m_284310_().m_280658_(NoteBlockInstrument.BASEDRUM).m_60918_(SoundType.f_279557_).m_60978_(5.0F).m_60953_(s -> 1).m_60955_().m_60977_().m_60924_((bs, br, bp) -> false));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_7420_(BlockState state, BlockGetter reader, BlockPos pos) {
/*  40 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
/*  45 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape m_5909_(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
/*  50 */     return Shapes.m_83040_();
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_213897_(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
/*  55 */     super.m_213897_(blockstate, world, pos, random);
/*  56 */     int x = pos.m_123341_();
/*  57 */     int y = pos.m_123342_();
/*  58 */     int z = pos.m_123343_();
/*  59 */     CursedBlockUpdateTickProcedure.execute((LevelAccessor)world, x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_7892_(BlockState blockstate, Level world, BlockPos pos, Entity entity) {
/*  64 */     super.m_7892_(blockstate, world, pos, entity);
/*  65 */     CursedBlockUpdateTickProcedure.execute((LevelAccessor)world, pos.m_123341_(), pos.m_123342_(), pos.m_123343_());
/*     */   }
/*     */ 
/*     */   
/*     */   public void m_141947_(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
/*  70 */     super.m_141947_(world, pos, blockstate, entity);
/*  71 */     CursedBlockUpdateTickProcedure.execute((LevelAccessor)world, pos.m_123341_(), pos.m_123342_(), pos.m_123343_());
/*     */   }
/*     */ 
/*     */   
/*     */   public InteractionResult m_6227_(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
/*  76 */     super.m_6227_(blockstate, world, pos, entity, hand, hit);
/*  77 */     int x = pos.m_123341_();
/*  78 */     int y = pos.m_123342_();
/*  79 */     int z = pos.m_123343_();
/*  80 */     double hitX = (hit.m_82450_()).f_82479_;
/*  81 */     double hitY = (hit.m_82450_()).f_82480_;
/*  82 */     double hitZ = (hit.m_82450_()).f_82481_;
/*  83 */     Direction direction = hit.m_82434_();
/*  84 */     CursedBlockOnBlockRightClickedProcedure.execute((LevelAccessor)world, x, y, z, (Entity)entity);
/*  85 */     return InteractionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   public MenuProvider m_7246_(BlockState state, Level worldIn, BlockPos pos) {
/*  90 */     BlockEntity tileEntity = worldIn.m_7702_(pos);
/*  91 */     MenuProvider menuProvider = (MenuProvider)tileEntity; return (tileEntity instanceof MenuProvider) ? menuProvider : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity m_142194_(BlockPos pos, BlockState state) {
/*  96 */     return (BlockEntity)new CursedBlockBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean m_8133_(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
/* 101 */     super.m_8133_(state, world, pos, eventID, eventParam);
/* 102 */     BlockEntity blockEntity = world.m_7702_(pos);
/* 103 */     return (blockEntity == null) ? false : blockEntity.m_7531_(eventID, eventParam);
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\block\CursedBlockBlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */