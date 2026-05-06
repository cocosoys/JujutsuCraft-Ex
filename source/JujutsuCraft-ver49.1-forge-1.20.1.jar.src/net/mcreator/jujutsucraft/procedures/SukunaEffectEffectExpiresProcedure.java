/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.mcreator.jujutsucraft.JujutsucraftMod;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SukunaEffectEffectExpiresProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/* 15 */     if (entity == null)
/*    */       return; 
/* 17 */     JujutsucraftMod.queueServerWork(1, () -> {
/*    */           // Byte code:
/*    */           //   0: aload_0
/*    */           //   1: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   4: ifeq -> 30
/*    */           //   7: aload_0
/*    */           //   8: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   11: astore #8
/*    */           //   13: aload #8
/*    */           //   15: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   18: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   21: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   24: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   27: ifne -> 228
/*    */           //   30: aload_0
/*    */           //   31: instanceof net/minecraft/world/entity/player/Player
/*    */           //   34: ifeq -> 228
/*    */           //   37: aload_0
/*    */           //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */           //   41: ldc 'FlagSukuna'
/*    */           //   43: iconst_0
/*    */           //   44: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */           //   47: aload_0
/*    */           //   48: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   51: ifeq -> 92
/*    */           //   54: aload_0
/*    */           //   55: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   58: astore #9
/*    */           //   60: aload #9
/*    */           //   62: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   65: invokevirtual m_5776_ : ()Z
/*    */           //   68: ifne -> 92
/*    */           //   71: aload #9
/*    */           //   73: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   76: dup
/*    */           //   77: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   80: bipush #40
/*    */           //   82: iconst_0
/*    */           //   83: iconst_0
/*    */           //   84: iconst_0
/*    */           //   85: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   88: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   91: pop
/*    */           //   92: aload_0
/*    */           //   93: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   96: ifeq -> 114
/*    */           //   99: aload_0
/*    */           //   100: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   103: astore #9
/*    */           //   105: aload #9
/*    */           //   107: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   110: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   113: pop
/*    */           //   114: aload_0
/*    */           //   115: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   118: ifeq -> 136
/*    */           //   121: aload_0
/*    */           //   122: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   125: astore #9
/*    */           //   127: aload #9
/*    */           //   129: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   132: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   135: pop
/*    */           //   136: aload_0
/*    */           //   137: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   140: ifeq -> 158
/*    */           //   143: aload_0
/*    */           //   144: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   147: astore #9
/*    */           //   149: aload #9
/*    */           //   151: getstatic net/minecraft/world/effect/MobEffects.f_19616_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   154: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   157: pop
/*    */           //   158: aload_0
/*    */           //   159: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   162: ifeq -> 186
/*    */           //   165: aload_0
/*    */           //   166: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   169: astore #9
/*    */           //   171: aload #9
/*    */           //   173: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   176: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   179: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   182: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   185: pop
/*    */           //   186: aload_0
/*    */           //   187: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   190: ifeq -> 214
/*    */           //   193: aload_0
/*    */           //   194: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   197: astore #9
/*    */           //   199: aload #9
/*    */           //   201: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   204: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   207: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   210: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   213: pop
/*    */           //   214: aload_0
/*    */           //   215: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */           //   218: aload_1
/*    */           //   219: dload_2
/*    */           //   220: dload #4
/*    */           //   222: dload #6
/*    */           //   224: aload_0
/*    */           //   225: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */           //   228: return
/*    */           // Line number table:
/*    */           //   Java source line number -> byte code offset
/*    */           //   #18	-> 0
/*    */           //   #19	-> 30
/*    */           //   #20	-> 37
/*    */           //   #21	-> 47
/*    */           //   #22	-> 71
/*    */           //   #23	-> 92
/*    */           //   #24	-> 105
/*    */           //   #25	-> 114
/*    */           //   #26	-> 127
/*    */           //   #27	-> 136
/*    */           //   #28	-> 149
/*    */           //   #29	-> 158
/*    */           //   #30	-> 171
/*    */           //   #31	-> 186
/*    */           //   #32	-> 199
/*    */           //   #33	-> 214
/*    */           //   #34	-> 218
/*    */           //   #37	-> 228
/*    */           // Local variable table:
/*    */           //   start	length	slot	name	descriptor
/*    */           //   13	17	8	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   60	32	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   105	9	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   127	9	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   149	9	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   171	15	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   199	15	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   0	229	0	entity	Lnet/minecraft/world/entity/Entity;
/*    */           //   0	229	1	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */           //   0	229	2	x	D
/*    */           //   0	229	4	y	D
/*    */           //   0	229	6	z	D
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SukunaEffectEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */