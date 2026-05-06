/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FlyEffectEffectExpiresProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 16 */     if (entity == null)
/*    */       return; 
/* 18 */     if (entity instanceof Player)
/* 19 */       JujutsucraftMod.queueServerWork(1, () -> {
/*    */             // Byte code:
/*    */             //   0: aload_0
/*    */             //   1: instanceof net/minecraft/world/entity/LivingEntity
/*    */             //   4: ifeq -> 28
/*    */             //   7: aload_0
/*    */             //   8: checkcast net/minecraft/world/entity/LivingEntity
/*    */             //   11: astore_1
/*    */             //   12: aload_1
/*    */             //   13: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */             //   16: invokevirtual get : ()Ljava/lang/Object;
/*    */             //   19: checkcast net/minecraft/world/effect/MobEffect
/*    */             //   22: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */             //   25: ifne -> 115
/*    */             //   28: aload_0
/*    */             //   29: instanceof net/minecraft/world/entity/player/Player
/*    */             //   32: ifeq -> 53
/*    */             //   35: aload_0
/*    */             //   36: checkcast net/minecraft/world/entity/player/Player
/*    */             //   39: astore_2
/*    */             //   40: aload_2
/*    */             //   41: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*    */             //   44: getfield f_35937_ : Z
/*    */             //   47: ifeq -> 53
/*    */             //   50: goto -> 115
/*    */             //   53: new net/mcreator/jujutsucraft/procedures/FlyEffectEffectExpiresProcedure$1
/*    */             //   56: dup
/*    */             //   57: invokespecial <init> : ()V
/*    */             //   60: aload_0
/*    */             //   61: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */             //   64: ifne -> 115
/*    */             //   67: aload_0
/*    */             //   68: instanceof net/minecraft/world/entity/player/Player
/*    */             //   71: ifeq -> 91
/*    */             //   74: aload_0
/*    */             //   75: checkcast net/minecraft/world/entity/player/Player
/*    */             //   78: astore_3
/*    */             //   79: aload_3
/*    */             //   80: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*    */             //   83: iconst_0
/*    */             //   84: putfield f_35936_ : Z
/*    */             //   87: aload_3
/*    */             //   88: invokevirtual m_6885_ : ()V
/*    */             //   91: aload_0
/*    */             //   92: instanceof net/minecraft/world/entity/player/Player
/*    */             //   95: ifeq -> 115
/*    */             //   98: aload_0
/*    */             //   99: checkcast net/minecraft/world/entity/player/Player
/*    */             //   102: astore_3
/*    */             //   103: aload_3
/*    */             //   104: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*    */             //   107: iconst_0
/*    */             //   108: putfield f_35935_ : Z
/*    */             //   111: aload_3
/*    */             //   112: invokevirtual m_6885_ : ()V
/*    */             //   115: return
/*    */             // Line number table:
/*    */             //   Java source line number -> byte code offset
/*    */             //   #20	-> 0
/*    */             //   #21	-> 28
/*    */             //   #31	-> 61
/*    */             //   #32	-> 67
/*    */             //   #33	-> 79
/*    */             //   #34	-> 87
/*    */             //   #36	-> 91
/*    */             //   #37	-> 103
/*    */             //   #38	-> 111
/*    */             //   #42	-> 115
/*    */             // Local variable table:
/*    */             //   start	length	slot	name	descriptor
/*    */             //   12	16	1	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
/*    */             //   40	13	2	_plr	Lnet/minecraft/world/entity/player/Player;
/*    */             //   79	12	3	_player	Lnet/minecraft/world/entity/player/Player;
/*    */             //   103	12	3	_player	Lnet/minecraft/world/entity/player/Player;
/*    */             //   0	116	0	entity	Lnet/minecraft/world/entity/Entity;
/*    */           }); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FlyEffectEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */