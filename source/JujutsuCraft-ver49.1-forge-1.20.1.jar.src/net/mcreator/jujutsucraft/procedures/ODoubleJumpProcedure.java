package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class ODoubleJumpProcedure {
  public static String execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 7
    //   4: ldc ''
    //   6: areturn
    //   7: dconst_0
    //   8: dstore_1
    //   9: ldc ''
    //   11: astore_3
    //   12: aload_0
    //   13: instanceof net/minecraft/world/entity/LivingEntity
    //   16: ifeq -> 127
    //   19: aload_0
    //   20: checkcast net/minecraft/world/entity/LivingEntity
    //   23: astore #4
    //   25: aload #4
    //   27: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   30: invokevirtual get : ()Ljava/lang/Object;
    //   33: checkcast net/minecraft/world/effect/MobEffect
    //   36: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   39: ifeq -> 127
    //   42: aload_0
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 92
    //   49: aload_0
    //   50: checkcast net/minecraft/world/entity/LivingEntity
    //   53: astore #5
    //   55: aload #5
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   69: ifeq -> 92
    //   72: aload #5
    //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOUBLE_JUMP_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   77: invokevirtual get : ()Ljava/lang/Object;
    //   80: checkcast net/minecraft/world/effect/MobEffect
    //   83: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   86: invokevirtual m_19564_ : ()I
    //   89: goto -> 93
    //   92: iconst_0
    //   93: iconst_1
    //   94: iadd
    //   95: i2f
    //   96: invokestatic round : (F)I
    //   99: i2d
    //   100: dstore_1
    //   101: ldc '§l§3'
    //   103: astore_3
    //   104: iconst_0
    //   105: istore #5
    //   107: iload #5
    //   109: dload_1
    //   110: d2i
    //   111: if_icmpge -> 127
    //   114: aload_3
    //   115: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   120: astore_3
    //   121: iinc #5, 1
    //   124: goto -> 107
    //   127: aload_3
    //   128: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 7
    //   #13	-> 9
    //   #14	-> 12
    //   #16	-> 42
    //   #17	-> 101
    //   #18	-> 104
    //   #19	-> 114
    //   #18	-> 121
    //   #22	-> 127
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   55	37	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   107	20	5	index0	I
    //   25	102	4	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   0	129	0	entity	Lnet/minecraft/world/entity/Entity;
    //   9	120	1	PASSIVE_POWERFIX	D
    //   12	117	3	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ODoubleJumpProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */