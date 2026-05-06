package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIZeninNobuakiProcedure {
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
    //   23: ifeq -> 303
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
    //   99: bipush #8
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
    //   173: iconst_2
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
    //   210: ifeq -> 292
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
    //   249: ifle -> 303
    //   252: aload #7
    //   254: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   257: ldc 'skill'
    //   259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   262: dconst_0
    //   263: dcmpl
    //   264: ifne -> 303
    //   267: aload #7
    //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   272: ldc 'cnt_x'
    //   274: dconst_0
    //   275: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   278: aload_0
    //   279: aload #7
    //   281: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   284: aload #7
    //   286: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   289: goto -> 303
    //   292: aload #7
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'cnt_x'
    //   299: dconst_0
    //   300: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   303: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 5
    //   #14	-> 6
    //   #15	-> 9
    //   #16	-> 12
    //   #17	-> 15
    //   #18	-> 18
    //   #19	-> 26
    //   #20	-> 36
    //   #21	-> 62
    //   #22	-> 88
    //   #24	-> 110
    //   #25	-> 136
    //   #26	-> 162
    //   #28	-> 183
    //   #29	-> 213
    //   #30	-> 235
    //   #31	-> 267
    //   #32	-> 278
    //   #33	-> 284
    //   #36	-> 292
    //   #39	-> 303
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	11	16	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   77	33	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   125	11	16	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   151	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   198	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	304	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	304	1	x	D
    //   0	304	3	y	D
    //   0	304	5	z	D
    //   0	304	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	295	8	rnd	D
    //   12	292	10	distance	D
    //   15	289	12	level	D
    //   18	286	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIZeninNobuakiProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */