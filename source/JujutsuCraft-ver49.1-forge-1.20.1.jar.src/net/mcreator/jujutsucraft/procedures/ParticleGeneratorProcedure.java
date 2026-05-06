/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Locale;
/*    */ import net.minecraft.commands.CommandSource;
/*    */ import net.minecraft.commands.CommandSourceStack;
/*    */ import net.minecraft.network.chat.Component;
/*    */ import net.minecraft.server.level.ServerLevel;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ import net.minecraft.world.phys.Vec2;
/*    */ import net.minecraft.world.phys.Vec3;
/*    */ 
/*    */ public class ParticleGeneratorProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double caliber_radius, double count, double inaccuracy, double speed, double x1, double x2, double y1, double y2, double z1, double z2, String id) {
/* 15 */     if (id == null)
/*    */       return; 
/* 17 */     String particleCmd = "";
/* 18 */     double cosTheta = 0.0D;
/* 19 */     double dirZ = 0.0D;
/* 20 */     double dirY = 0.0D;
/* 21 */     double dirX = 0.0D;
/* 22 */     double dot = 0.0D;
/* 23 */     double spawnX = 0.0D;
/* 24 */     double spawnZ = 0.0D;
/* 25 */     double baseDist = 0.0D;
/* 26 */     double rad_inaccuracy = 0.0D;
/* 27 */     double spawnY = 0.0D;
/* 28 */     double maxCount = 0.0D;
/* 29 */     double dx = 0.0D;
/* 30 */     double dy = 0.0D;
/* 31 */     double dz = 0.0D;
/* 32 */     double cross2 = 0.0D;
/* 33 */     double cross3 = 0.0D;
/* 34 */     double cross1 = 0.0D;
/* 35 */     double rnd1 = 0.0D;
/* 36 */     double sinTheta = 0.0D;
/* 37 */     double rnd3 = 0.0D;
/* 38 */     double rDist = 0.0D;
/* 39 */     double rnd2 = 0.0D;
/* 40 */     dx = x2 - x1;
/* 41 */     dy = y2 - y1;
/* 42 */     dz = z2 - z1;
/* 43 */     baseDist = Math.sqrt(dx * dx + dy * dy + dz * dz);
/* 44 */     if (baseDist != 0.0D) {
/* 45 */       dx /= baseDist;
/* 46 */       dy /= baseDist;
/* 47 */       dz /= baseDist;
/*    */     } 
/* 49 */     rad_inaccuracy = Math.toRadians(inaccuracy * 0.5D);
/* 50 */     cosTheta = Math.cos(rad_inaccuracy);
/* 51 */     sinTheta = Math.sin(rad_inaccuracy);
/* 52 */     maxCount = Math.max(count, 1.0D);
/*    */     
/* 54 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 55 */       for (int index0 = 0; index0 < (int)maxCount; index0++) {
/* 56 */         dirX = dx;
/* 57 */         dirY = dy;
/* 58 */         dirZ = dz;
/* 59 */         if (inaccuracy != 0.0D) {
/* 60 */           rnd1 = Math.random() - 0.5D;
/* 61 */           rnd2 = Math.random() - 0.5D;
/* 62 */           rnd3 = Math.random() - 0.5D;
/* 63 */           rDist = Math.sqrt(rnd1 * rnd1 + rnd2 * rnd2 + rnd3 * rnd3);
/* 64 */           if (rDist != 0.0D) {
/* 65 */             rnd1 /= rDist;
/* 66 */             rnd2 /= rDist;
/* 67 */             rnd3 /= rDist;
/*    */           } 
/* 69 */           cross1 = rnd2 * dz - rnd3 * dy;
/* 70 */           cross2 = rnd3 * dx - rnd1 * dz;
/* 71 */           cross3 = rnd1 * dy - rnd2 * dx;
/* 72 */           dot = rnd1 * dx + rnd2 * dy + rnd3 * dz;
/* 73 */           dirX = dx * cosTheta + cross1 * sinTheta + rnd1 * dot * (1.0D - cosTheta);
/* 74 */           dirY = dy * cosTheta + cross2 * sinTheta + rnd2 * dot * (1.0D - cosTheta);
/* 75 */           dirZ = dz * cosTheta + cross3 * sinTheta + rnd3 * dot * (1.0D - cosTheta);
/*    */         } 
/* 77 */         spawnX = x1 + caliber_radius * (Math.random() - 0.5D);
/* 78 */         spawnY = y1 + caliber_radius * (Math.random() - 0.5D);
/* 79 */         spawnZ = z1 + caliber_radius * (Math.random() - 0.5D);
/* 80 */         particleCmd = String.format(Locale.US, "particle %s ~ ~ ~ %.4f %.4f %.4f %.4f 0 force", new Object[] { id, Double.valueOf(dirX), Double.valueOf(dirY), Double.valueOf(dirZ), Double.valueOf(speed) });
/* 81 */         _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3(spawnX, spawnY, spawnZ), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), particleCmd);
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ParticleGeneratorProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */