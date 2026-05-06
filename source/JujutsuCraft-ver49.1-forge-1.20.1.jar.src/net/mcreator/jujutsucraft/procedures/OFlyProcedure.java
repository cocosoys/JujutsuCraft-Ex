package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class OFlyProcedure {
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
    //   16: ifeq -> 133
    //   19: aload_0
    //   20: checkcast net/minecraft/world/entity/LivingEntity
    //   23: astore #4
    //   25: aload #4
    //   27: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   30: invokevirtual get : ()Ljava/lang/Object;
    //   33: checkcast net/minecraft/world/effect/MobEffect
    //   36: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   39: ifeq -> 133
    //   42: aload_0
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 92
    //   49: aload_0
    //   50: checkcast net/minecraft/world/entity/LivingEntity
    //   53: astore #5
    //   55: aload #5
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   69: ifeq -> 92
    //   72: aload #5
    //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.FLY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   77: invokevirtual get : ()Ljava/lang/Object;
    //   80: checkcast net/minecraft/world/effect/MobEffect
    //   83: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   86: invokevirtual m_19557_ : ()I
    //   89: goto -> 93
    //   92: iconst_0
    //   93: i2d
    //   94: ldc2_w 0.017
    //   97: dmul
    //   98: ldc2_w 10.0
    //   101: dmul
    //   102: invokestatic round : (D)J
    //   105: l2d
    //   106: dstore_1
    //   107: ldc '§l§c'
    //   109: astore_3
    //   110: iconst_0
    //   111: istore #5
    //   113: iload #5
    //   115: dload_1
    //   116: d2i
    //   117: if_icmpge -> 133
    //   120: aload_3
    //   121: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   126: astore_3
    //   127: iinc #5, 1
    //   130: goto -> 113
    //   133: aload_3
    //   134: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 7
    //   #13	-> 9
    //   #14	-> 12
    //   #15	-> 42
    //   #16	-> 107
    //   #17	-> 110
    //   #18	-> 120
    //   #17	-> 127
    //   #21	-> 133
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   55	37	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   113	20	5	index0	I
    //   25	108	4	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   0	135	0	entity	Lnet/minecraft/world/entity/Entity;
    //   9	126	1	PASSIVE_POWERFIX	D
    //   12	123	3	STR1	Ljava/lang/String;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OFlyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */