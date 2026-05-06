package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIMergedBeastAgitoProcedure {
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
    //   32: ifeq -> 384
    //   35: aload_0
    //   36: dload_1
    //   37: dload_3
    //   38: dload #5
    //   40: aload #7
    //   42: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   45: aload_0
    //   46: aload #7
    //   48: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   51: ldc2_w 15
    //   54: aload #7
    //   56: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   59: ldc 'Strength'
    //   61: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   64: ldc2_w 0.25
    //   67: dmul
    //   68: invokestatic round : (D)J
    //   71: ladd
    //   72: l2d
    //   73: dstore #13
    //   75: dload #13
    //   77: ldc2_w 4.0
    //   80: ddiv
    //   81: invokestatic floor : (D)D
    //   84: ldc2_w 3.0
    //   87: invokestatic min : (DD)D
    //   90: dstore #11
    //   92: aload #7
    //   94: instanceof net/minecraft/world/entity/LivingEntity
    //   97: ifeq -> 118
    //   100: aload #7
    //   102: checkcast net/minecraft/world/entity/LivingEntity
    //   105: astore #21
    //   107: aload #21
    //   109: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   112: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   115: ifne -> 167
    //   118: aload #7
    //   120: instanceof net/minecraft/world/entity/LivingEntity
    //   123: ifeq -> 167
    //   126: aload #7
    //   128: checkcast net/minecraft/world/entity/LivingEntity
    //   131: astore #22
    //   133: aload #22
    //   135: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   138: invokevirtual m_5776_ : ()Z
    //   141: ifne -> 167
    //   144: aload #22
    //   146: new net/minecraft/world/effect/MobEffectInstance
    //   149: dup
    //   150: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   153: ldc 2147483647
    //   155: dload #13
    //   157: d2i
    //   158: iconst_0
    //   159: iconst_0
    //   160: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   163: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   166: pop
    //   167: aload #7
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 207
    //   175: aload #7
    //   177: checkcast net/minecraft/world/entity/LivingEntity
    //   180: astore #21
    //   182: aload #21
    //   184: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   187: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   190: ifeq -> 207
    //   193: aload #21
    //   195: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   198: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   201: invokevirtual m_19564_ : ()I
    //   204: goto -> 208
    //   207: iconst_0
    //   208: i2d
    //   209: dload #11
    //   211: dcmpg
    //   212: ifge -> 264
    //   215: aload #7
    //   217: instanceof net/minecraft/world/entity/LivingEntity
    //   220: ifeq -> 264
    //   223: aload #7
    //   225: checkcast net/minecraft/world/entity/LivingEntity
    //   228: astore #22
    //   230: aload #22
    //   232: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   235: invokevirtual m_5776_ : ()Z
    //   238: ifne -> 264
    //   241: aload #22
    //   243: new net/minecraft/world/effect/MobEffectInstance
    //   246: dup
    //   247: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   250: ldc 2147483647
    //   252: dload #11
    //   254: d2i
    //   255: iconst_0
    //   256: iconst_0
    //   257: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   260: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   263: pop
    //   264: aload #7
    //   266: instanceof net/minecraft/world/entity/Mob
    //   269: ifeq -> 287
    //   272: aload #7
    //   274: checkcast net/minecraft/world/entity/Mob
    //   277: astore #21
    //   279: aload #21
    //   281: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   284: goto -> 288
    //   287: aconst_null
    //   288: instanceof net/minecraft/world/entity/LivingEntity
    //   291: ifeq -> 373
    //   294: aload #7
    //   296: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   299: ldc 'cnt_x'
    //   301: aload #7
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'cnt_x'
    //   308: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   311: dconst_1
    //   312: dadd
    //   313: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   316: aload #7
    //   318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   321: ldc 'cnt_x'
    //   323: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   326: ldc2_w 10.0
    //   329: dcmpl
    //   330: ifle -> 384
    //   333: aload #7
    //   335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   338: ldc 'skill'
    //   340: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   343: dconst_0
    //   344: dcmpl
    //   345: ifne -> 384
    //   348: aload #7
    //   350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   353: ldc 'cnt_x'
    //   355: dconst_0
    //   356: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   359: aload #7
    //   361: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   364: aload_0
    //   365: aload #7
    //   367: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   370: goto -> 384
    //   373: aload #7
    //   375: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   378: ldc 'cnt_x'
    //   380: dconst_0
    //   381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   384: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 9
    //   #16	-> 12
    //   #17	-> 15
    //   #18	-> 18
    //   #19	-> 21
    //   #20	-> 24
    //   #21	-> 27
    //   #22	-> 35
    //   #23	-> 45
    //   #24	-> 51
    //   #25	-> 75
    //   #26	-> 92
    //   #27	-> 118
    //   #28	-> 144
    //   #30	-> 167
    //   #31	-> 215
    //   #32	-> 241
    //   #34	-> 264
    //   #35	-> 294
    //   #36	-> 316
    //   #37	-> 348
    //   #38	-> 359
    //   #39	-> 364
    //   #42	-> 373
    //   #45	-> 384
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   107	11	21	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   133	34	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   182	25	21	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   230	34	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   279	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	385	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	385	1	x	D
    //   0	385	3	y	D
    //   0	385	5	z	D
    //   0	385	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	376	8	StrongEnemy	Z
    //   12	373	9	rnd	D
    //   15	370	11	NUM2	D
    //   18	367	13	NUM1	D
    //   21	364	15	tick	D
    //   24	361	17	setItem	D
    //   27	358	19	level	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIMergedBeastAgitoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */