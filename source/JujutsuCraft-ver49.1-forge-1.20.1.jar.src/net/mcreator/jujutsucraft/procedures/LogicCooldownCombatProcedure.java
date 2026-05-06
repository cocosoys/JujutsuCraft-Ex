package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicCooldownCombatProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: aload_0
    //   7: instanceof net/minecraft/world/entity/LivingEntity
    //   10: ifeq -> 34
    //   13: aload_0
    //   14: checkcast net/minecraft/world/entity/LivingEntity
    //   17: astore_2
    //   18: aload_2
    //   19: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   22: invokevirtual get : ()Ljava/lang/Object;
    //   25: checkcast net/minecraft/world/effect/MobEffect
    //   28: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   31: ifne -> 62
    //   34: aload_0
    //   35: instanceof net/minecraft/world/entity/LivingEntity
    //   38: ifeq -> 66
    //   41: aload_0
    //   42: checkcast net/minecraft/world/entity/LivingEntity
    //   45: astore_1
    //   46: aload_1
    //   47: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   50: invokevirtual get : ()Ljava/lang/Object;
    //   53: checkcast net/minecraft/world/effect/MobEffect
    //   56: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   59: ifeq -> 66
    //   62: iconst_1
    //   63: goto -> 67
    //   66: iconst_0
    //   67: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 6
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   18	16	2	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   46	16	1	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   0	68	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicCooldownCombatProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */