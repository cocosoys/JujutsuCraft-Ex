/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraftforge.event.entity.living.LivingEvent;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*    */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @EventBusSubscriber
/*    */ public class WhenPlayerJumpProcedure
/*    */ {
/*    */   @SubscribeEvent
/*    */   public static void onEntityJump(LivingEvent.LivingJumpEvent event) {
/* 19 */     execute((Event)event, (Entity)event.getEntity());
/*    */   }
/*    */   
/*    */   public static void execute(Entity entity) {
/* 23 */     execute(null, entity);
/*    */   }
/*    */   
/*    */   private static void execute(@Nullable Event event, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: aload_1
/*    */     //   6: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   9: ifeq -> 109
/*    */     //   12: aload_1
/*    */     //   13: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   16: astore_2
/*    */     //   17: aload_2
/*    */     //   18: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   21: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   24: ifeq -> 109
/*    */     //   27: aload_1
/*    */     //   28: new net/minecraft/world/phys/Vec3
/*    */     //   31: dup
/*    */     //   32: aload_1
/*    */     //   33: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   36: invokevirtual m_7096_ : ()D
/*    */     //   39: aload_1
/*    */     //   40: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   43: invokevirtual m_7098_ : ()D
/*    */     //   46: dconst_1
/*    */     //   47: aload_1
/*    */     //   48: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   51: ifeq -> 82
/*    */     //   54: aload_1
/*    */     //   55: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   58: astore_3
/*    */     //   59: aload_3
/*    */     //   60: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   63: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   66: ifeq -> 82
/*    */     //   69: aload_3
/*    */     //   70: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   73: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   76: invokevirtual m_19564_ : ()I
/*    */     //   79: goto -> 83
/*    */     //   82: iconst_0
/*    */     //   83: iconst_1
/*    */     //   84: iadd
/*    */     //   85: i2d
/*    */     //   86: ldc2_w 0.15
/*    */     //   89: dmul
/*    */     //   90: dsub
/*    */     //   91: dconst_0
/*    */     //   92: invokestatic max : (DD)D
/*    */     //   95: dmul
/*    */     //   96: aload_1
/*    */     //   97: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   100: invokevirtual m_7094_ : ()D
/*    */     //   103: invokespecial <init> : (DDD)V
/*    */     //   106: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   109: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #27	-> 0
/*    */     //   #28	-> 4
/*    */     //   #29	-> 5
/*    */     //   #30	-> 27
/*    */     //   #31	-> 39
/*    */     //   #32	-> 97
/*    */     //   #30	-> 106
/*    */     //   #34	-> 109
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   59	23	3	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   17	92	2	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	110	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*    */     //   0	110	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WhenPlayerJumpProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */