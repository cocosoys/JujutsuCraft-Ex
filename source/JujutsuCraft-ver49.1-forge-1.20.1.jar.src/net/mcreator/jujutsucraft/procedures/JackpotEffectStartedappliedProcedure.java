package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class JackpotEffectStartedappliedProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: aload_1
    //   11: instanceof net/minecraft/world/entity/LivingEntity
    //   14: ifeq -> 61
    //   17: aload_1
    //   18: checkcast net/minecraft/world/entity/LivingEntity
    //   21: astore #6
    //   23: aload #6
    //   25: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   28: invokevirtual get : ()Ljava/lang/Object;
    //   31: checkcast net/minecraft/world/effect/MobEffect
    //   34: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   37: ifeq -> 61
    //   40: aload #6
    //   42: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   45: invokevirtual get : ()Ljava/lang/Object;
    //   48: checkcast net/minecraft/world/effect/MobEffect
    //   51: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   54: invokevirtual m_19564_ : ()I
    //   57: i2d
    //   58: goto -> 62
    //   61: dconst_0
    //   62: dstore_2
    //   63: aload_1
    //   64: instanceof net/minecraft/world/entity/LivingEntity
    //   67: ifeq -> 114
    //   70: aload_1
    //   71: checkcast net/minecraft/world/entity/LivingEntity
    //   74: astore #6
    //   76: aload #6
    //   78: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   81: invokevirtual get : ()Ljava/lang/Object;
    //   84: checkcast net/minecraft/world/effect/MobEffect
    //   87: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   90: ifeq -> 114
    //   93: aload #6
    //   95: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.JACKPOT : Lnet/minecraftforge/registries/RegistryObject;
    //   98: invokevirtual get : ()Ljava/lang/Object;
    //   101: checkcast net/minecraft/world/effect/MobEffect
    //   104: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   107: invokevirtual m_19557_ : ()I
    //   110: i2d
    //   111: goto -> 115
    //   114: dconst_0
    //   115: dstore #4
    //   117: aload_0
    //   118: instanceof net/minecraft/server/level/ServerLevel
    //   121: ifeq -> 199
    //   124: aload_0
    //   125: checkcast net/minecraft/server/level/ServerLevel
    //   128: astore #6
    //   130: aload #6
    //   132: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_GREEN : Lnet/minecraftforge/registries/RegistryObject;
    //   135: invokevirtual get : ()Ljava/lang/Object;
    //   138: checkcast net/minecraft/core/particles/SimpleParticleType
    //   141: aload_1
    //   142: invokevirtual m_20185_ : ()D
    //   145: aload_1
    //   146: invokevirtual m_20186_ : ()D
    //   149: aload_1
    //   150: invokevirtual m_20206_ : ()F
    //   153: f2d
    //   154: ldc2_w 0.5
    //   157: dmul
    //   158: dadd
    //   159: aload_1
    //   160: invokevirtual m_20189_ : ()D
    //   163: bipush #40
    //   165: aload_1
    //   166: invokevirtual m_20205_ : ()F
    //   169: f2d
    //   170: ldc2_w 0.5
    //   173: dmul
    //   174: aload_1
    //   175: invokevirtual m_20206_ : ()F
    //   178: f2d
    //   179: ldc2_w 0.5
    //   182: dmul
    //   183: aload_1
    //   184: invokevirtual m_20205_ : ()F
    //   187: f2d
    //   188: ldc2_w 0.5
    //   191: dmul
    //   192: ldc2_w 1.5
    //   195: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   198: pop
    //   199: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 4
    //   #16	-> 5
    //   #17	-> 7
    //   #18	-> 10
    //   #19	-> 63
    //   #20	-> 117
    //   #21	-> 130
    //   #22	-> 175
    //   #21	-> 195
    //   #23	-> 199
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   23	38	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   76	38	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   130	69	6	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	200	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	200	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	193	2	level	D
    //   10	190	4	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\JackpotEffectStartedappliedProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */