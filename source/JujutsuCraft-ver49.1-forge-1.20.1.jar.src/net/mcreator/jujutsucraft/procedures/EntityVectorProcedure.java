/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.PacketHandler;
/*    */ import net.mcreator.jujutsucraft.PlayerVelocityPacket;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.Level;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ import net.minecraftforge.network.PacketDistributor;
/*    */ 
/*    */ 
/*    */ public class EntityVectorProcedure
/*    */ {
/*    */   public static void execute(Entity entity_a, double vx, double vy, double vz) {
/* 15 */     if (entity_a == null)
/*    */       return; 
/* 17 */     entity_a.m_20256_(new Vec3(vx, vy, vz));
/* 18 */     if (entity_a instanceof ServerPlayer) {
/* 19 */       Level world = entity_a.m_9236_();
/* 20 */       if (!world.f_46443_)
/* 21 */         PacketHandler.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)entity_a), new PlayerVelocityPacket(vx, vy, vz)); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityVectorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */