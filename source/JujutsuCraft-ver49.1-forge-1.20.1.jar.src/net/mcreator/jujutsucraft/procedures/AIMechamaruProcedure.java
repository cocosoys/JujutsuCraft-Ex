package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMechamaruProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: dconst_0
    //   10: dstore #9
    //   12: dconst_0
    //   13: dstore #11
    //   15: dconst_0
    //   16: dstore #13
    //   18: dconst_0
    //   19: dstore #15
    //   21: dconst_0
    //   22: dstore #17
    //   24: dconst_0
    //   25: dstore #19
    //   27: aload #7
    //   29: invokevirtual m_6084_ : ()Z
    //   32: ifeq -> 447
    //   35: aload_0
    //   36: dload_1
    //   37: dload_3
    //   38: dload #5
    //   40: aload #7
    //   42: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   45: aload #7
    //   47: instanceof net/minecraft/world/entity/LivingEntity
    //   50: ifeq -> 71
    //   53: aload #7
    //   55: checkcast net/minecraft/world/entity/LivingEntity
    //   58: astore #21
    //   60: aload #21
    //   62: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   65: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   68: ifne -> 119
    //   71: aload #7
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifeq -> 119
    //   79: aload #7
    //   81: checkcast net/minecraft/world/entity/LivingEntity
    //   84: astore #22
    //   86: aload #22
    //   88: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   91: invokevirtual m_5776_ : ()Z
    //   94: ifne -> 119
    //   97: aload #22
    //   99: new net/minecraft/world/effect/MobEffectInstance
    //   102: dup
    //   103: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   106: ldc 2147483647
    //   108: bipush #8
    //   110: iconst_0
    //   111: iconst_0
    //   112: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   115: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   118: pop
    //   119: aload #7
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 145
    //   127: aload #7
    //   129: checkcast net/minecraft/world/entity/LivingEntity
    //   132: astore #21
    //   134: aload #21
    //   136: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   139: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   142: ifne -> 192
    //   145: aload #7
    //   147: instanceof net/minecraft/world/entity/LivingEntity
    //   150: ifeq -> 192
    //   153: aload #7
    //   155: checkcast net/minecraft/world/entity/LivingEntity
    //   158: astore #22
    //   160: aload #22
    //   162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   165: invokevirtual m_5776_ : ()Z
    //   168: ifne -> 192
    //   171: aload #22
    //   173: new net/minecraft/world/effect/MobEffectInstance
    //   176: dup
    //   177: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   180: ldc 2147483647
    //   182: iconst_2
    //   183: iconst_0
    //   184: iconst_0
    //   185: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   188: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   191: pop
    //   192: aload #7
    //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   197: ldc 'skill'
    //   199: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   202: dconst_1
    //   203: dcmpl
    //   204: ifne -> 220
    //   207: aload_0
    //   208: dload_1
    //   209: dload_3
    //   210: dload #5
    //   212: aload #7
    //   214: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   217: goto -> 447
    //   220: aload #7
    //   222: instanceof net/minecraft/world/entity/Mob
    //   225: ifeq -> 243
    //   228: aload #7
    //   230: checkcast net/minecraft/world/entity/Mob
    //   233: astore #21
    //   235: aload #21
    //   237: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   240: goto -> 244
    //   243: aconst_null
    //   244: instanceof net/minecraft/world/entity/LivingEntity
    //   247: ifeq -> 436
    //   250: aload #7
    //   252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   255: ldc 'cnt_x'
    //   257: aload #7
    //   259: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   262: ldc 'cnt_x'
    //   264: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   267: dconst_1
    //   268: dadd
    //   269: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   272: aload #7
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'cnt_x'
    //   279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   282: ldc2_w 10.0
    //   285: dcmpl
    //   286: ifle -> 447
    //   289: aload #7
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'skill'
    //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   299: dconst_0
    //   300: dcmpl
    //   301: ifne -> 447
    //   304: aload #7
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'cnt_x'
    //   311: dconst_0
    //   312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   315: aload #7
    //   317: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   320: aload #7
    //   322: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   325: dstore #13
    //   327: aload #7
    //   329: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   332: ifeq -> 427
    //   335: dload #13
    //   337: ldc2_w 5.0
    //   340: dcmpl
    //   341: ifle -> 427
    //   344: invokestatic random : ()D
    //   347: ldc2_w 0.2
    //   350: dcmpg
    //   351: ifge -> 427
    //   354: ldc2_w 75.0
    //   357: dstore #11
    //   359: aload #7
    //   361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   364: ldc 'skill'
    //   366: dconst_1
    //   367: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   370: aload #7
    //   372: instanceof net/minecraft/world/entity/LivingEntity
    //   375: ifeq -> 424
    //   378: aload #7
    //   380: checkcast net/minecraft/world/entity/LivingEntity
    //   383: astore #22
    //   385: aload #22
    //   387: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   390: invokevirtual m_5776_ : ()Z
    //   393: ifne -> 424
    //   396: aload #22
    //   398: new net/minecraft/world/effect/MobEffectInstance
    //   401: dup
    //   402: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   405: invokevirtual get : ()Ljava/lang/Object;
    //   408: checkcast net/minecraft/world/effect/MobEffect
    //   411: dload #11
    //   413: d2i
    //   414: iconst_0
    //   415: iconst_0
    //   416: iconst_0
    //   417: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   420: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   423: pop
    //   424: goto -> 447
    //   427: aload_0
    //   428: aload #7
    //   430: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   433: goto -> 447
    //   436: aload #7
    //   438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   441: ldc 'cnt_x'
    //   443: dconst_0
    //   444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   447: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 5
    //   #16	-> 6
    //   #17	-> 9
    //   #18	-> 12
    //   #19	-> 15
    //   #20	-> 18
    //   #21	-> 21
    //   #22	-> 24
    //   #23	-> 27
    //   #24	-> 35
    //   #25	-> 45
    //   #26	-> 71
    //   #27	-> 97
    //   #29	-> 119
    //   #30	-> 145
    //   #31	-> 171
    //   #33	-> 192
    //   #34	-> 207
    //   #36	-> 220
    //   #37	-> 250
    //   #38	-> 272
    //   #39	-> 304
    //   #40	-> 315
    //   #41	-> 320
    //   #42	-> 327
    //   #43	-> 354
    //   #44	-> 359
    //   #45	-> 370
    //   #46	-> 396
    //   #48	-> 427
    //   #52	-> 436
    //   #56	-> 447
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   60	11	21	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   86	33	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   134	11	21	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   160	32	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   235	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   385	39	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	448	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	448	1	x	D
    //   0	448	3	y	D
    //   0	448	5	z	D
    //   0	448	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	439	8	domain	Z
    //   12	436	9	rnd	D
    //   15	433	11	tick	D
    //   18	430	13	distance	D
    //   21	427	15	lv	D
    //   24	424	17	level	D
    //   27	421	19	setItem	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMechamaruProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */