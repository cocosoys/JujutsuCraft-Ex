package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicJustGuardProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: aload_0
    //   7: instanceof net/minecraft/world/entity/LivingEntity
    //   10: ifeq -> 93
    //   13: aload_0
    //   14: checkcast net/minecraft/world/entity/LivingEntity
    //   17: astore_2
    //   18: aload_2
    //   19: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   22: invokevirtual get : ()Ljava/lang/Object;
    //   25: checkcast net/minecraft/world/effect/MobEffect
    //   28: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   31: ifeq -> 93
    //   34: aload_0
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 81
    //   41: aload_0
    //   42: checkcast net/minecraft/world/entity/LivingEntity
    //   45: astore_1
    //   46: aload_1
    //   47: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   50: invokevirtual get : ()Ljava/lang/Object;
    //   53: checkcast net/minecraft/world/effect/MobEffect
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifeq -> 81
    //   62: aload_1
    //   63: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
    //   66: invokevirtual get : ()Ljava/lang/Object;
    //   69: checkcast net/minecraft/world/effect/MobEffect
    //   72: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   75: invokevirtual m_19564_ : ()I
    //   78: goto -> 82
    //   81: iconst_0
    //   82: ifle -> 89
    //   85: iconst_1
    //   86: goto -> 94
    //   89: iconst_0
    //   90: goto -> 94
    //   93: iconst_0
    //   94: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 6
    //   #13	-> 34
    //   #14	-> 93
    //   #12	-> 94
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   46	35	1	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   18	75	2	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   0	95	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicJustGuardProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */