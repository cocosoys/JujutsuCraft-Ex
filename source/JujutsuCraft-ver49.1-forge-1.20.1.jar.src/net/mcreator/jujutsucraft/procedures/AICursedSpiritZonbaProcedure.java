package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpiritZonbaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aload #7
    //   14: invokevirtual m_6084_ : ()Z
    //   17: ifeq -> 491
    //   20: aload_0
    //   21: dload_1
    //   22: dload_3
    //   23: dload #5
    //   25: aload #7
    //   27: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   30: aload #7
    //   32: instanceof net/minecraft/world/entity/LivingEntity
    //   35: ifeq -> 56
    //   38: aload #7
    //   40: checkcast net/minecraft/world/entity/LivingEntity
    //   43: astore #12
    //   45: aload #12
    //   47: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   50: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   53: ifne -> 104
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 104
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #13
    //   71: aload #13
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 104
    //   82: aload #13
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: ldc 2147483647
    //   93: bipush #8
    //   95: iconst_0
    //   96: iconst_0
    //   97: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   100: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   103: pop
    //   104: aload #7
    //   106: instanceof net/minecraft/world/entity/LivingEntity
    //   109: ifeq -> 130
    //   112: aload #7
    //   114: checkcast net/minecraft/world/entity/LivingEntity
    //   117: astore #12
    //   119: aload #12
    //   121: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   124: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   127: ifne -> 177
    //   130: aload #7
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 177
    //   138: aload #7
    //   140: checkcast net/minecraft/world/entity/LivingEntity
    //   143: astore #13
    //   145: aload #13
    //   147: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   150: invokevirtual m_5776_ : ()Z
    //   153: ifne -> 177
    //   156: aload #13
    //   158: new net/minecraft/world/effect/MobEffectInstance
    //   161: dup
    //   162: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   165: ldc 2147483647
    //   167: iconst_2
    //   168: iconst_0
    //   169: iconst_0
    //   170: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   173: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   176: pop
    //   177: aload #7
    //   179: instanceof net/minecraft/world/entity/Mob
    //   182: ifeq -> 200
    //   185: aload #7
    //   187: checkcast net/minecraft/world/entity/Mob
    //   190: astore #12
    //   192: aload #12
    //   194: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   197: goto -> 201
    //   200: aconst_null
    //   201: instanceof net/minecraft/world/entity/LivingEntity
    //   204: ifeq -> 480
    //   207: aload #7
    //   209: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   212: dstore #10
    //   214: dload #10
    //   216: ldc2_w 16.0
    //   219: dcmpg
    //   220: ifge -> 271
    //   223: aload #7
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 271
    //   231: aload #7
    //   233: checkcast net/minecraft/world/entity/LivingEntity
    //   236: astore #13
    //   238: aload #13
    //   240: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   243: invokevirtual m_5776_ : ()Z
    //   246: ifne -> 271
    //   249: aload #13
    //   251: new net/minecraft/world/effect/MobEffectInstance
    //   254: dup
    //   255: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   258: bipush #9
    //   260: bipush #9
    //   262: iconst_0
    //   263: iconst_0
    //   264: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   267: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   270: pop
    //   271: aload #7
    //   273: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   276: ldc 'cnt_x'
    //   278: aload #7
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'cnt_x'
    //   285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   288: dconst_1
    //   289: dadd
    //   290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   293: aload #7
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'cnt_x'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: ldc2_w 10.0
    //   306: dcmpl
    //   307: ifle -> 491
    //   310: aload #7
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'skill'
    //   317: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   320: dconst_0
    //   321: dcmpl
    //   322: ifne -> 491
    //   325: aload #7
    //   327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   330: ldc 'cnt_x'
    //   332: dconst_0
    //   333: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   336: dload #10
    //   338: ldc2_w 32.0
    //   341: dcmpg
    //   342: ifge -> 491
    //   345: aload #7
    //   347: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   350: ifeq -> 491
    //   353: aload #7
    //   355: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   358: aload #7
    //   360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   363: ldc 'skill'
    //   365: ldc2_w 150.0
    //   368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   371: aload #7
    //   373: instanceof net/minecraft/world/entity/LivingEntity
    //   376: ifeq -> 424
    //   379: aload #7
    //   381: checkcast net/minecraft/world/entity/LivingEntity
    //   384: astore #13
    //   386: aload #13
    //   388: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   391: invokevirtual m_5776_ : ()Z
    //   394: ifne -> 424
    //   397: aload #13
    //   399: new net/minecraft/world/effect/MobEffectInstance
    //   402: dup
    //   403: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   406: invokevirtual get : ()Ljava/lang/Object;
    //   409: checkcast net/minecraft/world/effect/MobEffect
    //   412: ldc 2147483647
    //   414: iconst_0
    //   415: iconst_0
    //   416: iconst_0
    //   417: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   420: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   423: pop
    //   424: aload #7
    //   426: instanceof net/minecraft/world/entity/LivingEntity
    //   429: ifeq -> 477
    //   432: aload #7
    //   434: checkcast net/minecraft/world/entity/LivingEntity
    //   437: astore #13
    //   439: aload #13
    //   441: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   444: invokevirtual m_5776_ : ()Z
    //   447: ifne -> 477
    //   450: aload #13
    //   452: new net/minecraft/world/effect/MobEffectInstance
    //   455: dup
    //   456: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   459: invokevirtual get : ()Ljava/lang/Object;
    //   462: checkcast net/minecraft/world/effect/MobEffect
    //   465: bipush #50
    //   467: iconst_0
    //   468: iconst_0
    //   469: iconst_0
    //   470: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   473: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   476: pop
    //   477: goto -> 491
    //   480: aload #7
    //   482: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   485: ldc 'cnt_x'
    //   487: dconst_0
    //   488: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   491: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 20
    //   #20	-> 30
    //   #21	-> 56
    //   #22	-> 82
    //   #24	-> 104
    //   #25	-> 130
    //   #26	-> 156
    //   #28	-> 177
    //   #29	-> 207
    //   #30	-> 214
    //   #31	-> 223
    //   #32	-> 249
    //   #34	-> 271
    //   #35	-> 293
    //   #36	-> 325
    //   #37	-> 336
    //   #38	-> 345
    //   #39	-> 353
    //   #40	-> 358
    //   #41	-> 371
    //   #42	-> 397
    //   #43	-> 424
    //   #44	-> 450
    //   #49	-> 480
    //   #52	-> 491
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	11	12	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   71	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   119	11	12	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   145	32	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   192	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   238	33	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   386	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   439	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	492	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	492	1	x	D
    //   0	492	3	y	D
    //   0	492	5	z	D
    //   0	492	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	483	8	rnd	D
    //   12	480	10	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpiritZonbaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */