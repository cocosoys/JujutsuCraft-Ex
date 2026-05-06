package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIRokujushiMiyoProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 514
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'KnockbackFix'
    //   43: ldc2_w 4.0
    //   46: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   49: aload #7
    //   51: instanceof net/minecraft/world/entity/LivingEntity
    //   54: ifeq -> 103
    //   57: aload #7
    //   59: checkcast net/minecraft/world/entity/LivingEntity
    //   62: astore #16
    //   64: aload #16
    //   66: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   69: invokevirtual m_5776_ : ()Z
    //   72: ifne -> 103
    //   75: aload #16
    //   77: new net/minecraft/world/effect/MobEffectInstance
    //   80: dup
    //   81: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   84: invokevirtual get : ()Ljava/lang/Object;
    //   87: checkcast net/minecraft/world/effect/MobEffect
    //   90: bipush #20
    //   92: bipush #9
    //   94: iconst_0
    //   95: iconst_0
    //   96: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   99: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   102: pop
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/LivingEntity
    //   108: ifeq -> 129
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/LivingEntity
    //   116: astore #16
    //   118: aload #16
    //   120: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   123: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   126: ifne -> 177
    //   129: aload #7
    //   131: instanceof net/minecraft/world/entity/LivingEntity
    //   134: ifeq -> 177
    //   137: aload #7
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore #17
    //   144: aload #17
    //   146: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   149: invokevirtual m_5776_ : ()Z
    //   152: ifne -> 177
    //   155: aload #17
    //   157: new net/minecraft/world/effect/MobEffectInstance
    //   160: dup
    //   161: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   164: ldc 2147483647
    //   166: bipush #16
    //   168: iconst_0
    //   169: iconst_0
    //   170: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   173: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   176: pop
    //   177: aload #7
    //   179: instanceof net/minecraft/world/entity/LivingEntity
    //   182: ifeq -> 203
    //   185: aload #7
    //   187: checkcast net/minecraft/world/entity/LivingEntity
    //   190: astore #16
    //   192: aload #16
    //   194: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   197: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   200: ifne -> 250
    //   203: aload #7
    //   205: instanceof net/minecraft/world/entity/LivingEntity
    //   208: ifeq -> 250
    //   211: aload #7
    //   213: checkcast net/minecraft/world/entity/LivingEntity
    //   216: astore #17
    //   218: aload #17
    //   220: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   223: invokevirtual m_5776_ : ()Z
    //   226: ifne -> 250
    //   229: aload #17
    //   231: new net/minecraft/world/effect/MobEffectInstance
    //   234: dup
    //   235: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   238: ldc 2147483647
    //   240: iconst_3
    //   241: iconst_0
    //   242: iconst_0
    //   243: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   246: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   249: pop
    //   250: aload #7
    //   252: instanceof net/minecraft/world/entity/Mob
    //   255: ifeq -> 273
    //   258: aload #7
    //   260: checkcast net/minecraft/world/entity/Mob
    //   263: astore #16
    //   265: aload #16
    //   267: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   270: goto -> 274
    //   273: aconst_null
    //   274: instanceof net/minecraft/world/entity/LivingEntity
    //   277: ifeq -> 503
    //   280: aload #7
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'cnt_x'
    //   287: aload #7
    //   289: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   292: ldc 'cnt_x'
    //   294: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   297: dconst_1
    //   298: dadd
    //   299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   302: aload #7
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt_x'
    //   309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   312: ldc2_w 10.0
    //   315: dcmpl
    //   316: ifle -> 514
    //   319: aload #7
    //   321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'skill'
    //   326: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   329: dconst_0
    //   330: dcmpl
    //   331: ifne -> 514
    //   334: aload #7
    //   336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   339: ldc 'cnt_x'
    //   341: dconst_0
    //   342: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   345: aload #7
    //   347: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   350: aload #7
    //   352: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   355: dstore #12
    //   357: dconst_0
    //   358: dstore #8
    //   360: dconst_0
    //   361: dstore #14
    //   363: dconst_0
    //   364: dstore #10
    //   366: dload #8
    //   368: dconst_0
    //   369: dcmpl
    //   370: ifle -> 494
    //   373: aload #7
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'skill'
    //   380: dconst_1
    //   381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   384: aload #7
    //   386: instanceof net/minecraft/world/entity/LivingEntity
    //   389: ifeq -> 437
    //   392: aload #7
    //   394: checkcast net/minecraft/world/entity/LivingEntity
    //   397: astore #17
    //   399: aload #17
    //   401: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   404: invokevirtual m_5776_ : ()Z
    //   407: ifne -> 437
    //   410: aload #17
    //   412: new net/minecraft/world/effect/MobEffectInstance
    //   415: dup
    //   416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   419: invokevirtual get : ()Ljava/lang/Object;
    //   422: checkcast net/minecraft/world/effect/MobEffect
    //   425: ldc 2147483647
    //   427: iconst_0
    //   428: iconst_0
    //   429: iconst_0
    //   430: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   433: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   436: pop
    //   437: aload #7
    //   439: instanceof net/minecraft/world/entity/LivingEntity
    //   442: ifeq -> 491
    //   445: aload #7
    //   447: checkcast net/minecraft/world/entity/LivingEntity
    //   450: astore #17
    //   452: aload #17
    //   454: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   457: invokevirtual m_5776_ : ()Z
    //   460: ifne -> 491
    //   463: aload #17
    //   465: new net/minecraft/world/effect/MobEffectInstance
    //   468: dup
    //   469: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   472: invokevirtual get : ()Ljava/lang/Object;
    //   475: checkcast net/minecraft/world/effect/MobEffect
    //   478: dload #10
    //   480: d2i
    //   481: iconst_0
    //   482: iconst_0
    //   483: iconst_0
    //   484: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   487: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   490: pop
    //   491: goto -> 514
    //   494: aload_0
    //   495: aload #7
    //   497: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   500: goto -> 514
    //   503: aload #7
    //   505: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   508: ldc 'cnt_x'
    //   510: dconst_0
    //   511: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   514: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 26
    //   #22	-> 36
    //   #23	-> 49
    //   #24	-> 75
    //   #25	-> 103
    //   #26	-> 129
    //   #27	-> 155
    //   #29	-> 177
    //   #30	-> 203
    //   #31	-> 229
    //   #33	-> 250
    //   #34	-> 280
    //   #35	-> 302
    //   #36	-> 334
    //   #37	-> 345
    //   #38	-> 350
    //   #39	-> 357
    //   #40	-> 360
    //   #41	-> 363
    //   #42	-> 366
    //   #43	-> 373
    //   #44	-> 384
    //   #45	-> 410
    //   #46	-> 437
    //   #47	-> 463
    //   #49	-> 494
    //   #53	-> 503
    //   #56	-> 514
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   64	39	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   118	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   144	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   192	11	16	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   218	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   265	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   399	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   452	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	515	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	515	1	x	D
    //   0	515	3	y	D
    //   0	515	5	z	D
    //   0	515	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	506	8	rnd	D
    //   12	503	10	tick	D
    //   15	500	12	distance	D
    //   18	497	14	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIRokujushiMiyoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */