/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.init.JujutsucraftModItems;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.item.Item;
/*    */ import net.minecraft.world.level.GameType;
/*    */ 
/*    */ public class ProfessionDecidedProcedure {
/*    */   public static void execute(Entity entity) {
/* 16 */     if (entity == null) {
/*    */       return;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 27 */     if (!(new Object() { public boolean checkGamemode(Entity _ent) { if (_ent instanceof ServerPlayer) { ServerPlayer _serverPlayer = (ServerPlayer)_ent; return (_serverPlayer.f_8941_.m_9290_() == GameType.CREATIVE); }  if (_ent.m_9236_().m_5776_() && _ent instanceof Player) { Player _player = (Player)_ent; return (Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.CREATIVE); }  return false; } }).checkGamemode(entity)) {
/*    */       
/* 29 */       Entity _ent = entity;
/* 30 */       if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
/* 31 */         _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), (_ent.m_9236_() instanceof ServerLevel) ? (ServerLevel)_ent.m_9236_() : null, 4, _ent
/* 32 */               .m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "clear @s jujutsucraft:profession_changer 1");
/*    */       }
/*    */     } 
/*    */     
/* 36 */     if (entity instanceof Player) { Player _player = (Player)entity;
/* 37 */       _player.m_36335_().m_41524_((Item)JujutsucraftModItems.PROFESSION_CHANGER.get(), 10); }
/* 38 */      if (entity instanceof Player) { Player _player = (Player)entity;
/* 39 */       _player.m_6915_(); }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ProfessionDecidedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */