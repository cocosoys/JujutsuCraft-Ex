package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIDhruvrakdawalaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: aconst_null
    //   13: astore #12
    //   15: aconst_null
    //   16: astore #13
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 524
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/LivingEntity
    //   41: ifeq -> 62
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/LivingEntity
    //   49: astore #14
    //   51: aload #14
    //   53: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifne -> 110
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 110
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #15
    //   77: aload #15
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 110
    //   88: aload #15
    //   90: new net/minecraft/world/effect/MobEffectInstance
    //   93: dup
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: ldc 2147483647
    //   99: bipush #14
    //   101: iconst_0
    //   102: iconst_0
    //   103: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   106: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   109: pop
    //   110: aload #7
    //   112: instanceof net/minecraft/world/entity/LivingEntity
    //   115: ifeq -> 136
    //   118: aload #7
    //   120: checkcast net/minecraft/world/entity/LivingEntity
    //   123: astore #14
    //   125: aload #14
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifne -> 183
    //   136: aload #7
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 183
    //   144: aload #7
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #15
    //   151: aload #15
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 183
    //   162: aload #15
    //   164: new net/minecraft/world/effect/MobEffectInstance
    //   167: dup
    //   168: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   171: ldc 2147483647
    //   173: iconst_3
    //   174: iconst_0
    //   175: iconst_0
    //   176: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   179: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   182: pop
    //   183: aload #7
    //   185: instanceof net/minecraft/world/entity/Mob
    //   188: ifeq -> 206
    //   191: aload #7
    //   193: checkcast net/minecraft/world/entity/Mob
    //   196: astore #14
    //   198: aload #14
    //   200: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   203: goto -> 207
    //   206: aconst_null
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 513
    //   213: aload #7
    //   215: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   218: ldc 'cnt_x'
    //   220: aload #7
    //   222: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   225: ldc 'cnt_x'
    //   227: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   230: dconst_1
    //   231: dadd
    //   232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   235: aload #7
    //   237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   240: ldc 'cnt_x'
    //   242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   245: ldc2_w 10.0
    //   248: dcmpl
    //   249: ifle -> 524
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'skill'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_0
    //   263: dcmpl
    //   264: ifne -> 524
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: dconst_0
    //   275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   278: aload #7
    //   280: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   283: aload_0
    //   284: aload #7
    //   286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   289: ldc 'SHIKIGAMI_DHRUV2_1'
    //   291: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   294: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   297: astore #12
    //   299: aload_0
    //   300: aload #7
    //   302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   305: ldc 'SHIKIGAMI_DHRUV1'
    //   307: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   310: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   313: astore #13
    //   315: aload #7
    //   317: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   320: ifeq -> 524
    //   323: aload #7
    //   325: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   328: ldc2_w 8.0
    //   331: dcmpg
    //   332: ifge -> 343
    //   335: aload #13
    //   337: instanceof net/mcreator/jujutsucraft/entity/ShikigamiHeterocephalusGlaberEntity
    //   340: ifeq -> 351
    //   343: aload #12
    //   345: instanceof net/mcreator/jujutsucraft/entity/ShikigamiPterosaurEntity
    //   348: ifne -> 364
    //   351: ldc2_w 3706.0
    //   354: dstore #8
    //   356: ldc2_w 150.0
    //   359: dstore #10
    //   361: goto -> 382
    //   364: aload #13
    //   366: instanceof net/mcreator/jujutsucraft/entity/ShikigamiHeterocephalusGlaberEntity
    //   369: ifne -> 382
    //   372: ldc2_w 3705.0
    //   375: dstore #8
    //   377: ldc2_w 250.0
    //   380: dstore #10
    //   382: dload #8
    //   384: ldc2_w 8.0
    //   387: dcmpl
    //   388: ifle -> 524
    //   391: aload #7
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'skill'
    //   398: dload #8
    //   400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   403: aload #7
    //   405: instanceof net/minecraft/world/entity/LivingEntity
    //   408: ifeq -> 457
    //   411: aload #7
    //   413: checkcast net/minecraft/world/entity/LivingEntity
    //   416: astore #15
    //   418: aload #15
    //   420: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   423: invokevirtual m_5776_ : ()Z
    //   426: ifne -> 457
    //   429: aload #15
    //   431: new net/minecraft/world/effect/MobEffectInstance
    //   434: dup
    //   435: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   438: invokevirtual get : ()Ljava/lang/Object;
    //   441: checkcast net/minecraft/world/effect/MobEffect
    //   444: dload #10
    //   446: d2i
    //   447: iconst_0
    //   448: iconst_0
    //   449: iconst_0
    //   450: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   453: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   456: pop
    //   457: aload #7
    //   459: instanceof net/minecraft/world/entity/LivingEntity
    //   462: ifeq -> 510
    //   465: aload #7
    //   467: checkcast net/minecraft/world/entity/LivingEntity
    //   470: astore #15
    //   472: aload #15
    //   474: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   477: invokevirtual m_5776_ : ()Z
    //   480: ifne -> 510
    //   483: aload #15
    //   485: new net/minecraft/world/effect/MobEffectInstance
    //   488: dup
    //   489: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   492: invokevirtual get : ()Ljava/lang/Object;
    //   495: checkcast net/minecraft/world/effect/MobEffect
    //   498: ldc 2147483647
    //   500: iconst_0
    //   501: iconst_0
    //   502: iconst_0
    //   503: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   506: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   509: pop
    //   510: goto -> 524
    //   513: aload #7
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'cnt_x'
    //   520: dconst_0
    //   521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   524: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #16	-> 0
    //   #17	-> 5
    //   #18	-> 6
    //   #19	-> 9
    //   #20	-> 12
    //   #21	-> 15
    //   #22	-> 18
    //   #23	-> 26
    //   #24	-> 36
    //   #25	-> 62
    //   #26	-> 88
    //   #28	-> 110
    //   #29	-> 136
    //   #30	-> 162
    //   #32	-> 183
    //   #33	-> 213
    //   #34	-> 235
    //   #35	-> 267
    //   #36	-> 278
    //   #37	-> 283
    //   #38	-> 299
    //   #39	-> 315
    //   #40	-> 323
    //   #41	-> 351
    //   #42	-> 356
    //   #43	-> 364
    //   #44	-> 372
    //   #45	-> 377
    //   #47	-> 382
    //   #48	-> 391
    //   #49	-> 403
    //   #50	-> 429
    //   #51	-> 457
    //   #52	-> 483
    //   #57	-> 513
    //   #60	-> 524
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	14	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	14	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   418	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   472	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	525	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	525	1	x	D
    //   0	525	3	y	D
    //   0	525	5	z	D
    //   0	525	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	516	8	rnd	D
    //   12	513	10	tick	D
    //   15	510	12	entity_a	Lnet/minecraft/world/entity/Entity;
    //   18	507	13	entity_b	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIDhruvrakdawalaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */