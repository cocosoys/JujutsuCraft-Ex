/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.level.block.entity.BlockEntity;
/*    */ import net.minecraft.world.level.block.state.BlockState;
/*    */ 
/*    */ public class CursedBlockOnBlockRightClickedProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 17 */     if (entity == null)
/*    */       return; 
/* 19 */     if ((new Object() {
/*    */         public boolean checkGamemode(Entity _ent) {
/* 21 */           if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent;
/* 22 */             return (_serverPlayer.f_8941_.m_9290_() == GameType.CREATIVE); }
/* 23 */            if (_ent.m_9236_().m_5776_() && _ent instanceof Player) { Player _player = (Player)_ent;
/* 24 */             return (Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.CREATIVE); }
/*    */           
/* 26 */           return false;
/*    */         }
/* 28 */       }).checkGamemode(entity)) {
/* 29 */       if (!world.m_5776_()) {
/* 30 */         BlockPos _bp = BlockPos.m_274561_(x, y, z);
/* 31 */         BlockEntity _blockEntity = world.m_7702_(_bp);
/* 32 */         BlockState _bs = world.m_8055_(_bp);
/* 33 */         if (_blockEntity != null)
/* 34 */           _blockEntity.getPersistentData().m_128347_("run_type", (new Object() {
/*    */                 public double getValue(LevelAccessor world, BlockPos pos, String tag) {
/* 36 */                   BlockEntity blockEntity = world.m_7702_(pos);
/* 37 */                   if (blockEntity != null)
/* 38 */                     return blockEntity.getPersistentData().m_128459_(tag); 
/* 39 */                   return -1.0D;
/*    */                 }
/* 41 */               }).getValue(world, BlockPos.m_274561_(x, y, z), "run_type") + 1.0D); 
/* 42 */         if (world instanceof Level) { Level _level = (Level)world;
/* 43 */           _level.m_7260_(_bp, _bs, _bs, 3); }
/*    */       
/* 45 */       }  if ((new Object() {
/*    */           public double getValue(LevelAccessor world, BlockPos pos, String tag) {
/* 47 */             BlockEntity blockEntity = world.m_7702_(pos);
/* 48 */             if (blockEntity != null)
/* 49 */               return blockEntity.getPersistentData().m_128459_(tag); 
/* 50 */             return -1.0D;
/*    */           }
/* 52 */         }).getValue(world, BlockPos.m_274561_(x, y, z), "run_type") > 30.0D && 
/* 53 */         !world.m_5776_()) {
/* 54 */         BlockPos _bp = BlockPos.m_274561_(x, y, z);
/* 55 */         BlockEntity _blockEntity = world.m_7702_(_bp);
/* 56 */         BlockState _bs = world.m_8055_(_bp);
/* 57 */         if (_blockEntity != null)
/* 58 */           _blockEntity.getPersistentData().m_128347_("run_type", 0.0D); 
/* 59 */         if (world instanceof Level) { Level _level = (Level)world;
/* 60 */           _level.m_7260_(_bp, _bs, _bs, 3); }
/*    */       
/*    */       } 
/* 63 */       if (entity instanceof Player) { Player _player = (Player)entity; if (!_player.m_9236_().m_5776_())
/* 64 */           _player.m_5661_((Component)Component.m_237113_("" + (new Object() {
/*    */                   public double getValue(LevelAccessor world, BlockPos pos, String tag) {
/* 66 */                     BlockEntity blockEntity = world.m_7702_(pos);
/* 67 */                     if (blockEntity != null)
/* 68 */                       return blockEntity.getPersistentData().m_128459_(tag); 
/* 69 */                     return -1.0D;
/*    */                   }
/* 71 */                 },  ).getValue(world, BlockPos.m_274561_(x, y, z), "run_type")), false);  }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedBlockOnBlockRightClickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */