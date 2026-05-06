package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class OCoolTimeProcedure {
  public static String execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 7
    //   4: ldc ''
    //   6: areturn
    //   7: ldc ''
    //   9: astore_1
    //   10: dconst_0
    //   11: dstore_2
    //   12: aload_0
    //   13: instanceof net/minecraft/world/entity/LivingEntity
    //   16: ifeq -> 96
    //   19: aload_0
    //   20: checkcast net/minecraft/world/entity/LivingEntity
    //   23: astore #6
    //   25: aload #6
    //   27: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   30: invokevirtual get : ()Ljava/lang/Object;
    //   33: checkcast net/minecraft/world/effect/MobEffect
    //   36: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   39: ifeq -> 96
    //   42: aload_0
    //   43: instanceof net/minecraft/world/entity/LivingEntity
    //   46: ifeq -> 92
    //   49: aload_0
    //   50: checkcast net/minecraft/world/entity/LivingEntity
    //   53: astore #5
    //   55: aload #5
    //   57: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   60: invokevirtual get : ()Ljava/lang/Object;
    //   63: checkcast net/minecraft/world/effect/MobEffect
    //   66: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   69: ifeq -> 92
    //   72: aload #5
    //   74: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   77: invokevirtual get : ()Ljava/lang/Object;
    //   80: checkcast net/minecraft/world/effect/MobEffect
    //   83: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   86: invokevirtual m_19557_ : ()I
    //   89: goto -> 147
    //   92: iconst_0
    //   93: goto -> 147
    //   96: aload_0
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 146
    //   103: aload_0
    //   104: checkcast net/minecraft/world/entity/LivingEntity
    //   107: astore #4
    //   109: aload #4
    //   111: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   114: invokevirtual get : ()Ljava/lang/Object;
    //   117: checkcast net/minecraft/world/effect/MobEffect
    //   120: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   123: ifeq -> 146
    //   126: aload #4
    //   128: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   131: invokevirtual get : ()Ljava/lang/Object;
    //   134: checkcast net/minecraft/world/effect/MobEffect
    //   137: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   140: invokevirtual m_19557_ : ()I
    //   143: goto -> 147
    //   146: iconst_0
    //   147: i2d
    //   148: ldc2_w 0.1
    //   151: dmul
    //   152: invokestatic ceil : (D)D
    //   155: dstore_2
    //   156: dload_2
    //   157: dconst_0
    //   158: dcmpl
    //   159: ifle -> 174
    //   162: dload_2
    //   163: invokestatic round : (D)J
    //   166: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   171: goto -> 176
    //   174: ldc ''
    //   176: astore_1
    //   177: aload_1
    //   178: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 7
    //   #13	-> 10
    //   #14	-> 12
    //   #15	-> 42
    //   #16	-> 96
    //   #14	-> 152
    //   #17	-> 156
    //   #18	-> 177
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   55	37	5	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   25	71	6	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   109	37	4	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   0	179	0	entity	Lnet/minecraft/world/entity/Entity;
    //   10	169	1	STR1	Ljava/lang/String;
    //   12	167	2	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\OCoolTimeProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */