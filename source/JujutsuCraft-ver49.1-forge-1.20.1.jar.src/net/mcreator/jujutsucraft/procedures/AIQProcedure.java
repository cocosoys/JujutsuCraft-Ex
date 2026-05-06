package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIQProcedure {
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
    //   17: ifeq -> 490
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
    //   53: ifne -> 116
    //   56: aload #7
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 116
    //   64: aload #7
    //   66: checkcast net/minecraft/world/entity/LivingEntity
    //   69: astore #13
    //   71: aload #13
    //   73: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   76: invokevirtual m_5776_ : ()Z
    //   79: ifne -> 116
    //   82: aload #13
    //   84: new net/minecraft/world/effect/MobEffectInstance
    //   87: dup
    //   88: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   91: ldc 2147483647
    //   93: aload #7
    //   95: instanceof net/mcreator/jujutsucraft/entity/BayerEntity
    //   98: ifeq -> 106
    //   101: bipush #8
    //   103: goto -> 107
    //   106: iconst_4
    //   107: iconst_0
    //   108: iconst_0
    //   109: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   112: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   115: pop
    //   116: aload #7
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 142
    //   124: aload #7
    //   126: checkcast net/minecraft/world/entity/LivingEntity
    //   129: astore #12
    //   131: aload #12
    //   133: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   136: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   139: ifne -> 201
    //   142: aload #7
    //   144: instanceof net/minecraft/world/entity/LivingEntity
    //   147: ifeq -> 201
    //   150: aload #7
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #13
    //   157: aload #13
    //   159: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   162: invokevirtual m_5776_ : ()Z
    //   165: ifne -> 201
    //   168: aload #13
    //   170: new net/minecraft/world/effect/MobEffectInstance
    //   173: dup
    //   174: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   177: ldc 2147483647
    //   179: aload #7
    //   181: instanceof net/mcreator/jujutsucraft/entity/BayerEntity
    //   184: ifeq -> 191
    //   187: iconst_2
    //   188: goto -> 192
    //   191: iconst_1
    //   192: iconst_0
    //   193: iconst_0
    //   194: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   197: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   200: pop
    //   201: aload #7
    //   203: instanceof net/minecraft/world/entity/Mob
    //   206: ifeq -> 224
    //   209: aload #7
    //   211: checkcast net/minecraft/world/entity/Mob
    //   214: astore #12
    //   216: aload #12
    //   218: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   221: goto -> 225
    //   224: aconst_null
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 479
    //   231: aload #7
    //   233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   236: ldc 'cnt_x'
    //   238: aload #7
    //   240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   243: ldc 'cnt_x'
    //   245: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   248: dconst_1
    //   249: dadd
    //   250: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   253: aload #7
    //   255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   258: ldc 'cnt_x'
    //   260: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   263: ldc2_w 10.0
    //   266: dcmpl
    //   267: ifle -> 490
    //   270: aload #7
    //   272: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   275: ldc 'skill'
    //   277: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   280: dconst_0
    //   281: dcmpl
    //   282: ifne -> 490
    //   285: aload #7
    //   287: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   290: ldc 'cnt_x'
    //   292: dconst_0
    //   293: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   296: aload #7
    //   298: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   301: aload #7
    //   303: instanceof net/mcreator/jujutsucraft/entity/BayerEntity
    //   306: ifeq -> 470
    //   309: aload #7
    //   311: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   314: ifne -> 461
    //   317: aload #7
    //   319: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   322: ldc2_w 32.0
    //   325: dcmpg
    //   326: ifge -> 461
    //   329: ldc2_w 4430.0
    //   332: dstore #8
    //   334: ldc2_w 50.0
    //   337: dstore #10
    //   339: aload #7
    //   341: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   344: ldc 'skill'
    //   346: dload #8
    //   348: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   351: aload #7
    //   353: instanceof net/minecraft/world/entity/LivingEntity
    //   356: ifeq -> 405
    //   359: aload #7
    //   361: checkcast net/minecraft/world/entity/LivingEntity
    //   364: astore #13
    //   366: aload #13
    //   368: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   371: invokevirtual m_5776_ : ()Z
    //   374: ifne -> 405
    //   377: aload #13
    //   379: new net/minecraft/world/effect/MobEffectInstance
    //   382: dup
    //   383: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   386: invokevirtual get : ()Ljava/lang/Object;
    //   389: checkcast net/minecraft/world/effect/MobEffect
    //   392: dload #10
    //   394: d2i
    //   395: iconst_0
    //   396: iconst_0
    //   397: iconst_0
    //   398: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   401: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   404: pop
    //   405: aload #7
    //   407: instanceof net/minecraft/world/entity/LivingEntity
    //   410: ifeq -> 458
    //   413: aload #7
    //   415: checkcast net/minecraft/world/entity/LivingEntity
    //   418: astore #13
    //   420: aload #13
    //   422: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   425: invokevirtual m_5776_ : ()Z
    //   428: ifne -> 458
    //   431: aload #13
    //   433: new net/minecraft/world/effect/MobEffectInstance
    //   436: dup
    //   437: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   440: invokevirtual get : ()Ljava/lang/Object;
    //   443: checkcast net/minecraft/world/effect/MobEffect
    //   446: ldc 2147483647
    //   448: iconst_0
    //   449: iconst_0
    //   450: iconst_0
    //   451: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   454: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   457: pop
    //   458: goto -> 490
    //   461: aload_0
    //   462: aload #7
    //   464: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   467: goto -> 490
    //   470: aload_0
    //   471: aload #7
    //   473: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   476: goto -> 490
    //   479: aload #7
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'cnt_x'
    //   486: dconst_0
    //   487: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   490: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #15	-> 0
    //   #16	-> 5
    //   #17	-> 6
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 20
    //   #21	-> 30
    //   #22	-> 56
    //   #23	-> 82
    //   #25	-> 116
    //   #26	-> 142
    //   #27	-> 168
    //   #29	-> 201
    //   #30	-> 231
    //   #31	-> 253
    //   #32	-> 285
    //   #33	-> 296
    //   #34	-> 301
    //   #35	-> 309
    //   #36	-> 329
    //   #37	-> 334
    //   #38	-> 339
    //   #39	-> 351
    //   #40	-> 377
    //   #41	-> 405
    //   #42	-> 431
    //   #44	-> 461
    //   #47	-> 470
    //   #51	-> 479
    //   #54	-> 490
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   45	11	12	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   71	45	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   131	11	12	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   157	44	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   216	8	12	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   366	39	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   420	38	13	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	491	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	491	1	x	D
    //   0	491	3	y	D
    //   0	491	5	z	D
    //   0	491	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	482	8	rnd	D
    //   12	479	10	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIQProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */