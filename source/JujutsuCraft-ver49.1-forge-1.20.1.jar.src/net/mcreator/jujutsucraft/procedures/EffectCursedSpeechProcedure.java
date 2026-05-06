package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EffectCursedSpeechProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity entityiterator) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: aload_1
    //   15: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   18: ldc 'effect'
    //   20: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   23: dstore_3
    //   24: dload_3
    //   25: ldc2_w 305.0
    //   28: dcmpl
    //   29: ifne -> 46
    //   32: aload_0
    //   33: aload_1
    //   34: aload_2
    //   35: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   38: ldc2_w 1.5
    //   41: dstore #5
    //   43: goto -> 138
    //   46: dload_3
    //   47: ldc2_w 306.0
    //   50: dcmpl
    //   51: ifne -> 68
    //   54: aload_0
    //   55: aload_1
    //   56: aload_2
    //   57: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   60: ldc2_w 1.2
    //   63: dstore #5
    //   65: goto -> 138
    //   68: dload_3
    //   69: ldc2_w 307.0
    //   72: dcmpl
    //   73: ifne -> 90
    //   76: aload_0
    //   77: aload_1
    //   78: aload_2
    //   79: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   82: ldc2_w 2.0
    //   85: dstore #5
    //   87: goto -> 138
    //   90: dload_3
    //   91: ldc2_w 308.0
    //   94: dcmpl
    //   95: ifne -> 109
    //   98: aload_1
    //   99: aload_2
    //   100: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   103: dconst_1
    //   104: dstore #5
    //   106: goto -> 138
    //   109: dload_3
    //   110: ldc2_w 309.0
    //   113: dcmpl
    //   114: ifne -> 130
    //   117: aload_1
    //   118: aload_2
    //   119: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   122: ldc2_w 1.3
    //   125: dstore #5
    //   127: goto -> 138
    //   130: aload_1
    //   131: aload_2
    //   132: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   135: dconst_1
    //   136: dstore #5
    //   138: aload_2
    //   139: instanceof net/minecraft/world/entity/LivingEntity
    //   142: ifeq -> 176
    //   145: aload_2
    //   146: checkcast net/minecraft/world/entity/LivingEntity
    //   149: astore #7
    //   151: aload #7
    //   153: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   156: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   159: ifeq -> 176
    //   162: aload #7
    //   164: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   167: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   170: invokevirtual m_19564_ : ()I
    //   173: goto -> 177
    //   176: iconst_0
    //   177: iconst_4
    //   178: isub
    //   179: iconst_0
    //   180: invokestatic max : (II)I
    //   183: i2d
    //   184: dload #5
    //   186: dmul
    //   187: dstore #5
    //   189: aload_1
    //   190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   193: ldc 'cnt10'
    //   195: aload_1
    //   196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   199: ldc 'cnt10'
    //   201: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   204: dload #5
    //   206: invokestatic max : (DD)D
    //   209: dconst_1
    //   210: invokestatic max : (DD)D
    //   213: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   216: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 8
    //   #12	-> 9
    //   #13	-> 11
    //   #14	-> 14
    //   #15	-> 24
    //   #16	-> 32
    //   #17	-> 38
    //   #18	-> 46
    //   #19	-> 54
    //   #20	-> 60
    //   #21	-> 68
    //   #22	-> 76
    //   #23	-> 82
    //   #24	-> 90
    //   #25	-> 98
    //   #26	-> 103
    //   #27	-> 109
    //   #28	-> 117
    //   #29	-> 122
    //   #31	-> 130
    //   #32	-> 135
    //   #34	-> 138
    //   #35	-> 189
    //   #36	-> 216
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   151	25	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	217	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	217	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	217	2	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   11	206	3	effect	D
    //   14	203	5	power	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectCursedSpeechProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */