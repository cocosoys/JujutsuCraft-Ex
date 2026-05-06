package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class Effect16Procedure {
  public static void execute(Entity entityiterator) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aconst_null
    //   6: astore_1
    //   7: iconst_0
    //   8: istore_2
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: dconst_0
    //   15: dstore #7
    //   17: dconst_0
    //   18: dstore #9
    //   20: dconst_0
    //   21: dstore #11
    //   23: dconst_0
    //   24: dstore #13
    //   26: dconst_0
    //   27: dstore #15
    //   29: dconst_0
    //   30: dstore #17
    //   32: dconst_0
    //   33: dstore #19
    //   35: aload_0
    //   36: astore_1
    //   37: aload_1
    //   38: invokevirtual m_20185_ : ()D
    //   41: dstore_3
    //   42: aload_1
    //   43: invokevirtual m_20186_ : ()D
    //   46: aload_1
    //   47: invokevirtual m_20206_ : ()F
    //   50: f2d
    //   51: ldc2_w 0.5
    //   54: dmul
    //   55: dadd
    //   56: dstore #5
    //   58: aload_1
    //   59: invokevirtual m_20189_ : ()D
    //   62: dstore #7
    //   64: aload_1
    //   65: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   68: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   71: new net/minecraft/resources/ResourceLocation
    //   74: dup
    //   75: ldc 'forge:not_living'
    //   77: invokespecial <init> : (Ljava/lang/String;)V
    //   80: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   83: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   86: ifne -> 287
    //   89: aload_1
    //   90: instanceof net/minecraft/world/entity/LivingEntity
    //   93: ifeq -> 287
    //   96: aload_1
    //   97: checkcast net/minecraft/world/entity/LivingEntity
    //   100: astore #21
    //   102: aload #21
    //   104: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   107: invokevirtual m_5776_ : ()Z
    //   110: ifne -> 287
    //   113: aload #21
    //   115: new net/minecraft/world/effect/MobEffectInstance
    //   118: dup
    //   119: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   122: invokevirtual get : ()Ljava/lang/Object;
    //   125: checkcast net/minecraft/world/effect/MobEffect
    //   128: aload_1
    //   129: instanceof net/minecraft/world/entity/LivingEntity
    //   132: ifeq -> 178
    //   135: aload_1
    //   136: checkcast net/minecraft/world/entity/LivingEntity
    //   139: astore #22
    //   141: aload #22
    //   143: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   146: invokevirtual get : ()Ljava/lang/Object;
    //   149: checkcast net/minecraft/world/effect/MobEffect
    //   152: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   155: ifeq -> 178
    //   158: aload #22
    //   160: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   163: invokevirtual get : ()Ljava/lang/Object;
    //   166: checkcast net/minecraft/world/effect/MobEffect
    //   169: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   172: invokevirtual m_19557_ : ()I
    //   175: goto -> 179
    //   178: iconst_0
    //   179: sipush #400
    //   182: iadd
    //   183: sipush #1800
    //   186: invokestatic min : (II)I
    //   189: aload_1
    //   190: instanceof net/minecraft/world/entity/LivingEntity
    //   193: ifeq -> 219
    //   196: aload_1
    //   197: checkcast net/minecraft/world/entity/LivingEntity
    //   200: astore #23
    //   202: aload #23
    //   204: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   207: invokevirtual get : ()Ljava/lang/Object;
    //   210: checkcast net/minecraft/world/effect/MobEffect
    //   213: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   216: ifne -> 223
    //   219: iconst_0
    //   220: goto -> 280
    //   223: aload_1
    //   224: instanceof net/minecraft/world/entity/LivingEntity
    //   227: ifeq -> 273
    //   230: aload_1
    //   231: checkcast net/minecraft/world/entity/LivingEntity
    //   234: astore #24
    //   236: aload #24
    //   238: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   241: invokevirtual get : ()Ljava/lang/Object;
    //   244: checkcast net/minecraft/world/effect/MobEffect
    //   247: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   250: ifeq -> 273
    //   253: aload #24
    //   255: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_POISON : Lnet/minecraftforge/registries/RegistryObject;
    //   258: invokevirtual get : ()Ljava/lang/Object;
    //   261: checkcast net/minecraft/world/effect/MobEffect
    //   264: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   267: invokevirtual m_19564_ : ()I
    //   270: goto -> 274
    //   273: iconst_0
    //   274: iconst_1
    //   275: iadd
    //   276: iconst_4
    //   277: invokestatic min : (II)I
    //   280: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   283: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   286: pop
    //   287: aload_1
    //   288: instanceof net/minecraft/world/entity/LivingEntity
    //   291: ifeq -> 332
    //   294: aload_1
    //   295: checkcast net/minecraft/world/entity/LivingEntity
    //   298: astore #21
    //   300: aload #21
    //   302: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   305: invokevirtual m_5776_ : ()Z
    //   308: ifne -> 332
    //   311: aload #21
    //   313: new net/minecraft/world/effect/MobEffectInstance
    //   316: dup
    //   317: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
    //   320: bipush #10
    //   322: iconst_4
    //   323: iconst_0
    //   324: iconst_0
    //   325: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   328: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   331: pop
    //   332: aload_1
    //   333: instanceof net/minecraft/world/entity/LivingEntity
    //   336: ifeq -> 377
    //   339: aload_1
    //   340: checkcast net/minecraft/world/entity/LivingEntity
    //   343: astore #21
    //   345: aload #21
    //   347: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   350: invokevirtual m_5776_ : ()Z
    //   353: ifne -> 377
    //   356: aload #21
    //   358: new net/minecraft/world/effect/MobEffectInstance
    //   361: dup
    //   362: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   365: bipush #20
    //   367: iconst_4
    //   368: iconst_0
    //   369: iconst_0
    //   370: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   373: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   376: pop
    //   377: aload_1
    //   378: instanceof net/minecraft/world/entity/LivingEntity
    //   381: ifeq -> 423
    //   384: aload_1
    //   385: checkcast net/minecraft/world/entity/LivingEntity
    //   388: astore #21
    //   390: aload #21
    //   392: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   395: invokevirtual m_5776_ : ()Z
    //   398: ifne -> 423
    //   401: aload #21
    //   403: new net/minecraft/world/effect/MobEffectInstance
    //   406: dup
    //   407: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   410: sipush #200
    //   413: iconst_0
    //   414: iconst_0
    //   415: iconst_0
    //   416: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   419: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   422: pop
    //   423: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 4
    //   #17	-> 5
    //   #18	-> 7
    //   #19	-> 9
    //   #20	-> 11
    //   #21	-> 14
    //   #22	-> 17
    //   #23	-> 20
    //   #24	-> 23
    //   #25	-> 26
    //   #26	-> 29
    //   #27	-> 32
    //   #28	-> 35
    //   #29	-> 37
    //   #30	-> 42
    //   #31	-> 58
    //   #32	-> 64
    //   #33	-> 89
    //   #34	-> 113
    //   #35	-> 128
    //   #36	-> 189
    //   #37	-> 219
    //   #38	-> 223
    //   #34	-> 283
    //   #41	-> 287
    //   #42	-> 311
    //   #43	-> 332
    //   #44	-> 356
    //   #45	-> 377
    //   #46	-> 401
    //   #47	-> 423
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   141	37	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   202	17	23	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   236	37	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   223	57	23	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   102	185	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   300	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   345	32	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   390	33	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	424	0	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   7	417	1	entity_a	Lnet/minecraft/world/entity/Entity;
    //   9	415	2	logic_a	Z
    //   11	413	3	x_pos	D
    //   14	410	5	y_pos	D
    //   17	407	7	z_pos	D
    //   20	404	9	speed	D
    //   23	401	11	CNT6	D
    //   26	398	13	picth	D
    //   29	395	15	num1	D
    //   32	392	17	range	D
    //   35	389	19	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\Effect16Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */