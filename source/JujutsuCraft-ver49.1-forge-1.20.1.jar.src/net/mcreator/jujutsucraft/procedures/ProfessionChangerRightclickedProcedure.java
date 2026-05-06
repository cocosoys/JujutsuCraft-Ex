/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import io.netty.buffer.Unpooled;
/*    */ import net.mcreator.jujutsucraft.world.inventory.SelectProfessionMenu;
/*    */ import net.minecraft.core.BlockPos;
/*    */ import net.minecraft.network.FriendlyByteBuf;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.MenuProvider;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Inventory;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.inventory.AbstractContainerMenu;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraftforge.network.NetworkHooks;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProfessionChangerRightclickedProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 22 */     if (entity == null)
/*    */       return; 
/* 24 */     if (entity instanceof ServerPlayer) { ServerPlayer _ent = (ServerPlayer)entity;
/* 25 */       final BlockPos _bpos = BlockPos.m_274561_(x, y, z);
/* 26 */       NetworkHooks.openScreen(_ent, new MenuProvider()
/*    */           {
/*    */             public Component m_5446_() {
/* 29 */               return (Component)Component.m_237113_("SelectProfession");
/*    */             }
/*    */ 
/*    */             
/*    */             public AbstractContainerMenu m_7208_(int id, Inventory inventory, Player player) {
/* 34 */               return (AbstractContainerMenu)new SelectProfessionMenu(id, inventory, (new FriendlyByteBuf(Unpooled.buffer())).m_130064_(_bpos));
/*    */             }
/*    */           }_bpos); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ProfessionChangerRightclickedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */