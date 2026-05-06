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
/*    */ public class EffectKirinEffectExpiresProcedure
/*    */ {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/* 14 */     if (entity == null)
/*    */       return; 
/* 16 */     JujutsucraftMod.queueServerWork(1, () -> {
/*    */           // Byte code:
/*    */           //   0: aload_0
/*    */           //   1: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   4: ifeq -> 28
/*    */           //   7: aload_0
/*    */           //   8: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   11: astore_1
/*    */           //   12: aload_1
/*    */           //   13: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_KIRIN : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   16: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   19: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   22: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */           //   25: ifne -> 254
/*    */           //   28: aload_0
/*    */           //   29: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   32: ifeq -> 71
/*    */           //   35: aload_0
/*    */           //   36: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   39: astore_2
/*    */           //   40: aload_2
/*    */           //   41: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   44: invokevirtual m_5776_ : ()Z
/*    */           //   47: ifne -> 71
/*    */           //   50: aload_2
/*    */           //   51: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   54: dup
/*    */           //   55: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   58: sipush #600
/*    */           //   61: iconst_4
/*    */           //   62: iconst_1
/*    */           //   63: iconst_1
/*    */           //   64: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   67: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   70: pop
/*    */           //   71: aload_0
/*    */           //   72: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   75: ifeq -> 114
/*    */           //   78: aload_0
/*    */           //   79: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   82: astore_2
/*    */           //   83: aload_2
/*    */           //   84: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   87: invokevirtual m_5776_ : ()Z
/*    */           //   90: ifne -> 114
/*    */           //   93: aload_2
/*    */           //   94: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   97: dup
/*    */           //   98: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   101: sipush #600
/*    */           //   104: iconst_2
/*    */           //   105: iconst_1
/*    */           //   106: iconst_1
/*    */           //   107: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   110: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   113: pop
/*    */           //   114: aload_0
/*    */           //   115: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   118: ifeq -> 156
/*    */           //   121: aload_0
/*    */           //   122: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   125: astore_2
/*    */           //   126: aload_2
/*    */           //   127: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   130: invokevirtual m_5776_ : ()Z
/*    */           //   133: ifne -> 156
/*    */           //   136: aload_2
/*    */           //   137: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   140: dup
/*    */           //   141: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
/*    */           //   144: bipush #10
/*    */           //   146: iconst_0
/*    */           //   147: iconst_0
/*    */           //   148: iconst_0
/*    */           //   149: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   152: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   155: pop
/*    */           //   156: aload_0
/*    */           //   157: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   160: ifeq -> 205
/*    */           //   163: aload_0
/*    */           //   164: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   167: astore_2
/*    */           //   168: aload_2
/*    */           //   169: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   172: invokevirtual m_5776_ : ()Z
/*    */           //   175: ifne -> 205
/*    */           //   178: aload_2
/*    */           //   179: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   182: dup
/*    */           //   183: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   186: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   189: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   192: sipush #600
/*    */           //   195: iconst_4
/*    */           //   196: iconst_0
/*    */           //   197: iconst_0
/*    */           //   198: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   201: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   204: pop
/*    */           //   205: aload_0
/*    */           //   206: instanceof net/minecraft/world/entity/LivingEntity
/*    */           //   209: ifeq -> 254
/*    */           //   212: aload_0
/*    */           //   213: checkcast net/minecraft/world/entity/LivingEntity
/*    */           //   216: astore_2
/*    */           //   217: aload_2
/*    */           //   218: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */           //   221: invokevirtual m_5776_ : ()Z
/*    */           //   224: ifne -> 254
/*    */           //   227: aload_2
/*    */           //   228: new net/minecraft/world/effect/MobEffectInstance
/*    */           //   231: dup
/*    */           //   232: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */           //   235: invokevirtual get : ()Ljava/lang/Object;
/*    */           //   238: checkcast net/minecraft/world/effect/MobEffect
/*    */           //   241: sipush #200
/*    */           //   244: iconst_4
/*    */           //   245: iconst_0
/*    */           //   246: iconst_0
/*    */           //   247: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */           //   250: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */           //   253: pop
/*    */           //   254: return
/*    */           // Line number table:
/*    */           //   Java source line number -> byte code offset
/*    */           //   #17	-> 0
/*    */           //   #18	-> 28
/*    */           //   #19	-> 50
/*    */           //   #20	-> 71
/*    */           //   #21	-> 93
/*    */           //   #22	-> 114
/*    */           //   #23	-> 136
/*    */           //   #24	-> 156
/*    */           //   #25	-> 178
/*    */           //   #26	-> 205
/*    */           //   #27	-> 227
/*    */           //   #29	-> 254
/*    */           // Local variable table:
/*    */           //   start	length	slot	name	descriptor
/*    */           //   12	16	1	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   40	31	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   83	31	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   126	30	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   168	37	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   217	37	2	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */           //   0	255	0	entity	Lnet/minecraft/world/entity/Entity;
/*    */         });
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectKirinEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */