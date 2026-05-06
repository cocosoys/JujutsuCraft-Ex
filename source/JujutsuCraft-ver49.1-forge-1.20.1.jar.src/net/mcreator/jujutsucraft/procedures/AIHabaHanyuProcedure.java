package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHabaHanyuProcedure {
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
    //   23: ifeq -> 529
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   41: ifeq -> 50
    //   44: aload_0
    //   45: aload #7
    //   47: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   50: aload #7
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 76
    //   58: aload #7
    //   60: checkcast net/minecraft/world/entity/LivingEntity
    //   63: astore #16
    //   65: aload #16
    //   67: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   70: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   73: ifne -> 123
    //   76: aload #7
    //   78: instanceof net/minecraft/world/entity/LivingEntity
    //   81: ifeq -> 123
    //   84: aload #7
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #17
    //   91: aload #17
    //   93: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   96: invokevirtual m_5776_ : ()Z
    //   99: ifne -> 123
    //   102: aload #17
    //   104: new net/minecraft/world/effect/MobEffectInstance
    //   107: dup
    //   108: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   111: ldc 2147483647
    //   113: iconst_2
    //   114: iconst_0
    //   115: iconst_0
    //   116: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   119: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   122: pop
    //   123: aload #7
    //   125: instanceof net/minecraft/world/entity/LivingEntity
    //   128: ifeq -> 149
    //   131: aload #7
    //   133: checkcast net/minecraft/world/entity/LivingEntity
    //   136: astore #16
    //   138: aload #16
    //   140: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   143: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   146: ifne -> 196
    //   149: aload #7
    //   151: instanceof net/minecraft/world/entity/LivingEntity
    //   154: ifeq -> 196
    //   157: aload #7
    //   159: checkcast net/minecraft/world/entity/LivingEntity
    //   162: astore #17
    //   164: aload #17
    //   166: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   169: invokevirtual m_5776_ : ()Z
    //   172: ifne -> 196
    //   175: aload #17
    //   177: new net/minecraft/world/effect/MobEffectInstance
    //   180: dup
    //   181: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   184: ldc 2147483647
    //   186: iconst_1
    //   187: iconst_0
    //   188: iconst_0
    //   189: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   192: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   195: pop
    //   196: aload #7
    //   198: instanceof net/minecraft/world/entity/Mob
    //   201: ifeq -> 219
    //   204: aload #7
    //   206: checkcast net/minecraft/world/entity/Mob
    //   209: astore #16
    //   211: aload #16
    //   213: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   216: goto -> 220
    //   219: aconst_null
    //   220: instanceof net/minecraft/world/entity/LivingEntity
    //   223: ifeq -> 518
    //   226: aload #7
    //   228: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   231: ldc 'cnt_x'
    //   233: aload #7
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'cnt_x'
    //   240: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   243: dconst_1
    //   244: dadd
    //   245: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   248: aload #7
    //   250: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   253: ldc 'cnt_x'
    //   255: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   258: ldc2_w 10.0
    //   261: dcmpl
    //   262: ifle -> 529
    //   265: aload #7
    //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   270: ldc 'skill'
    //   272: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   275: dconst_0
    //   276: dcmpl
    //   277: ifne -> 529
    //   280: aload #7
    //   282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   285: ldc 'cnt_x'
    //   287: dconst_0
    //   288: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   291: aload #7
    //   293: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   296: aload #7
    //   298: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   301: dstore #10
    //   303: dconst_0
    //   304: dstore #8
    //   306: dconst_0
    //   307: dstore #12
    //   309: dconst_0
    //   310: dstore #14
    //   312: dload #8
    //   314: dconst_0
    //   315: dcmpl
    //   316: ifle -> 509
    //   319: aload #7
    //   321: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   324: ldc 'skill'
    //   326: ldc2_w 3800.0
    //   329: dload #8
    //   331: dadd
    //   332: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   335: dload #12
    //   337: dconst_0
    //   338: dcmpl
    //   339: ifle -> 399
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 396
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #17
    //   357: aload #17
    //   359: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   362: invokevirtual m_5776_ : ()Z
    //   365: ifne -> 396
    //   368: aload #17
    //   370: new net/minecraft/world/effect/MobEffectInstance
    //   373: dup
    //   374: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   377: invokevirtual get : ()Ljava/lang/Object;
    //   380: checkcast net/minecraft/world/effect/MobEffect
    //   383: dload #14
    //   385: d2i
    //   386: iconst_0
    //   387: iconst_0
    //   388: iconst_0
    //   389: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   392: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   395: pop
    //   396: goto -> 453
    //   399: aload #7
    //   401: instanceof net/minecraft/world/entity/LivingEntity
    //   404: ifeq -> 453
    //   407: aload #7
    //   409: checkcast net/minecraft/world/entity/LivingEntity
    //   412: astore #17
    //   414: aload #17
    //   416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   419: invokevirtual m_5776_ : ()Z
    //   422: ifne -> 453
    //   425: aload #17
    //   427: new net/minecraft/world/effect/MobEffectInstance
    //   430: dup
    //   431: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   434: invokevirtual get : ()Ljava/lang/Object;
    //   437: checkcast net/minecraft/world/effect/MobEffect
    //   440: dload #14
    //   442: d2i
    //   443: iconst_0
    //   444: iconst_0
    //   445: iconst_0
    //   446: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   449: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   452: pop
    //   453: aload #7
    //   455: instanceof net/minecraft/world/entity/LivingEntity
    //   458: ifeq -> 506
    //   461: aload #7
    //   463: checkcast net/minecraft/world/entity/LivingEntity
    //   466: astore #17
    //   468: aload #17
    //   470: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   473: invokevirtual m_5776_ : ()Z
    //   476: ifne -> 506
    //   479: aload #17
    //   481: new net/minecraft/world/effect/MobEffectInstance
    //   484: dup
    //   485: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   488: invokevirtual get : ()Ljava/lang/Object;
    //   491: checkcast net/minecraft/world/effect/MobEffect
    //   494: ldc 2147483647
    //   496: iconst_0
    //   497: iconst_0
    //   498: iconst_0
    //   499: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   502: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   505: pop
    //   506: goto -> 529
    //   509: aload_0
    //   510: aload #7
    //   512: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   515: goto -> 529
    //   518: aload #7
    //   520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   523: ldc 'cnt_x'
    //   525: dconst_0
    //   526: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   529: return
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
    //   #23	-> 44
    //   #25	-> 50
    //   #26	-> 76
    //   #27	-> 102
    //   #29	-> 123
    //   #30	-> 149
    //   #31	-> 175
    //   #33	-> 196
    //   #34	-> 226
    //   #35	-> 248
    //   #36	-> 280
    //   #37	-> 291
    //   #38	-> 296
    //   #39	-> 303
    //   #40	-> 306
    //   #41	-> 309
    //   #42	-> 312
    //   #43	-> 319
    //   #44	-> 335
    //   #45	-> 342
    //   #46	-> 368
    //   #48	-> 399
    //   #49	-> 425
    //   #51	-> 453
    //   #52	-> 479
    //   #54	-> 509
    //   #58	-> 518
    //   #61	-> 529
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   91	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   138	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   164	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   211	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   357	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   414	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   468	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	530	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	530	1	x	D
    //   0	530	3	y	D
    //   0	530	5	z	D
    //   0	530	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	521	8	rnd	D
    //   12	518	10	distance	D
    //   15	515	12	level	D
    //   18	512	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHabaHanyuProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */