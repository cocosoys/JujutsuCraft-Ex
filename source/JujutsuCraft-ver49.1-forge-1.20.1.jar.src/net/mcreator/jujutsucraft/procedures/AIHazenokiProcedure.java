package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIHazenokiProcedure {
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
    //   23: ifeq -> 482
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
    //   49: astore #16
    //   51: aload #16
    //   53: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifne -> 110
    //   62: aload #7
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 110
    //   70: aload #7
    //   72: checkcast net/minecraft/world/entity/LivingEntity
    //   75: astore #17
    //   77: aload #17
    //   79: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   82: invokevirtual m_5776_ : ()Z
    //   85: ifne -> 110
    //   88: aload #17
    //   90: new net/minecraft/world/effect/MobEffectInstance
    //   93: dup
    //   94: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   97: ldc 2147483647
    //   99: bipush #11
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
    //   123: astore #16
    //   125: aload #16
    //   127: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   130: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   133: ifne -> 183
    //   136: aload #7
    //   138: instanceof net/minecraft/world/entity/LivingEntity
    //   141: ifeq -> 183
    //   144: aload #7
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #17
    //   151: aload #17
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_5776_ : ()Z
    //   159: ifne -> 183
    //   162: aload #17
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
    //   196: astore #16
    //   198: aload #16
    //   200: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   203: goto -> 207
    //   206: aconst_null
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 471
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
    //   249: ifle -> 482
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'skill'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_0
    //   263: dcmpl
    //   264: ifne -> 482
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: dconst_0
    //   275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   278: aload #7
    //   280: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   283: aload #7
    //   285: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   288: ifeq -> 462
    //   291: aload #7
    //   293: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   296: ldc2_w 4.0
    //   299: dcmpl
    //   300: ifle -> 462
    //   303: invokestatic random : ()D
    //   306: ldc2_w 0.8
    //   309: dcmpg
    //   310: ifge -> 326
    //   313: ldc2_w 5.0
    //   316: dstore #8
    //   318: ldc2_w 50.0
    //   321: dstore #10
    //   323: goto -> 336
    //   326: ldc2_w 10.0
    //   329: dstore #8
    //   331: ldc2_w 200.0
    //   334: dstore #10
    //   336: aload #7
    //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   341: ldc 'skill'
    //   343: ldc2_w 4500.0
    //   346: dload #8
    //   348: dadd
    //   349: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   352: aload #7
    //   354: instanceof net/minecraft/world/entity/LivingEntity
    //   357: ifeq -> 406
    //   360: aload #7
    //   362: checkcast net/minecraft/world/entity/LivingEntity
    //   365: astore #17
    //   367: aload #17
    //   369: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   372: invokevirtual m_5776_ : ()Z
    //   375: ifne -> 406
    //   378: aload #17
    //   380: new net/minecraft/world/effect/MobEffectInstance
    //   383: dup
    //   384: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   387: invokevirtual get : ()Ljava/lang/Object;
    //   390: checkcast net/minecraft/world/effect/MobEffect
    //   393: dload #10
    //   395: d2i
    //   396: iconst_0
    //   397: iconst_0
    //   398: iconst_0
    //   399: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   402: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   405: pop
    //   406: aload #7
    //   408: instanceof net/minecraft/world/entity/LivingEntity
    //   411: ifeq -> 459
    //   414: aload #7
    //   416: checkcast net/minecraft/world/entity/LivingEntity
    //   419: astore #17
    //   421: aload #17
    //   423: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   426: invokevirtual m_5776_ : ()Z
    //   429: ifne -> 459
    //   432: aload #17
    //   434: new net/minecraft/world/effect/MobEffectInstance
    //   437: dup
    //   438: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   441: invokevirtual get : ()Ljava/lang/Object;
    //   444: checkcast net/minecraft/world/effect/MobEffect
    //   447: ldc 2147483647
    //   449: iconst_0
    //   450: iconst_0
    //   451: iconst_0
    //   452: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   455: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   458: pop
    //   459: goto -> 482
    //   462: aload_0
    //   463: aload #7
    //   465: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   468: goto -> 482
    //   471: aload #7
    //   473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   476: ldc 'cnt_x'
    //   478: dconst_0
    //   479: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   482: return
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
    //   #23	-> 62
    //   #24	-> 88
    //   #26	-> 110
    //   #27	-> 136
    //   #28	-> 162
    //   #30	-> 183
    //   #31	-> 213
    //   #32	-> 235
    //   #33	-> 267
    //   #34	-> 278
    //   #35	-> 283
    //   #36	-> 303
    //   #37	-> 313
    //   #38	-> 318
    //   #40	-> 326
    //   #41	-> 331
    //   #43	-> 336
    //   #44	-> 352
    //   #45	-> 378
    //   #46	-> 406
    //   #47	-> 432
    //   #49	-> 462
    //   #53	-> 471
    //   #56	-> 482
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   367	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   421	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	483	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	483	1	x	D
    //   0	483	3	y	D
    //   0	483	5	z	D
    //   0	483	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	474	8	rnd	D
    //   12	471	10	tick	D
    //   15	468	12	distance	D
    //   18	465	14	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIHazenokiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */